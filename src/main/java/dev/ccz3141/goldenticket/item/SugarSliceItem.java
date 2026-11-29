package dev.ccz3141.goldenticket.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class SugarSliceItem extends Item {

    public SugarSliceItem() {
        super(new Properties()
                .stacksTo(64)
                .fireResistant()
                .rarity(Rarity.COMMON)
                .food(new FoodProperties.Builder()
                        .nutrition(1)
                        .saturationModifier(0.1f)
                        .alwaysEdible()
                        .build()));
    }

    @Override
    public int getUseDuration(@NotNull ItemStack itemstack, @NotNull LivingEntity entity) {
        return 32;
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack itemstack, @NotNull Level world, @NotNull LivingEntity entity) {
        if (!world.isClientSide && entity instanceof Player player) {
            player.getFoodData().eat(1, 0.5f);
            player.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
        }
        return super.finishUsingItem(itemstack, world, entity);
    }
}