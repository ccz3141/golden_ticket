package dev.ccz3141.goldenticket;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import dev.ccz3141.goldenticket.init.GoldenTicketModTabs;
import dev.ccz3141.goldenticket.init.GoldenTicketModSounds;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import dev.ccz3141.goldenticket.init.GoldenTicketModEntities;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

@Mod(GoldenTicketMod.MODID)
public class GoldenTicketMod {
    public static final Logger LOGGER = LogManager.getLogger(GoldenTicketMod.class);
    public static final String MODID = "golden_ticket";

    public GoldenTicketMod(IEventBus modEventBus) {
        GoldenTicketModSounds.REGISTRY.register(modEventBus);
        GoldenTicketModItems.REGISTRY.register(modEventBus);
        GoldenTicketModEntities.REGISTRY.register(modEventBus);
        GoldenTicketModTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(GoldenTicketMod::registerPayloads);

        NeoForge.EVENT_BUS.register(this);
    }

    public static void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
    }
  
    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue =
            new ConcurrentLinkedQueue<>();

    public static void queueServerWork(int tick, Runnable action) {
        if (ServerLifecycleHooks.getCurrentServer() != null) {
            workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
        }
    }

    @SubscribeEvent
    public void tick(ServerTickEvent.Post event) {
        List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
        workQueue.forEach(work -> {
            work.setValue(work.getValue() - 1);
            if (work.getValue() == 0) actions.add(work);
        });
        actions.forEach(e -> e.getKey().run());
        workQueue.removeAll(actions);
    }
}