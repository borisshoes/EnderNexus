package net.borisshoes.endernexus;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.borisshoes.borislib.config.ConfigManager;
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionEvents;
import net.fabricmc.fabric.api.permission.v1.PermissionNode;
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
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class EnderNexusCommandsTest {
   private static final Set<String> PLAYER_COMMANDS = Set.of("spawntp", "spawn", "tpinterrupt", "rtp", "randomtp", "sethome", "delhome", "home", "warp", "tpa", "tpahere", "tpaaccept", "tpadeny", "tpacancel");
   private static final Set<String> OPERATOR_COMMANDS = Set.of("setwarp", "delwarp", "endernexus");
   // Permission nodes (below endernexus.) granted to level 0 sources with these names
   private static final Map<String, Set<String>> GRANTED_NODES = Map.of(
         "Cleanser", Set.of("cleanse"),
         "HomesReader", Set.of("cleanse", "config.homes.get"),
         "ConfigReader", Set.of("config", "config.homes.get"));

   @TempDir
   static Path tempDir;

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
      // The config command is built from the config; an absolute file name keeps the file out of the config dir
      EnderNexus.CONFIG = new ConfigManager(EnderNexus.MOD_ID, "Ender Nexus", tempDir.resolve("EnderNexus.properties").toAbsolutePath().toString(), EnderNexusRegistry.CONFIG_SETTINGS);
      // Stands in for a permissions mod
      PermissionEvents.ON_REQUEST.register(new PermissionEvents.OnRequest() {
         @Override
         public <T> T handlePermissionRequest(PermissionContext context, PermissionNode<T> permission){
            Set<String> granted = GRANTED_NODES.get(context.get(PermissionContext.NAME));
            if(granted != null && permission.key().getNamespace().equals(EnderNexus.MOD_ID) && granted.contains(permission.key().getPath())){
               return permission.cast(true);
            }
            return null;
         }
      });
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
      return source(level, "Tester");
   }

   private static CommandSourceStack source(PermissionLevel level, String name){
      return new CommandSourceStack(CommandSource.NULL, Vec3.ZERO, Vec2.ZERO, null, LevelBasedPermissionSet.forLevel(level), Component.literal(name), null);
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
      // cleanse sits on the root node of the config command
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

   @Test
   void cleanseOnlyNeedsItsOwnNode() throws CommandSyntaxException{
      CommandDispatcher<CommandSourceStack> dispatcher = register(false);
      CommandSourceStack cleanser = source(PermissionLevel.ALL, "Cleanser");
      CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild("endernexus");
      assertTrue(root.canUse(cleanser));
      assertTrue(root.getChild("cleanse").canUse(cleanser));
      for(CommandNode<CommandSourceStack> child : root.getChildren()){
         if(!child.getName().equals("cleanse")) assertFalse(child.canUse(cleanser), child.getName());
      }
      // /endernexus on its own lists the config, which still needs endernexus.config
      assertEquals(-1, dispatcher.execute("endernexus", cleanser));
      assertEquals(1, dispatcher.execute("endernexus", source(PermissionLevel.GAMEMASTERS)));
   }

   @Test
   void configSubcommandsStillNeedTheConfigNode(){
      CommandNode<CommandSourceStack> root = register(false).getRoot().getChild("endernexus");
      // A setting's own node is not enough without endernexus.config, even with the cleanse node opening /endernexus
      CommandSourceStack homesReader = source(PermissionLevel.ALL, "HomesReader");
      assertTrue(root.canUse(homesReader));
      assertFalse(root.getChild("homes").canUse(homesReader));
      CommandSourceStack configReader = source(PermissionLevel.ALL, "ConfigReader");
      assertTrue(root.canUse(configReader));
      assertTrue(root.getChild("homes").canUse(configReader));
      assertFalse(root.getChild("spawn").canUse(configReader));
      assertFalse(root.getChild("resetAll").canUse(configReader));
      assertFalse(root.getChild("cleanse").canUse(configReader));
   }
}
