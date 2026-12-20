package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.LavaFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 26.x 版（canBeReplacedWith 的第 4 个参数从 Fluid 变成 FluidState）：
 * 不生成圆石后，水会从上往下流进流动岩浆格把岩浆换成水。
 * 这里让岩浆格不能被水替换（只管「水进岩浆」这一方向）。
 */
@Mixin(LavaFluid.class)
public abstract class LavaFluidMixin {
	@Inject(method = "canBeReplacedWith", at = @At("HEAD"), cancellable = true)
	private void sld$lavaNotReplacedByWater(FluidState state, BlockGetter level, BlockPos pos, FluidState other, Direction direction,
			CallbackInfoReturnable<Boolean> cir) {
		if (SldSettings.lavaWaterNoStone && other.is(FluidTags.WATER)) {
			cir.setReturnValue(false);
		}
	}
}
