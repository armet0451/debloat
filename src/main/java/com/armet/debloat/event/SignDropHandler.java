package com.armet.debloat.event;

import com.armet.debloat.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

public class SignDropHandler {

    @SubscribeEvent
    public static void onItemSpawn(EntityJoinLevelEvent event) {
        if (!(event.getEntity() instanceof ItemEntity itemEntity)) {
            return;
        }

        if (!Config.MERGE_SIGNS.getAsBoolean()) {return;}

        ItemStack stack = itemEntity.getItem();
        Item item = stack.getItem();

        Item replacement = resolveRegularSign(item);

        if (replacement != null) {
            itemEntity.setItem(
                    new ItemStack(replacement, stack.getCount())
            );
        }
    }

    private static Item resolveRegularSign(Item hangingBlock) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(hangingBlock);

        String path = id.getPath();

        if (!path.endsWith("_hanging_sign")) {return null;}

        String signPath = path.replace("_hanging_sign", "_sign");

        ResourceLocation signId =
                ResourceLocation.fromNamespaceAndPath(
                        id.getNamespace(),
                        signPath
                );

        Item signItem = BuiltInRegistries.ITEM.get(signId);



        return signItem;
    }
}