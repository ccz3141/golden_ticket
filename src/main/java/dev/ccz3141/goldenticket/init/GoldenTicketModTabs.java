package dev.ccz3141.goldenticket.init;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import dev.ccz3141.goldenticket.item.PacketChocolateBarItem;
import dev.ccz3141.goldenticket.GoldenTicketMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = GoldenTicketMod.MODID)
public class GoldenTicketModTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GoldenTicketMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GOLDEN_TICKET_TAB =
            CREATIVE_MODE_TABS.register("golden_ticket_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("item_group." + GoldenTicketMod.MODID + ".golden_ticket_tab"))
                    .icon(() -> new ItemStack(GoldenTicketModItems.GOLDENTICKET.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(new ItemStack(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get()));

                        ItemStack goldenChoco = new ItemStack(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get());
                        CustomData existing = goldenChoco.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
                        CompoundTag tag = existing.copyTag();
                        tag.putBoolean(PacketChocolateBarItem.TAG_GOLDEN, true);
                        goldenChoco.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
                        output.accept(goldenChoco);

                        output.accept(GoldenTicketModItems.GOLDENTICKET.get());
                        output.accept(GoldenTicketModItems.EVERLASTING_GOBSTOPPER.get());
                        output.accept(GoldenTicketModItems.PDY_SPAWN_EGG.get());
                        output.accept(GoldenTicketModItems.PMTX_SPAWN_EGG.get());
                        output.accept(GoldenTicketModItems.COMPUTER_1101_SPAWN_EGG.get());
                        output.accept(GoldenTicketModItems.SUGARSLICE.get());
                        output.accept(GoldenTicketModItems.SUGARCORE.get());
                        output.accept(GoldenTicketModItems.EDIBLEBINDER.get());
                        output.accept(GoldenTicketModItems.UNMELTINGSUGARCORE.get());
                        output.accept(GoldenTicketModItems.DICK.get());
                    })
                    .build());

    @SubscribeEvent
    public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
        if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            tabData.accept(GoldenTicketModItems.PDY_SPAWN_EGG.get());
            tabData.accept(GoldenTicketModItems.PMTX_SPAWN_EGG.get());
            tabData.accept(GoldenTicketModItems.COMPUTER_1101_SPAWN_EGG.get());
        } else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            tabData.accept(GoldenTicketModItems.EDIBLEBINDER.get());
            tabData.accept(GoldenTicketModItems.UNMELTINGSUGARCORE.get());
            tabData.accept(GoldenTicketModItems.SUGARSLICE.get());
            tabData.accept(GoldenTicketModItems.SUGARCORE.get());
            tabData.accept(GoldenTicketModItems.GOLDENTICKET.get());
            tabData.accept(GoldenTicketModItems.DICK.get());
        } else if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            tabData.accept(new ItemStack(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get()));

            ItemStack goldenChoco = new ItemStack(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get());
            CustomData existing = goldenChoco.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            CompoundTag tag = existing.copyTag();
            tag.putBoolean(PacketChocolateBarItem.TAG_GOLDEN, true);
            goldenChoco.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            tabData.accept(goldenChoco);

            tabData.accept(GoldenTicketModItems.EVERLASTING_GOBSTOPPER.get());
        }
    }
}