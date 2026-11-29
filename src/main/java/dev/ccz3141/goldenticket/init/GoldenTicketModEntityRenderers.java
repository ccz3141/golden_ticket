package dev.ccz3141.goldenticket.init;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import dev.ccz3141.goldenticket.client.renderer.PdyRenderer;
import dev.ccz3141.goldenticket.client.renderer.Computer1101Renderer;
import dev.ccz3141.goldenticket.client.renderer.PmtxRenderer;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GoldenTicketModEntityRenderers {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(GoldenTicketModEntities.PDY.get(), PdyRenderer::new);
        event.registerEntityRenderer(GoldenTicketModEntities.PMTX.get(), PmtxRenderer::new);
        event.registerEntityRenderer(GoldenTicketModEntities.COMPUTER_1101.get(), Computer1101Renderer::new);
    }
}