package com.superlazydog;

import carpet.api.settings.Rule;
import carpet.api.settings.RuleCategory;

/**
 * 本模组全部 9 个开关，默认全关（关着 = 原版）。
 * 效果都是运行时读这些开关，不改方块和注册表，所以关掉后立刻恢复原版。
 */
public final class SldSettings {
	private SldSettings() {
	}

	// ---- 爆炸

	/** 含水方块被炸到时像普通方块一样被炸掉，不再被里面的水挡住。 */
	@Rule(categories = {RuleCategory.TNT, RuleCategory.FEATURE})
	public static boolean waterloggedBlocksBlastable = false;

	/** 黑曜石、哭泣的黑曜石的爆炸抗性从 1200 变成 1，TNT 能炸掉。 */
	@Rule(categories = {RuleCategory.TNT, RuleCategory.FEATURE})
	public static boolean obsidianBlastResistanceOne = false;

	/** 远古残骸（下界残骸）的爆炸抗性从 1200 变成 1，TNT 能炸掉。 */
	@Rule(categories = {RuleCategory.TNT, RuleCategory.FEATURE})
	public static boolean ancientDebrisBlastResistanceOne = false;

	// ---- 岩浆与水

	/** 流动岩浆前后左右碰水时不再变成圆石（正上方有水、黑曜石、石头、玄武岩照原版）。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean lavaWaterNoStone = false;

	// ---- 幽灵方块（效果参考 Carpet-Igny-Addition 的 transparentNightmarishBlock）
	// 幽灵方块：玩家以外的实体和活塞能穿过，玩家挖不动、TNT 炸不掉、不导红石。

	/** 紫水晶母岩幽灵化。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean buddingAmethystGhost = false;

	/** 试炼刷怪笼幽灵化。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean trialSpawnerGhost = false;

	/** 宝库幽灵化（普通宝库和不祥宝库共用这一个开关）。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean vaultGhost = false;

	/** 强化深板岩幽灵化。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean reinforcedDeepslateGhost = false;

	/** 末地传送门框架幽灵化。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean endPortalFrameGhost = false;

	/** 末地传送门方块幽灵化（单独开关；玩家踩进去照原版传送，其它实体不传送）。 */
	@Rule(categories = {RuleCategory.FEATURE, RuleCategory.SURVIVAL})
	public static boolean endPortalGhost = false;
}
