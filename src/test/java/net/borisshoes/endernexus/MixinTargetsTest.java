package net.borisshoes.endernexus;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Not in the mixins package: Mixin refuses to load any other class from a package a mixin config owns
class MixinTargetsTest {
   // Every mixin in endernexus.mixins.json, with the class it targets and a handler it merges into that class. Mixin
   // renames merged handlers (endernexus_onPlayerDeath becomes handler$cel000$endernexus$onPlayerDeath), so only the
   // end of the name is given
   private static final Map<String, Target> MIXINS = Map.of(
         "ServerPlayerMixin", new Target("net.minecraft.server.level.ServerPlayer", "onPlayerDeath")
   );

   private record Target(String className, String handler){
   }

   @Test
   void everyMixinInTheConfigIsListedHere() throws IOException{
      Set<String> mixins = new HashSet<>();
      try(InputStream in = MixinTargetsTest.class.getClassLoader().getResourceAsStream("endernexus.mixins.json")){
         assertNotNull(in);
         JsonObject config = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
         for(String side : new String[]{"mixins", "client", "server"}){
            if(config.has(side)) config.getAsJsonArray(side).forEach(entry -> mixins.add(entry.getAsString()));
         }
      }
      assertEquals(MIXINS.keySet(), mixins);
   }

   @Test
   void everyTargetLoadsWithItsHandlersMergedIn() throws ClassNotFoundException{
      for(Target target : MIXINS.values()){
         // Mixins use defaultRequire 1, so loading a target whose injection point is gone throws here
         Class<?> clazz = Class.forName(target.className(), false, MixinTargetsTest.class.getClassLoader());
         // The handler being there shows the mixin was applied rather than skipped
         assertTrue(Arrays.stream(clazz.getDeclaredMethods()).anyMatch(method -> method.getName().contains(target.handler())), target.className());
      }
   }
}
