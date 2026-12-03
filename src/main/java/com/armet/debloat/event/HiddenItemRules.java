package com.armet.debloat.event;

import com.armet.debloat.Config;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;

public class HiddenItemRules {
    public static boolean isHidden(Item item) {

        if (Config.MERGE_SIGNS.getAsBoolean()) {
            if (item instanceof BlockItem) {
                if (item instanceof HangingSignItem) {
                    return true;
                }
            }
        }


        if (Config.REMOVE_NUGGETS.getAsBoolean()) {
            if (   item == Items.GOLD_NUGGET
                || item == Items.IRON_NUGGET)
            { return true; }
        }

        if (Config.MERGE_MEAT_TYPES.getAsBoolean()) {
            if (   item == Items.RABBIT
                || item == Items.COOKED_RABBIT
                || item == Items.BEEF
                || item == Items.COOKED_BEEF
                || item == Items.MUTTON
                || item == Items.COOKED_MUTTON)
            { return true; }

        }

        return
                   item == Items.CLAY_BALL
                || item == Items.BRICK
                || item == Items.RABBIT_HIDE
                || item == Items.POISONOUS_POTATO;
    }
}
