package com.armet.debloat;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs



public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();


    public static final ModConfigSpec.BooleanValue MERGE_SIGNS = BUILDER
            .comment("Whether to combine signs and hanging signs into 1 item")
            .translation("debloat.configuration.merge_signs")
            .define("mergeSigns", true);

    public static final ModConfigSpec.BooleanValue MERGE_MEAT_TYPES = BUILDER
            .comment("Whether to combine red and white meat types")
            .translation("debloat.configuration.merge_meat_types")
            .define("mergeMeatTypes", true);


    public static final ModConfigSpec.BooleanValue REMOVE_NUGGETS = BUILDER
            .comment("Whether to remove nuggets")
            .translation("debloat.configuration.remove_nuggets")
            .define("removeNuggets", true);

    public static final ModConfigSpec.BooleanValue SILK_TOUCH_STONE_VARIANTS = BUILDER
            .comment("Whether andesite, granite, and diorite drop cobblestone by default")
            .translation("debloat.configuration.silk_touch_stone_variants")
            .define("silkTouchStoneVariants", true);

    static final ModConfigSpec SPEC = BUILDER.build();

}
