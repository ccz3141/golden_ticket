package dev.ccz3141.goldenticket.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import dev.ccz3141.goldenticket.GoldenTicketMod;

public class GoldenTicketModSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, GoldenTicketMod.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> PDY_CHOCOLATE1 =
            REGISTRY.register("pdy_chocolate1", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pdy_chocolate1")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PDY_CHOCOLATE_ZHONGSUOZHOUZHI =
            REGISTRY.register("pdy_chocolate_zhongsuozhouzhi", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pdy_chocolate_zhongsuozhouzhi")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PDY_CHOCOLATE_QUANZIDONGCHAOJIQIAOKELIGONGCHANG =
            REGISTRY.register("pdy_chocolate_quanzidongchaojiqiaokeligongchang", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pdy_chocolate_quanzidongchaojiqiaokeligongchang")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PDY_CHOCOLATE_RENYANGYITOUNIU =
            REGISTRY.register("pdy_chocolate_renyangyitouniu", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pdy_chocolate_renyangyitouniu")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PMTX_HURT_OMG =
            REGISTRY.register("pmtx_hurt_omg", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pmtx_hurt_omg")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PMTX_WALKING =
            REGISTRY.register("pmtx_walking", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pmtx_walking")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PMTX_E_ =
            REGISTRY.register("pmtx_e_", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "pmtx_e_")));
    public static final DeferredHolder<SoundEvent, SoundEvent> COMPUTER_AFA =
            REGISTRY.register("computer_afa", () -> SoundEvent.createVariableRangeEvent(
                    ResourceLocation.fromNamespaceAndPath("golden_ticket", "computer_afa")));
}