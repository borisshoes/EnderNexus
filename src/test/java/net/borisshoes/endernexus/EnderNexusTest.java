package net.borisshoes.endernexus;

import net.borisshoes.borislib.config.ConfigManager;
import net.borisshoes.endernexus.EnderNexus.TPType;
import net.borisshoes.endernexus.EnderNexus.Teleport;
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
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EnderNexusTest {
   private static final UUID ALICE = UUID.fromString("0f1e2d3c-4b5a-4968-8776-655443322110");
   private static final UUID BOB = UUID.fromString("11223344-5566-4778-8899-aabbccddeeff");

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
      EnderNexus.RECENT_TELEPORTS.clear();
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
   void remainingSecondsAreRoundedUp(){
      assertEquals(90, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 5_001));
      assertEquals(89, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 6_000));
      // The last second of a cooldown says 1 second, not 0
      assertEquals(1, EnderNexus.cooldownSecondsLeft(5_000, 90.0, 94_999));
   }

   @Test
   void fractionalCooldownsAreCountedInMilliseconds(){
      assertEquals(2, EnderNexus.cooldownSecondsLeft(0, 1.5, 0));
      assertEquals(1, EnderNexus.cooldownSecondsLeft(0, 1.5, 1_499));
      assertEquals(-1, EnderNexus.cooldownSecondsLeft(0, 1.5, 1_500));
   }

   @Test
   void cooldownsArePerPlayerAndTeleportType() throws IOException{
      loadConfig("homesCooldown = 10", "tpaCooldown = 20");
      EnderNexus.recordTeleport(ALICE, TPType.HOME, 0);
      assertEquals(10, EnderNexus.cooldownLeft(ALICE, TPType.HOME, 0));
      assertEquals(1, EnderNexus.cooldownLeft(ALICE, TPType.HOME, 9_999));
      assertEquals(-1, EnderNexus.cooldownLeft(ALICE, TPType.HOME, 10_000));
      assertEquals(-1, EnderNexus.cooldownLeft(ALICE, TPType.TPA, 0));
      assertEquals(-1, EnderNexus.cooldownLeft(BOB, TPType.HOME, 0));
   }

   @Test
   void teleportsAreForgottenOnceTheirCooldownHasRunOut() throws IOException{
      loadConfig("homesCooldown = 10", "tpaCooldown = 20");
      EnderNexus.recordTeleport(ALICE, TPType.HOME, 0);
      EnderNexus.recordTeleport(BOB, TPType.TPA, 0);
      assertEquals(2, EnderNexus.RECENT_TELEPORTS.size());
      // A check after Alice's 10 second home cooldown drops her teleport, Bob's 20 second one is still running
      assertEquals(-1, EnderNexus.cooldownLeft(BOB, TPType.HOME, 15_000));
      assertEquals(List.of(new Teleport(BOB, TPType.TPA, 0)), EnderNexus.RECENT_TELEPORTS);
      // Recording a teleport prunes as well
      EnderNexus.recordTeleport(ALICE, TPType.HOME, 25_000);
      assertEquals(List.of(new Teleport(ALICE, TPType.HOME, 25_000)), EnderNexus.RECENT_TELEPORTS);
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
