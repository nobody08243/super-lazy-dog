package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 26.x 版（MC 26.x 起不混淆、Fluid.isSame 已移除，FluidState.is(Fluid) 代替）：
 * 不生成圆石之后，水会从侧面流进岩浆格把岩浆换成水（原版是靠先生成圆石挡住的）。
 * 这里让横向流动的两种流体都不能流进装着另一种流体的格子；
 * 往下的流动不动（岩浆往下流到水上方 → 水变石头 照原版）。
 */
@Mixin(FlowingFluid.class)
public abstract class FlowingFluidMixin {
	@Inject(method = "canPassThrough", at = @At("HEAD"), cancellable = true)
	private void sld$noLateralCrossFluidSpread(BlockGetter level, BlockPos sourcePos, BlockState sourceState, Direction direction,
			BlockPos testPos, BlockState testState, FluidState testFluidState, CallbackInfoReturnable<Boolean> cir) {
		if (SldSettings.lavaWaterNoStone
				&& testState.getBlock() instanceof LiquidBlock
				&& !testFluidState.is((Fluid) (Object) this)) {
			cir.setReturnValue(false);
		}
	}
}
