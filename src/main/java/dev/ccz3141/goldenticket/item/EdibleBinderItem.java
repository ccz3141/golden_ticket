package dev.ccz3141.goldenticket.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class EdibleBinderItem extends Item {
    public EdibleBinderItem() {
        super(new Item.Properties()
                .rarity(Rarity.COMMON)
                .food(new FoodProperties.Builder()
                        .nutrition(1)
                        .saturationModifier(0.1f)
                        .alwaysEdible()
                        .build()));
    }
}