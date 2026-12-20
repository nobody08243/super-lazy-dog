package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import com.superlazydog.ghost.GhostRestore;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 末地传送门框架只有 13/16 高，原版上面放不了铁轨（会掉）。
 * endPortalFrameGhost 打开后，幽灵框架按满格方块撑住铁轨：
 *  - canSurvive：放铁轨时不掉
 *  - shouldBeRemoved：旁边方块变化时也不掉
 *  - 框架被活塞顶掉、等它放回的那一小会儿（GhostRestore.isPending）同样不掉
 */
@Mixin(BaseRailBlock.class)
public abstract class BaseRailBlockMixin {
	@Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
	private void sld$railOnGhostFrame(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (isGhostFrameOrPending(level, pos.below())) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "shouldBeRemoved", at = @At("HEAD"), cancellable = true)
	private static void sld$keepRailOnGhostFrame(BlockPos pos, Level level, RailShape shape, CallbackInfoReturnable<Boolean> cir) {
		if (isGhostFrameOrPending(level, pos.below())) {
			cir.setReturnValue(false);
		}
	}

	/** 下面是不是「开着的幽灵末地传送门框架」，或者它刚被活塞顶掉、正等着放回。 */
	private static boolean isGhostFrameOrPending(BlockGetter level, BlockPos below) {
		return SldSettings.endPortalFrameGhost
				&& (level.getBlockState(below).is(Blocks.END_PORTAL_FRAME) || GhostRestore.isPending(level, below));
	}
}
