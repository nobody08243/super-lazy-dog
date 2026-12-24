package com.superlazydog.compat;

import com.superlazydog.SldSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * 本模组唯一直接点名方块的地方（移植到新 MC 版本时主要看这里）：
 * 含水判定 + 爆炸抗性名单 + 5 个幽灵方块和它们各自的开关。
 */
public final class SldBlockCompat {
	private SldBlockCompat() {
	}

	/** 方块状态带 waterlogged=true。 */
	public static boolean isWaterlogged(BlockState state) {
		return state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED);
	}

	/** 黑曜石、哭泣的黑曜石。 */
	public static boolean isObsidianLike(Block block) {
		return block == Blocks.OBSIDIAN || block == Blocks.CRYING_OBSIDIAN;
	}

	/** 远古残骸（下界残骸）。 */
	public static boolean isAncientDebris(Block block) {
		return block == Blocks.ANCIENT_DEBRIS;
	}

	/**
	 * 这个方块是不是「已开启开关的幽灵方块」。
	 * 宝库只有一个方块 id，普通宝库和不祥宝库靠状态区分，所以共用 vaultGhost。
	 */
	public static boolean isGhostBlock(Block block) {
		if (block == Blocks.BUDDING_AMETHYST) {
			return SldSettings.buddingAmethystGhost;
		}
		if (block == Blocks.TRIAL_SPAWNER) {
			return SldSettings.trialSpawnerGhost;
		}
		if (block == Blocks.VAULT) {
			return SldSettings.vaultGhost;
		}
		if (block == Blocks.REINFORCED_DEEPSLATE) {
			return SldSettings.reinforcedDeepslateGhost;
		}
		if (block == Blocks.END_PORTAL_FRAME) {
			return SldSettings.endPortalFrameGhost;
		}
		if (block == Blocks.END_PORTAL) {
			return SldSettings.endPortalGhost;
		}
		return false;
	}

	/** 任意一个幽灵开关开着 → true（给高频调用的地方先挡一道）。 */
	public static boolean anyGhostEnabled() {
		return SldSettings.buddingAmethystGhost
				|| SldSettings.trialSpawnerGhost
				|| SldSettings.vaultGhost
				|| SldSettings.reinforcedDeepslateGhost
				|| SldSettings.endPortalFrameGhost
				|| SldSettings.endPortalGhost;
	}
}
