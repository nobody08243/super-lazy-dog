package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EndPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 1.20 – 1.21.4 的 entityInside 是 4 个参数（还没有 InsideBlockEffectApplier）。 */
@Mixin(EndPortalBlock.class)
public abstract class EndPortalBlockMixin {
	@Inject(method = "entityInside", at = @At("HEAD"), cancellable = true)
	private void sld$noTeleportForNonPlayers(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci) {
		if (SldSettings.endPortalGhost && !(entity instanceof Player)) {
			ci.cancel();
		}
	}
}
