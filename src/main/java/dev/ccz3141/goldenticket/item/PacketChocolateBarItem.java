package dev.ccz3141.goldenticket.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.ItemHandlerHelper;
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
                        .saturationMod(1f)
                        .alwaysEat()
                        .build()));
    }

    @Override
    public int getEnchantmentValue() {
        return 1;
    }

    @Override
    public @NotNull Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(@NotNull EquipmentSlot equipmentSlot) {
        if (equipmentSlot == EquipmentSlot.MAINHAND) {
            ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
            builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
            builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Item modifier", 3d, AttributeModifier.Operation.ADDITION));
            builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Item modifier", -2.4, AttributeModifier.Operation.ADDITION));
            return builder.build();
        }
        return super.getDefaultAttributeModifiers(equipmentSlot);
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity) {
        boolean hasGolden = stack.hasTag() && stack.getTag().getBoolean(TAG_GOLDEN);
        boolean isLastBite = stack.getDamageValue() >= stack.getMaxDamage() - 1;

        if (!level.isClientSide() && entity instanceof Player player) {
            player.getFoodData().eat(40, 1f);

            if (!player.getAbilities().instabuild) {
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
            }

            player.giveExperienceLevels(1);
            if (player.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
                player.getAttribute(Attributes.MAX_HEALTH).setBaseValue(40);
            }
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1));
            player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 100, 255));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 3600, 1));

            if (isLastBite && hasGolden) {
                ItemHandlerHelper.giveItemToPlayer(player, new ItemStack(GoldenTicketModItems.GOLDENTICKET.get()));
            }
        }
        return stack;
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }
}