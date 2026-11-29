package dev.ccz3141.goldenticket.event;

import dev.ccz3141.goldenticket.GoldenTicketMod;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import dev.ccz3141.goldenticket.item.PacketChocolateBarItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = GoldenTicketMod.MODID)
public class CraftingAddGoldenTicket {

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        ItemStack result = event.getCrafting();
        if (!result.is(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get())) {
            return;
        }

        boolean hasTicket = false;
        for (int i = 0; i < event.getInventory().getContainerSize(); i++) {
            ItemStack input = event.getInventory().getItem(i);
            if (input.is(GoldenTicketModItems.GOLDENTICKET.get())) {
                hasTicket = true;
                break;
            }
        }

        if (hasTicket) {
            CustomData existing = result.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            CompoundTag tag = existing.copyTag();
            tag.putBoolean(PacketChocolateBarItem.TAG_GOLDEN, true);
            result.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }
    }
}