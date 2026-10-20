package net.pi_guy.mod1;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.creativemodetab.ModCreativeModeTabs;
import net.pi_guy.mod1.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mod1 implements ModInitializer {
	public static final String MOD_ID = "mod-1";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
