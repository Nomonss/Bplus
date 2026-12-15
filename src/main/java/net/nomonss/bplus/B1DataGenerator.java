package net.nomonss.bplus;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.client.data.models.ModelProvider;
import net.nomonss.bplus.datagen.ModBlockLootTableProvider;
import net.nomonss.bplus.datagen.ModBlockTagsProvider;
import net.nomonss.bplus.datagen.ModModelProvider;
import net.nomonss.bplus.datagen.ModRecipeProvider;

public class B1DataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);

	}
}
