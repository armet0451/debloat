package com.armet.debloat.mixin;

import com.armet.debloat.Config;
import com.armet.debloat.SmartSignPlacer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.item.context.UseOnContext;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;



@Mixin(BlockItem.class)
public class SignItemMixin {

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void smartSignPlacement(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        if (!Config.MERGE_SIGNS.getAsBoolean()) { return; }

        BlockItem self = (BlockItem)(Object)this;
        if (!(self instanceof SignItem signItem)) {return;}
        if (self instanceof HangingSignItem){return;}
        InteractionResult result = SmartSignPlacer.tryPlace(self, context);
        if (result.consumesAction()) {cir.setReturnValue(result);}
    }
}