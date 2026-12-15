package net.borisshoes.endernexus;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import net.borisshoes.borislib.config.ConfigManager;
import net.minecraft.SharedConstants;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class EnderNexusCommandsTest {
   private static final Set<String> PLAYER_COMMANDS = Set.of("spawntp", "spawn", "tpinterrupt", "rtp", "randomtp", "sethome", "delhome", "home", "warp", "tpa", "tpahere", "tpaaccept", "tpadeny", "tpacancel");
   private static final Set<String> OPERATOR_COMMANDS = Set.of("setwarp", "delwarp", "endernexus");

   @TempDir
   static Path tempDir;

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
      // The config command is built from the config; an absolute file name keeps the file out of the config dir
      EnderNexus.CONFIG = new ConfigManager(EnderNexus.MOD_ID, "Ender Nexus", tempDir.resolve("EnderNexus.properties").toAbsolutePath().toString(), EnderNexusRegistry.CONFIG_SETTINGS);
   }

   @AfterAll
   static void tearDown(){
      EnderNexus.CONFIG = null;
      EnderNexus.hasCarpet = false;
   }

   private static CommandDispatcher<CommandSourceStack> register(boolean hasCarpet){
      EnderNexus.hasCarpet = hasCarpet;
      CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
      new EnderNexus().registerCommands(dispatcher, Commands.createValidationContext(), Commands.CommandSelection.DEDICATED);
      return dispatcher;
   }

   private static Set<String> commandNames(CommandDispatcher<CommandSourceStack> dispatcher){
      return dispatcher.getRoot().getChildren().stream().map(CommandNode::getName).collect(Collectors.toSet());
   }

   private static CommandSourceStack source(PermissionLevel level){
      return new CommandSourceStack(CommandSource.NULL, Vec3.ZERO, Vec2.ZERO, null, LevelBasedPermissionSet.forLevel(level), Component.literal("Tester"), null);
   }

   @Test
   void commandTreeConvertsLikeItDoesWhenAServerStarts(){
      // A Brigadier argument type, a plain requires lambda or an unwrapped suggestion provider anywhere in the tree throws here
      for(boolean hasCarpet : new boolean[]{false, true}){
         CommandDispatcher<CommandSourceStack> dispatcher = register(hasCarpet);
         assertDoesNotThrow(() -> SuggestionBox.fromFullTree(dispatcher));
         assertDoesNotThrow(() -> ParseBox.fromFullTree(dispatcher));
      }
   }

   @Test
   void everyCommandIsRegistered(){
      CommandDispatcher<CommandSourceStack> dispatcher = register(false);
      Set<String> expected = new HashSet<>(PLAYER_COMMANDS);
      expected.addAll(OPERATOR_COMMANDS);
      assertEquals(expected, commandNames(dispatcher));
      // cleanse is merged into the root node of the config command
      CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild("endernexus");
      assertNotNull(root.getChild("cleanse"));
      assertNotNull(root.getChild("resetAll"));
   }

   @Test
   void spawnIsLeftToCarpetWhenCarpetIsLoaded(){
      Set<String> names = commandNames(register(true));
      assertFalse(names.contains("spawn"));
      assertTrue(names.contains("spawntp"));
   }

   @Test
   void playersCanUseEveryCommandButWarpEditingAndTheAdminCommand(){
      CommandDispatcher<CommandSourceStack> dispatcher = register(false);
      CommandSourceStack player = source(PermissionLevel.ALL);
      CommandSourceStack gamemaster = source(PermissionLevel.GAMEMASTERS);
      for(CommandNode<CommandSourceStack> node : dispatcher.getRoot().getChildren()){
         assertEquals(PLAYER_COMMANDS.contains(node.getName()), node.canUse(player), node.getName());
         assertTrue(node.canUse(gamemaster), node.getName());
      }
      CommandNode<CommandSourceStack> cleanse = dispatcher.getRoot().getChild("endernexus").getChild("cleanse");
      assertFalse(cleanse.canUse(player));
      assertTrue(cleanse.canUse(gamemaster));
   }
}
