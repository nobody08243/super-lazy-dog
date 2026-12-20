package com.superlazydog.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.superlazydog.compat.SldBlockCompat;
import com.superlazydog.ghost.GhostRestore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 活塞穿过幽灵方块（参考 Carpet-Igny-Addition 的 transparentNightmarishBlock）：
 *  - moveBlocks 期间记下被换掉的幽灵方块，事后由 GhostRestore 放回
 *  - isPushable：允许破坏方块时，幽灵方块对活塞来说可推
 *  - triggerEvent：活塞收回时不要删掉幽灵方块
 */
@Mixin(PistonBaseBlock.class)
public abstract class PistonBaseBlockMixin {
	@WrapMethod(method = "moveBlocks")
	private boolean sld$wrapMoveBlocks(Level level, BlockPos pos, Direction direction, boolean extending, Operation<Boolean> original) {
		if (!SldBlockCompat.anyGhostEnabled()) {
			return original.call(level, pos, direction, extending);
		}
		GhostRestore.beginPistonMove();
		try {
			return original.call(level, pos, direction, extending);
		} finally {
			GhostRestore.endPistonMove(level);
		}
	}

	@Inject(method = "isPushable", at = @At("RETURN"), cancellable = true)
	private static void sld$isPushable(BlockState state, Level level, BlockPos pos, Direction direction, boolean allowDestroy, Direction pistonFacing, CallbackInfoReturnable<Boolean> cir) {
		if (SldBlockCompat.anyGhostEnabled() && SldBlockCompat.isGhostBlock(state.getBlock())) {
			cir.setReturnValue(allowDestroy);
		}
	}

	@Redirect(
			method = "triggerEvent",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z")
	)
	private boolean sld$keepGhostOnRetract(Level level, BlockPos pos, boolean moving) {
		if (SldBlockCompat.anyGhostEnabled() && SldBlockCompat.isGhostBlock(level.getBlockState(pos).getBlock())) {
			return false;
		}
		return level.removeBlock(pos, moving);
	}
}
