package com.superlazydog;

import net.fabricmc.api.ModInitializer;

/** Super Lazy Dog（Carpet 附属）入口：只负责注册 Carpet 扩展，见 {@link SldExtension}。 */
public class SuperLazyDogMod implements ModInitializer {
	public static final String MOD_ID = "super-lazy-dog";

	@Override
	public void onInitialize() {
		SldExtension.register();
	}
}
