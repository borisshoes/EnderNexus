package net.borisshoes.endernexus;

import net.minecraft.SharedConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DestinationTest {
   private static final Vec3 POS = new Vec3(12.5, 64.0, -3.25);
   private static final Vec2 ROT = new Vec2(15.0f, -90.0f);

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
   }

   private static Tag encode(Destination destination){
      return Destination.CODEC.encodeStart(NbtOps.INSTANCE, destination).getOrThrow();
   }

   private static Destination decode(Tag tag){
      return Destination.CODEC.parse(NbtOps.INSTANCE, tag).getOrThrow();
   }

   @Test
   void codecRoundTripsEveryField(){
      Destination decoded = decode(encode(new Destination("Base", POS, ROT, "minecraft:the_nether")));
      assertEquals("Base", decoded.getName());
      assertEquals(POS, decoded.getPos());
      assertEquals(ROT, decoded.getRotation());
      assertEquals("minecraft:the_nether", decoded.getWorldKey());
   }

   @Test
   void missingRotationFacesTheDefaultDirection(){
      CompoundTag tag = (CompoundTag) encode(new Destination("Base", POS, ROT, "minecraft:overworld"));
      tag.remove("rot");
      assertEquals(new Vec2(0, 0), decode(tag).getRotation());
      assertEquals(new Vec2(0, 0), new Destination("Base", POS, null, "minecraft:overworld").getRotation());
   }

   @Test
   void namesMatchIgnoringCase(){
      Destination lower = new Destination("base", POS, ROT, "minecraft:overworld");
      Destination upper = new Destination("BASE", POS, ROT, "minecraft:overworld");
      assertEquals(lower, upper);
      assertEquals(lower.hashCode(), upper.hashCode());
      // The name keeps the case it was set with
      assertEquals("BASE", upper.getName());
   }

   @Test
   void destinationsDifferingInAnythingButNameCaseAreDistinct(){
      Destination base = new Destination("base", POS, ROT, "minecraft:overworld");
      assertNotEquals(base, new Destination("base2", POS, ROT, "minecraft:overworld"));
      assertNotEquals(base, new Destination("base", POS.add(0, 1, 0), ROT, "minecraft:overworld"));
      assertNotEquals(base, new Destination("base", POS, new Vec2(0, 0), "minecraft:overworld"));
      assertNotEquals(base, new Destination("base", POS, ROT, "minecraft:the_end"));
   }
}
