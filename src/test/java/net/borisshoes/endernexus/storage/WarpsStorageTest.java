package net.borisshoes.endernexus.storage;

import net.borisshoes.borislib.datastorage.GlobalState;
import net.borisshoes.endernexus.Destination;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Regression tests for warps going missing after a restart
class WarpsStorageTest {
   private static final Destination SPAWN = new Destination("Spawn", new Vec3(0.5, 64.0, 0.5), new Vec2(0.0f, 180.0f), "minecraft:overworld");
   private static final Destination NETHER_HUB = new Destination("NetherHub", new Vec3(-120.5, 70.0, 33.5), new Vec2(10.0f, -45.0f), "minecraft:the_nether");
   private static final Destination END = new Destination("end", new Vec3(100.5, 49.0, 0.5), null, "minecraft:the_end");

   @BeforeAll
   static void bootstrap(){
      TestServer.bootstrap();
   }

   @BeforeEach
   void setUp(){
      TestServer.install();
   }

   @AfterEach
   void tearDown(){
      TestServer.uninstall();
   }

   private static WarpsStorage storageWith(Destination... warps){
      WarpsStorage storage = new WarpsStorage();
      for(Destination warp : warps){
         assertTrue(storage.addWarp(warp));
      }
      return storage;
   }

   private static CompoundTag write(WarpsStorage storage){
      CompoundTag tag = new CompoundTag();
      storage.writeNbt(tag);
      return tag;
   }

   private static WarpsStorage read(CompoundTag tag){
      WarpsStorage storage = new WarpsStorage();
      storage.read(TagValueInput.create(ProblemReporter.DISCARDING, TestServer.registries(), tag));
      return storage;
   }

   private static CompoundTag save(GlobalState state){
      return (CompoundTag) GlobalState.CODEC.encodeStart(NbtOps.INSTANCE, state).getOrThrow();
   }

   private static GlobalState load(CompoundTag root){
      return GlobalState.CODEC.parse(NbtOps.INSTANCE, root).getOrThrow();
   }

   private static ListTag doubles(double... values){
      ListTag list = new ListTag();
      for(double value : values){
         list.add(DoubleTag.valueOf(value));
      }
      return list;
   }

   private static ListTag floats(float... values){
      ListTag list = new ListTag();
      for(float value : values){
         list.add(FloatTag.valueOf(value));
      }
      return list;
   }

   @Test
   void warpsSurviveWriteAndRead(){
      assertEquals(Set.of(SPAWN, NETHER_HUB, END), read(write(storageWith(SPAWN, NETHER_HUB, END))).getWarps());
      assertTrue(read(write(new WarpsStorage())).getWarps().isEmpty());
   }

   @Test
   void warpsSurviveARestart(){
      // What a restart does: BorisLib encodes its global state, then decodes the warps again on first use
      GlobalState state = new GlobalState();
      WarpsStorage warps = state.getLive(WarpsStorage.KEY);
      warps.addWarp(SPAWN);
      warps.addWarp(NETHER_HUB);
      assertEquals(Set.of(SPAWN, NETHER_HUB), load(save(state)).getLive(WarpsStorage.KEY).getWarps());
   }

   @Test
   void changesToTheLoadedWarpsAreInTheNextSave(){
      GlobalState state = new GlobalState();
      state.getLive(WarpsStorage.KEY).addWarp(SPAWN);
      state.getLive(WarpsStorage.KEY).addWarp(NETHER_HUB);
      GlobalState restarted = load(save(state));
      // The commands change the object the state handed out, without telling the state
      WarpsStorage warps = restarted.getLive(WarpsStorage.KEY);
      assertTrue(warps.removeWarp(SPAWN));
      assertTrue(warps.addWarp(END));
      assertEquals(Set.of(NETHER_HUB, END), load(save(restarted)).getLive(WarpsStorage.KEY).getWarps());
   }

   @Test
   void warpsInTheSavedFormatLoad(){
      // Built by hand, so renaming a key or a field (which would strand every saved warp) fails here
      CompoundTag warp = new CompoundTag();
      warp.putString("name", "Spawn");
      warp.put("pos", doubles(0.5, 64.0, 0.5));
      warp.put("rot", floats(0.0f, 180.0f));
      warp.putString("world", "minecraft:overworld");
      ListTag list = new ListTag();
      list.add(warp);
      CompoundTag warps = new CompoundTag();
      warps.put("warps", list);
      CompoundTag mod = new CompoundTag();
      mod.put("warps", warps);
      CompoundTag root = new CompoundTag();
      root.put("endernexus", mod);
      assertEquals(Set.of(SPAWN), load(root).getLive(WarpsStorage.KEY).getWarps());
   }

   @Test
   void aWarpThatFailsToDecodeDoesNotTakeTheOthersWithIt(){
      CompoundTag tag = write(storageWith(SPAWN, NETHER_HUB));
      CompoundTag broken = new CompoundTag();
      broken.putString("name", "broken");
      tag.getListOrEmpty("warps").add(broken);
      assertEquals(3, tag.getListOrEmpty("warps").size());
      WarpsStorage loaded = read(tag);
      assertEquals(Set.of(SPAWN, NETHER_HUB), loaded.getWarps());
      // The broken entry is written back unchanged instead of being dropped by the next save
      ListTag saved = write(loaded).getListOrEmpty("warps");
      assertEquals(3, saved.size());
      assertTrue(saved.contains(broken));
      assertEquals(Set.of(SPAWN, NETHER_HUB), read(write(loaded)).getWarps());
   }

   @Test
   void changesMarkTheStorageDirty(){
      WarpsStorage storage = new WarpsStorage();
      int[] calls = {0};
      storage.setDirtyCallback(() -> calls[0]++);
      assertTrue(storage.addWarp(SPAWN));
      assertTrue(storage.removeWarp(SPAWN));
      assertEquals(2, calls[0]);
   }

   @Test
   void onlyNewWarpsAreAddedAndOnlyExistingOnesRemoved(){
      WarpsStorage storage = storageWith(SPAWN);
      assertFalse(storage.addWarp(new Destination("SPAWN", SPAWN.getPos(), SPAWN.getRotation(), SPAWN.getWorldKey())));
      assertFalse(storage.removeWarp(NETHER_HUB));
      assertEquals(Set.of(SPAWN), storage.getWarps());
      assertTrue(storage.removeWarp(new Destination("spawn", SPAWN.getPos(), SPAWN.getRotation(), SPAWN.getWorldKey())));
      assertTrue(storage.getWarps().isEmpty());
   }
}
