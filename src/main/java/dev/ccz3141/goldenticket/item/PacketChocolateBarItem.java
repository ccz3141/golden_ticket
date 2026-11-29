package dev.ccz3141.goldenticket.item;

import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class PacketChocolateBarItem extends Item {

    public static final String TAG_GOLDEN = "HasGoldenTicket";

    public PacketChocolateBarItem() {
        super(new Item.Properties()
                .durability(16)
                .fireResistant()
                .rarity(Rarity.RARE)
                .food(new FoodProperties.Builder()
                        .nutrition(40)
                        .saturationModifier(1f)
                        .alwaysEdible()
                        .build()));
    }

    @Override
    public int getEnchantmentValue() {
        return 1;
    }

    @Override
    public @NotNull ItemAttributeModifiers getDefaultAttributeModifiers() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(ResourceLocation.fromNamespaceAndPath("golden_ticket", "packet_chocolate_damage"),
                                3d, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(ResourceLocation.fromNamespaceAndPath("golden_ticket", "packet_chocolate_speed"),
                                -2.4, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity) {
        CustomData customData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        boolean hasGolden = customData.copyTag().getBoolean(TAG_GOLDEN);
        boolean isLastBite = stack.getDamageValue() >= stack.getMaxDamage() - 1;

        if (!level.isClientSide() && entity instanceof Player player) {
            player.getFoodData().eat(40, 1f);

            if (!player.getAbilities().instabuild) {
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }

            player.giveExperienceLevels(1);
            if (player.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                player.getAttribute(Attributes.MAX_HEALTH).setBaseValue(40);
            }
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1));
            player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 100, 255));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 3600, 1));

            if (isLastBite && hasGolden) {
                if (!player.getInventory().add(new ItemStack(GoldenTicketModItems.GOLDENTICKET.get()))) {
                    player.drop(new ItemStack(GoldenTicketModItems.GOLDENTICKET.get()), false);
                }
            }
        }
        return stack;
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
        return true;
    }
}