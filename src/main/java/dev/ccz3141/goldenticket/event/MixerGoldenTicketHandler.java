package dev.ccz3141.goldenticket.event;

import com.aarow.crh.api.CreateRecipeFinishedEvent;
import com.aarow.crh.api.RecipeSource;
import dev.ccz3141.goldenticket.GoldenTicketMod;
import dev.ccz3141.goldenticket.init.GoldenTicketModItems;
import dev.ccz3141.goldenticket.item.PacketChocolateBarItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import java.util.List;

@EventBusSubscriber(modid = GoldenTicketMod.MODID)
public class MixerGoldenTicketHandler {

    @SubscribeEvent
    public static void onRecipeFinished(CreateRecipeFinishedEvent event) {
        if (event.getSource() != RecipeSource.BASIN) {
            return;
        }

        List<ItemStack> inputs = event.getItemInputs();
        boolean hasGolden = inputs.stream()
                .anyMatch(stack -> stack.is(GoldenTicketModItems.GOLDENTICKET.get()));

        if (!hasGolden) {
            return;
        }

        List<ItemStack> outputs = event.getItemOutputs();
        for (ItemStack output : outputs) {
            if (output.is(GoldenTicketModItems.PACKET_CHOCOLATE_BAR.get())) {
                CustomData existing = output.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
                CompoundTag tag = existing.copyTag();
                tag.putBoolean(PacketChocolateBarItem.TAG_GOLDEN, true);
                output.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            }
        }
    }
}