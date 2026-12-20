package com.superlazydog.mixins;

import com.superlazydog.compat.SldBlockCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 幽灵方块在玩家眼里的样子（参考 Carpet-Igny-Addition 的 transparentNightmarishBlock）：
 *  - 玩家以外的东西（生物、掉落物、箭……）能穿过去，玩家自己照常撞到
 *  - 玩家挖不动
 *  - 活塞能推穿过去
 *  - 不导红石
 */
@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {
	@Inject(method = "getDestroySpeed", at = @At("HEAD"), cancellable = true)
	private void sld$destroySpeed(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> cir) {
		if (SldBlockCompat.anyGhostEnabled() && isGhostState()) {
			cir.setReturnValue(-1.0F);
		}
	}

	@Inject(
			method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
			at = @At("HEAD"),
			cancellable = true
	)
	private void sld$collisionShape(BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
		if (!SldBlockCompat.anyGhostEnabled() || !isGhostState()) {
			return;
		}
		if (context instanceof EntityCollisionContext entityContext && !(entityContext.getEntity() instanceof Player)) {
			cir.setReturnValue(Shapes.empty());
		}
	}

	@Inject(method = "getPistonPushReaction", at = @At("HEAD"), cancellable = true)
	private void sld$pushReaction(CallbackInfoReturnable<PushReaction> cir) {
		if (SldBlockCompat.anyGhostEnabled() && isGhostState()) {
			cir.setReturnValue(PushReaction.POPPED); // 26.x: DESTROY 改名为 POPPED
		}
	}

	@Inject(method = "isRedstoneConductor", at = @At("HEAD"), cancellable = true)
	private void sld$redstoneConductor(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (SldBlockCompat.anyGhostEnabled() && isGhostState()) {
			cir.setReturnValue(false);
		}
	}

	private boolean isGhostState() {
		BlockBehaviour.BlockStateBase self = (BlockBehaviour.BlockStateBase) (Object) this;
		return SldBlockCompat.isGhostBlock(self.getBlock());
	}
}
