package dev.ccz3141.goldenticket.client;

import dev.ccz3141.goldenticket.GoldenTicketMod;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = GoldenTicketMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SpawnEggColorHandler {

    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register(
                (stack, tintIndex) -> {
                    if (stack.is(GoldenTicketModItems.PDY_SPAWN_EGG.get())) {
                        return 0xFF000000 | (tintIndex == 0 ? -6044161 : -1);
                    }
                    if (stack.is(GoldenTicketModItems.PMTX_SPAWN_EGG.get())) {
                        return 0xFF000000 | (tintIndex == 0 ? -13434676 : -3342337);
                    }
                    if (stack.is(GoldenTicketModItems.COMPUTER_1101_SPAWN_EGG.get())) {
                        return 0xFF000000 | (tintIndex == 0 ? -10066330 : -10066330);
                    }
                    return 0xFFFFFFFF;
                },
                GoldenTicketModItems.PDY_SPAWN_EGG.get(),
                GoldenTicketModItems.PMTX_SPAWN_EGG.get(),
                GoldenTicketModItems.COMPUTER_1101_SPAWN_EGG.get()
        );
    }
}