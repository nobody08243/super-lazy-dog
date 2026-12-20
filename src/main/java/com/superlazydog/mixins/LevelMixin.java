package com.superlazydog.mixins;

import com.superlazydog.ghost.GhostRestore;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 给 GhostRestore 提供数据：活塞动作期间记下被换掉的幽灵方块，tick 里把方块放回去。 */
@Mixin(Level.class)
public abstract class LevelMixin {
	@Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z", at = @At("HEAD"))
	private void sld$recordGhost(BlockPos pos, BlockState newState, int flags, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
		Level self = (Level) (Object) this;
		if (!self.isClientSide()) {
			GhostRestore.onSetBlockHead(self, pos, newState);
		}
	}

	@Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z", at = @At("RETURN"))
	private void sld$afterSetBlock(BlockPos pos, BlockState newState, int flags, int recursionLeft, CallbackInfoReturnable<Boolean> cir) {
		Level self = (Level) (Object) this;
		if (!self.isClientSide()) {
			GhostRestore.onSetBlockReturn(self, pos, newState, Boolean.TRUE.equals(cir.getReturnValue()));
		}
	}

	@Inject(method = "tickBlockEntities", at = @At("TAIL"))
	private void sld$tickGhostRestore(CallbackInfo ci) {
		Level self = (Level) (Object) this;
		if (!self.isClientSide()) {
			GhostRestore.tick(self);
		}
	}
}
