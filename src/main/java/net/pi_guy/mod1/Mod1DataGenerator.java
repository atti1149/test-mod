package net.pi_guy.mod1;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.pi_guy.mod1.datagen.ModBlockLootTableProvider;
import net.pi_guy.mod1.datagen.ModBlockTagsProvider;
import net.pi_guy.mod1.datagen.ModModelProvider;
import net.pi_guy.mod1.datagen.ModRecipeProvider;

public class Mod1DataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
