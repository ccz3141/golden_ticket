package dev.ccz3141.goldenticket.event;

import dev.ccz3141.goldenticket.GoldenTicketMod;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import dev.ccz3141.goldenticket.item.PacketChocolateBarItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoldenTicketMod.MODID)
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
            result.getOrCreateTag().putBoolean(PacketChocolateBarItem.TAG_GOLDEN, true);
        }
    }
}