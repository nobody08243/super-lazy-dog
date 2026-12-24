package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EndPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 末地传送门方块幽灵化（endPortalGhost）：
 * 玩家以外的实体（生物、掉落物、TNT 实体……）穿过时不触发传送，直接穿过去；
 * 玩家照原版：走进去会被传到末地 / 从末地出口传送门传回主世界。
 */
@Mixin(EndPortalBlock.class)
public abstract class EndPortalBlockMixin {
	@Inject(method = "entityInside", at = @At("HEAD"), cancellable = true)
	private void sld$noTeleportForNonPlayers(BlockState state, Level level, BlockPos pos, Entity entity,
			InsideBlockEffectApplier applier, boolean bl, CallbackInfo ci) {
		if (SldSettings.endPortalGhost && !(entity instanceof Player)) {
			ci.cancel();
		}
	}
}
