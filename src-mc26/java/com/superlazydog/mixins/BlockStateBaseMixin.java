package com.superlazydog.mixins;

import com.superlazydog.compat.SldBlockCompat;
import com.superlazydog.ghost.GhostRestore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SupportType;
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

	/**
	 * 幽灵方块对「支撑面」判定来说算完整方块：铁轨要 RIGID（12x12 撑到顶）、火把要 CENTER 等，
	 * 末地传送门框架（13/16 高）和末地传送门方块（无碰撞）原版都撑不住；
	 * 活塞刚把幽灵方块顶掉、等着放回的那一小会儿（GhostRestore.isPending）也算撑住。
	 */
	@Inject(
			method = "isFaceSturdy(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Lnet/minecraft/world/level/block/SupportType;)Z",
			at = @At("HEAD"),
			cancellable = true
	)
	private void sld$faceSturdy(BlockGetter level, BlockPos pos, Direction direction, SupportType supportType, CallbackInfoReturnable<Boolean> cir) {
		if (isGhostState() || GhostRestore.isPending(level, pos)) {
			cir.setReturnValue(true);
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
