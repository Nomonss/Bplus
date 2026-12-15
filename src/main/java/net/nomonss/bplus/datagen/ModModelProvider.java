package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.BLACKBONE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.MAGIK_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.DEEPSLATE_MAGIK_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.MAGIK_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(Kitems.BLACKBONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.BLACKBONE_BONEMEAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK_RAW_ORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.BARNACLE_TOOTH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK_WAND, ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
