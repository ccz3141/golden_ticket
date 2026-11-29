package dev.ccz3141.goldenticket.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.JukeboxPlayable;

public class DickItem extends Item {

    public DickItem() {
        super(new Item.Properties()
                .durability(2)
                .fireResistant()
                .rarity(Rarity.RARE)
                .component(DataComponents.JUKEBOX_PLAYABLE,
                        new JukeboxPlayable(
                                ResourceLocation.fromNamespaceAndPath("golden_ticket", "chocolate_factory"),
                                true
                        ))
                .craftRemainder(ItemStack.EMPTY.getItem())
        );
    }
}