package dev.ccz3141.goldenticket.item;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class EverlastingGobstopperItem extends Item {

    public EverlastingGobstopperItem() {
        super(new Item.Properties()
                .fireResistant()
                .rarity(Rarity.EPIC)
                .durability(10)
                .usingConvertsTo(GoldenTicketModItems.EVERLASTING_GOBSTOPPER.get())
                .food(new FoodProperties.Builder()
                        .nutrition(1)
                        .saturationModifier(0.5f)
                        .alwaysEdible()
                        .build()));
    }

    @Override
    public boolean isRepairable(@NotNull ItemStack itemstack) {
        return false;
    }

    @Override
    public int getUseDuration(@NotNull ItemStack itemstack, @NotNull LivingEntity entity) {
        return 32;
    }

    @Override
    public boolean isCorrectToolForDrops(@NotNull ItemStack stack, @NotNull BlockState state) {
        return true;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, @NotNull Tooltip.Context context, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, context, list, flag);
        list.add(Component.translatable("item.golden_ticket.everlasting_gobstopper.description_0"));
    }

    @Override
    public @NotNull ItemStack finishUsingItem(@NotNull ItemStack itemstack, @NotNull Level world, @NotNull LivingEntity entity) {
        if (!world.isClientSide && entity instanceof Player player) {
            player.getFoodData().eat(1, 0.5f);
            player.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
            player.getCooldowns().addCooldown(this, 200);

            ItemStack result = itemstack.copy();
            int newDamage = result.getDamageValue() + 1;
            if (newDamage >= result.getMaxDamage()) {
                return ItemStack.EMPTY;
            }
            result.setDamageValue(newDamage);
            return result;
        }
        return super.finishUsingItem(itemstack, world, entity);
    }
}