package com.superlazydog.mixins;

import com.superlazydog.SldSettings;
import com.superlazydog.compat.SldBlockCompat;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 爆炸抗性：
 *  - 幽灵方块 → 1200（TNT 炸不掉）
 *  - 黑曜石、哭泣的黑曜石 → 1（obsidianBlastResistanceOne）
 *  - 远古残骸 → 1（ancientDebrisBlastResistanceOne）
 * 运行时按开关取值，不改方块本身的属性。
 */
@Mixin(Block.class)
public abstract class BlockMixin {
	@Inject(method = "getExplosionResistance", at = @At("HEAD"), cancellable = true)
	private void sld$explosionResistance(CallbackInfoReturnable<Float> cir) {
		Block self = (Block) (Object) this;
		if (SldBlockCompat.anyGhostEnabled() && SldBlockCompat.isGhostBlock(self)) {
			cir.setReturnValue(1200.0F);
		} else if (SldSettings.obsidianBlastResistanceOne && SldBlockCompat.isObsidianLike(self)) {
			cir.setReturnValue(1.0F);
		} else if (SldSettings.ancientDebrisBlastResistanceOne && SldBlockCompat.isAncientDebris(self)) {
			cir.setReturnValue(1.0F);
		}
	}
}
