package com.armet.debloat;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.function.UnaryOperator;

// We cannot use a record because records cannot extend other classes.
public class MyLootModifier extends LootModifier {
    // See below for how the codec works.
    public static final MapCodec<MyLootModifier> CODEC = RecordCodecBuilder.mapCodec(inst ->
            // LootModifier#codecStart adds the conditions field.
            LootModifier.codecStart(inst).apply(inst, MyLootModifier::new)
    );

    // First constructor parameter is the list of conditions. The rest is our extra properties.
    public MyLootModifier(LootItemCondition[] conditions) {
        super(conditions);

    }

    // Return our codec here.
    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    // This is where the magic happens. Use your extra properties here if needed.
    // Parameters are the existing loot, and the loot context.
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (Config.REMOVE_NUGGETS.getAsBoolean()) {
            generatedLoot.removeIf(itemStack -> itemStack.is(Items.GOLD_NUGGET) || itemStack.is(Items.IRON_NUGGET));
        }



        for (int i = 0;  i < generatedLoot.size(); i++){
            ItemStack item = generatedLoot.get(i);

            if (Config.MERGE_MEAT_TYPES.getAsBoolean()) {
                if (item.is(Items.MUTTON) || item.is(Items.BEEF)) {2
                    generatedLoot.set(i, new ItemStack(Items.PORKCHOP, item.getCount()));
                }
                if (item.is(Items.RABBIT) || item.is(Items.CHICKEN)) {
                    generatedLoot.set(i, new ItemStack(Items.CHICKEN, item.getCount()));
                }
            }

            if (Config.SILK_TOUCH_STONE_VARIANTS.getAsBoolean()) {
                Holder<Enchantment> silkTouch = context.getLevel().registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.SILK_TOUCH);
                ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
                if (tool != null){
                    if (tool.getEnchantmentLevel(silkTouch) < 1) {
                        if (item.is(Items.DIORITE) || item.is(Items.GRANITE) || item.is(Items.ANDESITE)) {
                            generatedLoot.set(i, new ItemStack(Items.COBBLESTONE, item.getCount()));
                        }
                    }
                }
            }


        }




        return generatedLoot;
    }


}