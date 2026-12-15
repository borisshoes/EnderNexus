package net.borisshoes.endernexus;

import net.borisshoes.borislib.config.ConfigManager;
import net.borisshoes.endernexus.EnderNexus.TPType;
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

import static org.junit.jupiter.api.Assertions.*;

class EnderNexusTest {
   @TempDir
   Path tempDir;

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
   }

   @AfterEach
   void tearDown(){
      EnderNexus.CONFIG = null;
   }

   private void loadConfig(String... lines) throws IOException{
      Path file = tempDir.resolve("EnderNexus.properties");
      Files.write(file, List.of(lines));
      // An absolute file name resolves to itself, so the file stays in the temp dir instead of the config dir
      EnderNexus.CONFIG = new ConfigManager(EnderNexus.MOD_ID, "Ender Nexus", file.toAbsolutePath().toString(), EnderNexusRegistry.CONFIG_SETTINGS);
   }

   @Test
   void cooldownBlocksForItsFullLength(){
      assertEquals(90, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 5_000));
      assertEquals(45, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 50_000));
      assertEquals(-1, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 95_000));
      assertEquals(-1, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 500_000));
   }

   @Test
   void remainingSecondsAreRoundedDown(){
      assertEquals(89, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 5_001));
      // Pins current behaviour: in the last second of a cooldown the message says 0 seconds
      assertEquals(0, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 94_999));
   }

   @Test
   void fractionalCooldownsAreCountedInMilliseconds(){
      assertEquals(1, EnderNexus.cooldownSecondsLeft(0, 1.5, 0));
      assertEquals(0, EnderNexus.cooldownSecondsLeft(0, 1.5, 1_499));
      assertEquals(-1, EnderNexus.cooldownSecondsLeft(0, 1.5, 1_500));
   }

   @Test
   void zeroCooldownNeverBlocks(){
      assertEquals(-1, EnderNexus.cooldownSecondsLeft(5_000, 0.0, 5_000));
   }

   @Test
   void eachTeleportTypeReadsItsOwnCooldownAndWarmup() throws IOException{
      loadConfig("homesCooldown = 1", "tpaCooldown = 2", "warpsCooldown = 3", "spawnCooldown = 4", "rtpCooldown = 5",
            "homesWarmup = 6", "tpaWarmup = 7", "warpsWarmup = 8", "spawnWarmup = 9", "rtpWarmup = 10");
      assertEquals(1.0, EnderNexus.readConfigCooldown(TPType.HOME));
      assertEquals(2.0, EnderNexus.readConfigCooldown(TPType.TPA));
      assertEquals(3.0, EnderNexus.readConfigCooldown(TPType.WARP));
      assertEquals(4.0, EnderNexus.readConfigCooldown(TPType.SPAWN));
      assertEquals(5.0, EnderNexus.readConfigCooldown(TPType.RTP));
      assertEquals(6.0, EnderNexus.readConfigWarmup(TPType.HOME));
      assertEquals(7.0, EnderNexus.readConfigWarmup(TPType.TPA));
      assertEquals(8.0, EnderNexus.readConfigWarmup(TPType.WARP));
      assertEquals(9.0, EnderNexus.readConfigWarmup(TPType.SPAWN));
      assertEquals(10.0, EnderNexus.readConfigWarmup(TPType.RTP));
   }

   @Test
   void negativeTimesAndLimitsBelowOneAreRaisedWhenTheConfigIsRead() throws IOException{
      loadConfig("homesMax = 0", "rtpMinRange = -20", "rtpMaxRange = 0", "spawnCooldown = -5", "tpaWarmup = -1", "tpaTimeout = -3");
      assertEquals(1, EnderNexus.CONFIG.getInt(EnderNexusRegistry.HOMES_MAX));
      assertEquals(1, EnderNexus.CONFIG.getInt(EnderNexusRegistry.RTP_MIN_RANGE));
      assertEquals(1, EnderNexus.CONFIG.getInt(EnderNexusRegistry.RTP_MAX_RANGE));
      assertEquals(0.0, EnderNexus.readConfigCooldown(TPType.SPAWN));
      assertEquals(0.0, EnderNexus.readConfigWarmup(TPType.TPA));
      assertEquals(0.0, EnderNexus.CONFIG.getDouble(EnderNexusRegistry.TPA_TIMEOUT));
   }
}
