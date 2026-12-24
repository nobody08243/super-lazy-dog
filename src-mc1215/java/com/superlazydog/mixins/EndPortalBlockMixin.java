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

/** 1.21.5 – 1.21.9 的 entityInside 多了 InsideBlockEffectApplier（5 个参数，还没有最后的 boolean）。 */
@Mixin(EndPortalBlock.class)
public abstract class EndPortalBlockMixin {
	@Inject(method = "entityInside", at = @At("HEAD"), cancellable = true)
	private void sld$noTeleportForNonPlayers(BlockState state, Level level, BlockPos pos, Entity entity,
			InsideBlockEffectApplier applier, CallbackInfo ci) {
		if (SldSettings.endPortalGhost && !(entity instanceof Player)) {
			ci.cancel();
		}
	}
}
