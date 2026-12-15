package net.borisshoes.endernexus;

import net.borisshoes.borislib.BorisLib;
import net.borisshoes.borislib.config.ConfigManager;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static net.borisshoes.borislib.BorisLib.SERVER_TIMER_CALLBACKS;
import static org.junit.jupiter.api.Assertions.*;

class RequestTimerTest {
   @TempDir
   Path tempDir;

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
   }

   @AfterEach
   void tearDown(){
      SERVER_TIMER_CALLBACKS.removeIf(timer -> timer instanceof RequestTimer);
      EnderNexus.CONFIG = null;
   }

   private void loadConfig(String... lines) throws IOException{
      Path file = tempDir.resolve("EnderNexus.properties");
      Files.write(file, List.of(lines));
      EnderNexus.CONFIG = new ConfigManager(EnderNexus.MOD_ID, "Ender Nexus", file.toAbsolutePath().toString(), EnderNexusRegistry.CONFIG_SETTINGS);
   }

   // The players are only used once the request is answered or times out
   private static RequestTimer request(){
      return new RequestTimer(null, null, false);
   }

   @Test
   void requestTimesOutAfterTheConfiguredSeconds() throws IOException{
      loadConfig("tpaTimeout = 15");
      assertEquals(15 * 20, request().getTimer());
   }

   @Test
   void fractionalTimeoutsAreNotCutToWholeSeconds() throws IOException{
      // The request message shows the timeout to two decimals, so 2.5 seconds has to last 50 ticks, not 40
      loadConfig("tpaTimeout = 2.5");
      assertEquals(50, request().getTimer());
   }

   @Test
   void cancellingARequestRemovesOnlyThatRequest() throws IOException{
      loadConfig();
      RequestTimer first = request();
      RequestTimer second = request();
      BorisLib.addTickTimerCallback(first);
      BorisLib.addTickTimerCallback(second);
      first.cancelTimeout();
      List<RequestTimer> requests = EnderNexus.getRequests();
      assertEquals(1, requests.size());
      assertSame(second, requests.getFirst());
   }
}
