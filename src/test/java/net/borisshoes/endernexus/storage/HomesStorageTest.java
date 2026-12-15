package net.borisshoes.endernexus.storage;

import net.borisshoes.endernexus.Destination;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class HomesStorageTest {
   private static final UUID PLAYER = UUID.fromString("5b7e9a1c-2f4d-4e8a-9c3b-7d6f1e2a3b4c");
   private static final Destination MAIN = new Destination("main", new Vec3(100.5, 72.0, -200.5), new Vec2(20.0f, 90.0f), "minecraft:overworld");
   private static final Destination MINE = new Destination("Mine", new Vec3(-40.5, -32.0, 15.5), new Vec2(-10.0f, 0.0f), "minecraft:overworld");
   private static final Destination BASTION = new Destination("bastion", new Vec3(8.5, 40.0, 8.5), null, "minecraft:the_nether");

   @BeforeAll
   static void bootstrap(){
      TestServer.bootstrap();
   }

   private static HomesStorage storageWith(Destination... homes){
      HomesStorage storage = new HomesStorage(PLAYER);
      for(Destination home : homes){
         assertTrue(storage.addHome(home));
      }
      return storage;
   }

   private static CompoundTag write(HomesStorage storage){
      CompoundTag tag = new CompoundTag();
      storage.writeNbt(tag);
      return tag;
   }

   private static HomesStorage read(CompoundTag tag){
      HomesStorage storage = new HomesStorage(PLAYER);
      storage.read(TagValueInput.create(ProblemReporter.DISCARDING, TestServer.registries(), tag));
      return storage;
   }

   @Test
   void homesSurviveWriteAndRead(){
      assertEquals(Set.of(MAIN, MINE, BASTION), read(write(storageWith(MAIN, MINE, BASTION))).getHomes());
      assertTrue(read(write(new HomesStorage(PLAYER))).getHomes().isEmpty());
   }

   @Test
   void aHomeThatFailsToDecodeIsKeptOnSave(){
      CompoundTag tag = write(storageWith(MAIN, MINE));
      CompoundTag broken = new CompoundTag();
      broken.putString("name", "broken");
      tag.getListOrEmpty("homes").add(broken);
      HomesStorage loaded = read(tag);
      assertEquals(Set.of(MAIN, MINE), loaded.getHomes());
      ListTag saved = write(loaded).getListOrEmpty("homes");
      assertEquals(3, saved.size());
      assertTrue(saved.contains(broken));
   }

   @Test
   void changesMarkTheStorageDirty(){
      HomesStorage storage = new HomesStorage(PLAYER);
      int[] calls = {0};
      storage.setDirtyCallback(() -> calls[0]++);
      assertTrue(storage.addHome(MAIN));
      assertTrue(storage.removeHome(MAIN));
      assertEquals(2, calls[0]);
   }

   @Test
   void onlyNewHomesAreAddedAndOnlyExistingOnesRemoved(){
      HomesStorage storage = storageWith(MAIN);
      assertFalse(storage.addHome(new Destination("MAIN", MAIN.getPos(), MAIN.getRotation(), MAIN.getWorldKey())));
      assertFalse(storage.removeHome(MINE));
      assertEquals(Set.of(MAIN), storage.getHomes());
      assertTrue(storage.removeHome(MAIN));
      assertTrue(storage.getHomes().isEmpty());
   }
}
