package com.armet.debloat.event;

import com.armet.debloat.Debloat;
import net.minecraft.core.Holder;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.ArrayList;
import java.util.List;

import static com.armet.debloat.Debloat.ITEMS;
@EventBusSubscriber(
        modid = Debloat.MODID,
        bus = EventBusSubscriber.Bus.MOD
)
public class CreativeTabHandler {
    @SubscribeEvent
    public static void onCreativeModeTabBuild(BuildCreativeModeTabContentsEvent event) {


        List<ItemStack> itemsToRemove = new ArrayList<>();

        for (ItemStack stack : event.getParentEntries()) {
            if (HiddenItemRules.isHidden(stack.getItem())) {itemsToRemove.add(stack);}
        }

        for (ItemStack stack : itemsToRemove) { event.remove(stack, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY);}
    }
}