package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.LavaFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 同上一条的补充：不生成圆石后，水会从上往下流进流动岩浆格把岩浆换成水。
 * 这里让岩浆格不能被水替换（只管「水进岩浆」这一方向）。
 */
@Mixin(LavaFluid.class)
public abstract class LavaFluidMixin {
	@Inject(method = "canBeReplacedWith", at = @At("HEAD"), cancellable = true)
	private void sld$lavaNotReplacedByWater(FluidState fluidState, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction,
			CallbackInfoReturnable<Boolean> cir) {
		if (SldSettings.lavaWaterNoStone && fluid.defaultFluidState().is(FluidTags.WATER)) {
			cir.setReturnValue(false);
		}
	}
}
