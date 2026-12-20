package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import com.superlazydog.compat.SldBlockCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

/**
 * 含水方块炸不掉的原因：原版取「方块抗性」和「里面水的抗性(100)」里更大的那个，
 * 水把爆炸能量吃光了。开关打开后含水方块只看方块自己的抗性。
 * TNT、TNT 矿车、苦力怕等都走这个方法。
 */
@Mixin(ExplosionDamageCalculator.class)
public abstract class ExplosionDamageCalculatorMixin {
	@Inject(method = "getBlockExplosionResistance", at = @At("HEAD"), cancellable = true)
	private void sld$waterloggedBlast(Explosion explosion, BlockGetter level, BlockPos pos, BlockState state, FluidState fluid, CallbackInfoReturnable<Optional<Float>> cir) {
		if (SldSettings.waterloggedBlocksBlastable && SldBlockCompat.isWaterlogged(state)) {
			cir.setReturnValue(Optional.of(state.getBlock().getExplosionResistance()));
		}
	}
}
