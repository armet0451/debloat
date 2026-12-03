package com.armet.debloat;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.conditions.ICondition;

public record EntityTagEmptyCondition(String key) implements ICondition {
    public static final MapCodec<EntityTagEmptyCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Codec.STRING.fieldOf("key").forGetter(EntityTagEmptyCondition::key)
    ).apply(inst, EntityTagEmptyCondition::new));

    @Override
    public boolean test(ICondition.IContext context) {
        return switch (key) {
            case "remove_nuggets" -> Config.REMOVE_NUGGETS.getAsBoolean();
            case "merge_meat_types" -> Config.MERGE_MEAT_TYPES.getAsBoolean();
            case "silk_touch_stone_variants" -> Config.SILK_TOUCH_STONE_VARIANTS.getAsBoolean();
            default -> false;
        };

    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}