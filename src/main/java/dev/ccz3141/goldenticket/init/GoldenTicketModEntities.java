package dev.ccz3141.goldenticket.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import dev.ccz3141.goldenticket.entity.PdyEntity;
import dev.ccz3141.goldenticket.entity.Computer1101Entity;
import dev.ccz3141.goldenticket.GoldenTicketMod;
import dev.ccz3141.goldenticket.entity.PmtxEntity;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = GoldenTicketMod.MODID)
public class GoldenTicketModEntities {

    public static final DeferredRegister<EntityType<?>> REGISTRY =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, GoldenTicketMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<PdyEntity>> PDY = register("pdy",
            EntityType.Builder.<PdyEntity>of(PdyEntity::new, MobCategory.AMBIENT)
                    .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
                    .fireImmune().sized(0.6f, 1.8f));

    public static final DeferredHolder<EntityType<?>, EntityType<PmtxEntity>> PMTX = register("pmtx",
            EntityType.Builder.<PmtxEntity>of(PmtxEntity::new, MobCategory.AMBIENT)
                    .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
                    .fireImmune().sized(0.6f, 1.8f));

    public static final DeferredHolder<EntityType<?>, EntityType<Computer1101Entity>> COMPUTER_1101 = register("computer_1101",
            EntityType.Builder.<Computer1101Entity>of(Computer1101Entity::new, MobCategory.AMBIENT)
                    .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
                    .fireImmune().sized(0.6f, 1.8f));

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(
            String name, EntityType.Builder<T> builder) {
        return REGISTRY.register(name, () -> builder.build(
                ResourceKey.create(Registries.ENTITY_TYPE,
                        ResourceLocation.fromNamespaceAndPath(GoldenTicketMod.MODID, name))));
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(PDY.get(), PdyEntity.createAttributes().build());
        event.put(PMTX.get(), PmtxEntity.createAttributes().build());
        event.put(COMPUTER_1101.get(), Computer1101Entity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onRegisterSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(COMPUTER_1101.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Computer1101Entity::canSpawn, RegisterSpawnPlacementsEvent.Operation.AND);

        event.register(PDY.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PdyEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.AND);

        event.register(PMTX.get(), SpawnPlacementTypes.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PmtxEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.AND);
    }
}