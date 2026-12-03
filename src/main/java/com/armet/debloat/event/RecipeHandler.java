package com.armet.debloat.event;

import com.armet.debloat.Config;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeHandler {
    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!Config.MERGE_SIGNS.getAsBoolean()) {return;}

        RecipeManager manager = event.getServer().getRecipeManager();

        List<RecipeHolder<?>> recipes = new ArrayList<>(manager.getRecipes());

        recipes.removeIf(holder -> {
            ItemStack result = holder.value().getResultItem(event.getServer().registryAccess());

            return !result.isEmpty() && (result.getItem() instanceof HangingSignItem || HiddenItemRules.isHidden(result.getItem()));
        });

        manager.replaceRecipes(recipes);
    }
}