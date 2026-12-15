package net.borisshoes.endernexus.storage;

import net.borisshoes.borislib.BorisLib;
import net.minecraft.SharedConstants;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.dedicated.DedicatedServer;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Stand-in for {@link BorisLib#SERVER} in tests, copied from BorisLib's tests. BorisLib's GlobalState only decodes
 * while a server is set, and only ever asks it for {@link MinecraftServer#registryAccess()}, so a server that was never
 * constructed (allocated without running its constructor) with just its registries set is enough.
 */
final class TestServer {
   private static RegistryAccess.Frozen registries;
   private static MinecraftServer server;

   private TestServer(){
   }

   /** Runs the Minecraft bootstrap that BorisLib's static initializer (and so {@code BorisLib.LOGGER}) needs. */
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
   }

   /**
    * @return the built-in registries, unfrozen: freezing them fails in the test environment because no datapack has
    *         bound their tags
    */
   static RegistryAccess.Frozen registries(){
      bootstrap();
      if(registries == null) registries = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
      return registries;
   }

   /** Sets {@link BorisLib#SERVER} to the stand-in server. */
   static MinecraftServer install(){
      RegistryAccess.Frozen access = registries();
      if(server == null){
         try{
            // Looked up reflectively so javac does not warn about the internal API
            Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            Field unsafeField = unsafeClass.getDeclaredField("theUnsafe");
            unsafeField.setAccessible(true);
            Object unsafe = unsafeField.get(null);
            Method allocate = unsafeClass.getMethod("allocateInstance", Class.class);
            // LayeredRegistryAccess's constructors freeze the registries, so its composite is set directly too
            Object layered = allocate.invoke(unsafe, LayeredRegistryAccess.class);
            Field composite = LayeredRegistryAccess.class.getDeclaredField("composite");
            composite.setAccessible(true);
            composite.set(layered, access);
            MinecraftServer s = (MinecraftServer) allocate.invoke(unsafe, DedicatedServer.class);
            Field registriesField = MinecraftServer.class.getDeclaredField("registries");
            registriesField.setAccessible(true);
            registriesField.set(s, layered);
            server = s;
         }catch(ReflectiveOperationException e){
            throw new IllegalStateException("Could not create the test server", e);
         }
      }
      BorisLib.SERVER = server;
      return server;
   }

   /** Clears {@link BorisLib#SERVER} again. */
   static void uninstall(){
      BorisLib.SERVER = null;
   }
}
