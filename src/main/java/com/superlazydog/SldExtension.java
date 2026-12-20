package com.superlazydog;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import carpet.api.settings.SettingsManager;
import carpet.utils.Translations;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;

import java.util.Collections;
import java.util.Map;

/**
 * Carpet 扩展入口。9 条规则注册两处（同一组开关，两边改的都一样）：
 *  - Carpet 主管理器：/carpet、/carpet list 里和其他附属模组一样能看到、能改；
 *  - 本模组自己的管理器：/carpet super-lazy-dog list 只列本模组的 9 条。
 */
public final class SldExtension implements CarpetExtension {
	private static final SldExtension INSTANCE = new SldExtension();

	/** 第二个参数是本模组的命令名：/super-lazy-dog，也是它自己配置文件的标识。 */
	private static final SettingsManager SETTINGS = new SettingsManager(versionString(), SuperLazyDogMod.MOD_ID, "Super Lazy Dog");

	private SldExtension() {
	}

	public static void register() {
		CarpetServer.manageExtension(INSTANCE);
	}

	@Override
	public SettingsManager extensionSettingsManager() {
		return SETTINGS;
	}

	/** Carpet 为 /super-lazy-dog 建好命令树之后，把整棵树再挂一份到 /carpet 下面 → /carpet super-lazy-dog ... */
	@Override
	public void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext) {
		CommandNode<CommandSourceStack> root = dispatcher.getRoot();
		CommandNode<CommandSourceStack> own = root.getChild(SuperLazyDogMod.MOD_ID);
		CommandNode<CommandSourceStack> carpet = root.getChild("carpet");
		if (own == null || carpet == null || carpet.getChild(SuperLazyDogMod.MOD_ID) != null) {
			return;
		}
		LiteralArgumentBuilder<CommandSourceStack> builder = LiteralArgumentBuilder.literal(SuperLazyDogMod.MOD_ID);
		for (CommandNode<CommandSourceStack> child : own.getChildren()) {
			builder.then(child);
		}
		if (own.getCommand() != null) {
			builder.executes(own.getCommand());
		}
		carpet.addChild(builder.build());
	}

	/** 同一份规则注册进主管理器和自己的管理器。 */
	@Override
	public void onGameStarted() {
		CarpetServer.settingsManager.parseSettingsClass(SldSettings.class);
		SETTINGS.parseSettingsClass(SldSettings.class);
	}

	@Override
	public String version() {
		return versionString();
	}

	/** 版本号直接读 fabric.mod.json，升级时不用改代码。 */
	private static String versionString() {
		return FabricLoader.getInstance().getModContainer(SuperLazyDogMod.MOD_ID)
				.map(c -> c.getMetadata().getVersion().getFriendlyString())
				.orElse("dev");
	}

	/** 让 Carpet 按当前语言读本模组的 lang 文件（键形如 super-lazy-dog.rule.xxx.name 和 carpet.rule.xxx.name）。 */
	@Override
	public Map<String, String> canHasTranslations(String lang) {
		Map<String, String> map = Translations.getTranslationFromResourcePath("assets/" + SuperLazyDogMod.MOD_ID + "/lang/" + lang + ".json");
		return map == null ? Collections.emptyMap() : map;
	}
}
