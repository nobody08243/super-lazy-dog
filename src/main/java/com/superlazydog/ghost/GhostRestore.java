package com.superlazydog.ghost;

import com.superlazydog.compat.SldBlockCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * 活塞穿过幽灵方块后把方块放回来（参考 Carpet-Igny-Addition 的 transparentNightmarishBlock）。
 *
 * 活塞推进/收回时会把挡路的幽灵方块替换成空气；这里在活塞动作期间记下被移走的方块
 * （方块状态 + 方块实体里的东西），等位置空出来约 1 秒后原样放回。
 * 记录只在内存里：服务器中途关闭会丢；/setblock、/fill 等手动改动不受影响。
 */
public final class GhostRestore {
	/** 活塞通过后等多少 tick 再放回方块（20 tick = 1 秒）。 */
	private static final int RESTORE_DELAY_TICKS = 20;

	/** 活塞推动期间被移走、还没确认位置变空的记录。 */
	private static final Map<Level, Map<BlockPos, Saved>> REMOVED = new WeakHashMap<>();
	/** 位置已变空、正在倒计时等放回的记录。 */
	private static final Map<Level, Map<BlockPos, Saved>> PENDING = new WeakHashMap<>();

	private static int pistonMoveDepth = 0;

	private GhostRestore() {
	}

	private static final class Saved {
		final BlockState state;
		final CompoundTag nbt;
		int timer;

		Saved(BlockState state, CompoundTag nbt, int timer) {
			this.state = state;
			this.nbt = nbt;
			this.timer = timer;
		}
	}

	// ---- 活塞动作开始 / 结束

	public static void beginPistonMove() {
		pistonMoveDepth++;
	}

	public static void endPistonMove(Level level) {
		if (pistonMoveDepth > 0) {
			pistonMoveDepth--;
		}
		if (pistonMoveDepth > 0) {
			return;
		}
		synchronized (GhostRestore.class) {
			Map<BlockPos, Saved> removed = REMOVED.remove(level);
			if (removed == null || removed.isEmpty()) {
				return;
			}
			// 没等到「变空」的残留记录：只要方块已经不在原位，也排队放回
			for (Map.Entry<BlockPos, Saved> entry : removed.entrySet()) {
				BlockPos pos = entry.getKey();
				Saved saved = entry.getValue();
				if (level.getBlockState(pos) != saved.state) {
					saved.timer = RESTORE_DELAY_TICKS;
					PENDING.computeIfAbsent(level, k -> new HashMap<>()).put(pos, saved);
				}
			}
		}
	}

	// ---- Level 钩子

	/** 这个位置是不是有幽灵方块正在等待放回（活塞刚穿过去、还没放回的那一小会儿）。 */
	public static boolean isPending(BlockGetter level, BlockPos pos) {
		if (!(level instanceof Level lvl)) {
			return false;
		}
		synchronized (GhostRestore.class) {
			Map<BlockPos, Saved> pending = PENDING.get(lvl);
			if (pending != null && pending.containsKey(pos)) {
				return true;
			}
			Map<BlockPos, Saved> removed = REMOVED.get(lvl);
			return removed != null && removed.containsKey(pos);
		}
	}

	/** Level.setBlock 之前：活塞动作期间，幽灵方块被换掉就记下来。 */
	public static void onSetBlockHead(Level level, BlockPos pos, BlockState newState) {
		if (pistonMoveDepth <= 0 || !SldBlockCompat.anyGhostEnabled()) {
			return;
		}
		BlockState oldState = level.getBlockState(pos);
		if (!SldBlockCompat.isGhostBlock(oldState.getBlock()) || SldBlockCompat.isGhostBlock(newState.getBlock())) {
			return;
		}
		CompoundTag nbt = null;
		if (oldState.hasBlockEntity()) {
			BlockEntity be = level.getBlockEntity(pos);
			if (be != null) {
				try {
					nbt = be.saveWithFullMetadata(level.registryAccess());
				} catch (Throwable ignored) {
					nbt = null;
				}
			}
		}
		synchronized (GhostRestore.class) {
			REMOVED.computeIfAbsent(level, k -> new HashMap<>()).put(pos.immutable(), new Saved(oldState, nbt, 0));
		}
	}

	/** Level.setBlock 之后：位置确实变空了，开始倒计时放回。 */
	public static void onSetBlockReturn(Level level, BlockPos pos, BlockState newState, boolean success) {
		if (!success || !newState.isAir()) {
			return;
		}
		synchronized (GhostRestore.class) {
			Map<BlockPos, Saved> removed = REMOVED.get(level);
			if (removed == null) {
				return;
			}
			Saved saved = removed.remove(pos);
			if (saved == null) {
				return;
			}
			saved.timer = RESTORE_DELAY_TICKS;
			PENDING.computeIfAbsent(level, k -> new HashMap<>()).put(pos.immutable(), saved);
		}
	}

	/** Level.tickBlockEntities 末尾：倒计时到、位置还是空的就放回方块。 */
	public static void tick(Level level) {
		synchronized (GhostRestore.class) {
			Map<BlockPos, Saved> pending = PENDING.get(level);
			if (pending == null || pending.isEmpty()) {
				return;
			}
			Iterator<Map.Entry<BlockPos, Saved>> iterator = pending.entrySet().iterator();
			while (iterator.hasNext()) {
				Map.Entry<BlockPos, Saved> entry = iterator.next();
				Saved saved = entry.getValue();
				if (saved.timer > 0) {
					saved.timer--;
					continue;
				}
				BlockPos pos = entry.getKey();
				// 活塞头之类的还占着位置就继续等
				if (!level.getBlockState(pos).isAir()) {
					continue;
				}
				iterator.remove();
				try {
					level.setBlock(pos, saved.state, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
					if (saved.nbt != null) {
						BlockEntity be = BlockEntity.loadStatic(pos, saved.state, saved.nbt, level.registryAccess());
						if (be != null) {
							level.setBlockEntity(be);
						}
					}
				} catch (Throwable ignored) {
					// 这一块放回失败不影响其它记录
				}
			}
		}
	}
}
