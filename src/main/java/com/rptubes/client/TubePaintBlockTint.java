//? if forgelike && >=26.1.2 {
/*package com.rptubes.client;

import com.rptubes.blockentity.PneumaticTubeBlockEntity;
import com.rptubes.tube.PaintColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public enum TubePaintBlockTint implements BlockTintSource {
    INSTANCE;

    @Override
    public int color(BlockState state) {
        return ARGB.opaque(PaintColors.tubeTint(0, isMag(state)));
    }

    @Override
    public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
        BlockEntity te = level.getBlockEntity(pos);
        if (com.rptubes.tube.TubeAccess.connectable(te) instanceof PneumaticTubeBlockEntity tube) {
            return ARGB.opaque(PaintColors.tubeTint(tube.getPaintColor(), isMag(state)));
        }
        return this.color(state);
    }

    private static boolean isMag(BlockState state) {
        return state.getBlock() instanceof com.rptubes.block.MagTubeBlock;
    }
}
*///?}
