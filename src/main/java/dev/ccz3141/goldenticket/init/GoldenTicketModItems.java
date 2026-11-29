package dev.ccz3141.goldenticket.init;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import dev.ccz3141.goldenticket.item.*;
import dev.ccz3141.goldenticket.GoldenTicketMod;

public class GoldenTicketModItems {
    public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(GoldenTicketMod.MODID);

    public static final DeferredHolder<Item, Item> PACKET_CHOCOLATE_BAR =
            REGISTRY.register("packet_chocolate_bar", PacketChocolateBarItem::new);
    public static final DeferredHolder<Item, Item> PDY_SPAWN_EGG =
            REGISTRY.register("pdy_spawn_egg", () -> new DeferredSpawnEggItem(
                    GoldenTicketModEntities.PDY, -6044161, -1, new Item.Properties()));
    public static final DeferredHolder<Item, Item> EVERLASTING_GOBSTOPPER =
            REGISTRY.register("everlasting_gobstopper", EverlastingGobstopperItem::new);
    public static final DeferredHolder<Item, Item> GOLDENTICKET =
            REGISTRY.register("goldenticket", GoldenticketItem::new);
    public static final DeferredHolder<Item, Item> PMTX_SPAWN_EGG =
            REGISTRY.register("pmtx_spawn_egg", () -> new DeferredSpawnEggItem(
                    GoldenTicketModEntities.PMTX, -13434676, -3342337, new Item.Properties()));
    public static final DeferredHolder<Item, Item> COMPUTER_1101_SPAWN_EGG =
            REGISTRY.register("computer_1101_spawn_egg", () -> new DeferredSpawnEggItem(
                    GoldenTicketModEntities.COMPUTER_1101, -10066330, -10066330, new Item.Properties()));
    public static final DeferredHolder<Item, Item> DICK =
            REGISTRY.register("dick", DickItem::new);
    public static final DeferredHolder<Item, Item> EDIBLEBINDER =
            REGISTRY.register("edible_binder", EdibleBinderItem::new);
    public static final DeferredHolder<Item, Item> UNMELTINGSUGARCORE =
            REGISTRY.register("unmelting_sugar_core", UnmeltingSugarCoreItem::new);
    public static final DeferredHolder<Item, Item> SUGARSLICE =
            REGISTRY.register("sugar_slice", SugarSliceItem::new);
    public static final DeferredHolder<Item, Item> SUGARCORE =
            REGISTRY.register("sugar_core", SugarCoreItem::new);

    @SuppressWarnings("unused")
    public static final DeferredHolder<Item, SequencedAssemblyItem> INCOMPLETEUNMELTINGSUGARCORE =
            REGISTRY.register("incomplete_unmelting_sugar_core", IncompleteUnmeltingSugarCoreItem::new);
    @SuppressWarnings("unused")
    public static final DeferredHolder<Item, SequencedAssemblyItem> INCOMPLETEEVERLASTINGGOBSTOPPER =
            REGISTRY.register("incomplete_everlasting_gobstopper", IncompleteEverlastingGobstopperItem::new);
}