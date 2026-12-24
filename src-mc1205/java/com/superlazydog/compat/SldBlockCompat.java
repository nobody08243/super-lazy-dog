package com.superlazydog.compat;

import com.superlazydog.SldSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * 1.20.x 版（没有试炼刷怪笼和宝库方块）：含水判定 + 爆炸抗性名单 + 3 个幽灵方块。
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

	/** 这个方块是不是「已开启开关的幽灵方块」。 */
	public static boolean isGhostBlock(Block block) {
		if (block == Blocks.BUDDING_AMETHYST) {
			return SldSettings.buddingAmethystGhost;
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
				|| SldSettings.reinforcedDeepslateGhost
				|| SldSettings.endPortalFrameGhost
				|| SldSettings.endPortalGhost;
	}
}
