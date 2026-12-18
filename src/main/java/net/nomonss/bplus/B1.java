package net.nomonss.bplus;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;
import net.nomonss.bplus.registries.ModFuels;
import net.nomonss.creativemodetab.ModCreativeModeTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class B1 implements ModInitializer {
	public static final String MOD_ID = "bplus";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		Kitems.registerKitems();
		ModBlocks.registerModBlocks();
		ModFuels.registerFuel();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
