package net.pendesu.ll;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import net.pendesu.ll.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LibrariesLegends implements ModInitializer {
	public static final String MOD_ID = "librarieslegends";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}
