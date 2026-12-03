package com.armet.debloat;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.phys.Vec3;

public class SmartSignPlacer {

    public static InteractionResult tryPlace(BlockItem signItem, UseOnContext context) {
        Level level = context.getLevel();
        Direction face = context.getClickedFace();
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        BlockPos pos = context.getClickedPos().relative(face);
        ItemStack stack = context.getItemInHand();
        Vec3 vecPos = context.getClickLocation();

        Block signBlock = signItem.getBlock();
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(signBlock);

        String path = id.getPath();
        if (!path.endsWith("_sign")) {return null;}
        String hangingPath = path.replace("_sign", "_hanging_sign");

        ResourceLocation hangingId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), hangingPath);

        Block hangingSignBlock = BuiltInRegistries.BLOCK.get(hangingId);

        // Place floor sign
        if (face == Direction.DOWN) {
            return InteractionResult.PASS;
        }
        // Place onto existing hanging sign
        else if (level.getBlockState(context.getClickedPos()).getBlock() instanceof WallHangingSignBlock){
            return hangingSignBlock.asItem().useOn(context);
        }

        else if (face.getAxis().isHorizontal()) {

            Vec3 lookVec = player.getLookAngle();
            var faceVec = face.getNormal();
            Vec3 faceNormal = new Vec3(faceVec.getX(), faceVec.getY(), faceVec.getZ());
            double dot = lookVec.dot(faceNormal);

            // Place normal
            if(dot < -0.5){return InteractionResult.PASS;}
            // Place hanging
            else{return hangingSignBlock.asItem().useOn(context);}


        } else {
            // Fallback to vanilla
            return InteractionResult.PASS;
        }
    }
}
