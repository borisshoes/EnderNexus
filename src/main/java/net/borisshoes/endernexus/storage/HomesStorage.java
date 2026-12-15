package net.borisshoes.endernexus.storage;

import net.borisshoes.borislib.datastorage.DataKey;
import net.borisshoes.borislib.datastorage.DataRegistry;
import net.borisshoes.borislib.datastorage.StorableData;
import net.borisshoes.endernexus.Destination;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.storage.ValueInput;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static net.borisshoes.endernexus.EnderNexus.MOD_ID;

public class HomesStorage implements StorableData {
   
   public static final DataKey<HomesStorage> KEY = DataRegistry.register(DataKey.ofPlayer(Identifier.fromNamespaceAndPath(MOD_ID, "homes"), HomesStorage::new));
   
   public final Set<Destination> homes = new HashSet<>();
   public final UUID playerID;
   private final List<Tag> undecodableHomes = new ArrayList<>();
   private Runnable dirtyCallback = () -> {};
   
   public HomesStorage(UUID playerID){
      this.playerID = playerID;
   }
   
   @Override
   public void setDirtyCallback(Runnable callback){
      this.dirtyCallback = callback;
   }
   
   @Override
   public void markDirty(){
      dirtyCallback.run();
   }
   
   @Override
   public void read(ValueInput view){
      homes.clear();
      undecodableHomes.clear();
      Destination.decodeAll(view.listOrEmpty("homes", ExtraCodecs.NBT), homes, undecodableHomes, "home of " + playerID);
   }
   
   @Override
   public void writeNbt(CompoundTag tag){
      ListTag homesList = new ListTag();
      for(Destination home : homes){
         Destination.CODEC.encodeStart(NbtOps.INSTANCE, home).result().ifPresent(homesList::add);
      }
      for(Tag undecodable : undecodableHomes){
         homesList.add(undecodable.copy());
      }
      tag.put("homes", homesList);
   }
   
   public Set<Destination> getHomes(){
      return homes;
   }
   
   public boolean addHome(Destination home){
      if(homes.contains(home)) return false;
      boolean added = homes.add(home);
      markDirty();
      return added;
   }
   
   public boolean removeHome(Destination home){
      boolean removed = homes.remove(home);
      markDirty();
      return removed;
   }
}
