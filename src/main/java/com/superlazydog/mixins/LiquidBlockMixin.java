package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 岩浆碰到水时原版会发生三件事：
 *  - 源头岩浆 → 黑曜石（不动，照原版）
 *  - 流动岩浆 → 圆石（开关打开后：只有前后左右碰到水才跳过，不生成圆石）
 *  - 灵魂土 + 蓝冰 → 玄武岩（不动，照原版）
 *
 * 水在流动岩浆正上方仍按原版变成圆石：先看上方，有水就交回原版；
 * 上方没有水、四个水平方向有水，才提前返回（岩浆继续正常流动）。
 */
@Mixin(LiquidBlock.class)
public abstract class LiquidBlockMixin {
	@Inject(method = "shouldSpreadLiquid", at = @At("HEAD"), cancellable = true)
	private void sld$noCobblestoneFromFlowingLava(Level level, BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
		if (!SldSettings.lavaWaterNoStone) {
			return;
		}
		FluidState own = state.getFluidState();
		// 源头岩浆 → 黑曜石，交给原版
		if (!own.is(FluidTags.LAVA) || own.isSource()) {
			return;
		}
		// 水在正上方：垂直相遇，交给原版变圆石
		if (level.getFluidState(pos.above()).is(FluidTags.WATER)) {
			return;
		}
		// 只有水平方向有水才跳过圆石
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			if (level.getFluidState(pos.relative(direction)).is(FluidTags.WATER)) {
				cir.setReturnValue(true);
				return;
			}
		}
	}
}
