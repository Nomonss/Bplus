package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.level.block.Blocks;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.BArmorMaterials;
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
        blockModelGenerators.family(Blocks.SMOOTH_STONE)
                .stairs(ModBlocks.SMOOTH_STONE_STAIRS)
                        .wall(ModBlocks.SMOOTH_STONE_WALL);
        //Terracotta Stuff
        blockModelGenerators.family(Blocks.TERRACOTTA)
                .stairs(ModBlocks.TERRACOTTA_STAIRS)
                .slab(ModBlocks.TERRACOTTA_SLAB)
                .wall(ModBlocks.TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.WHITE_TERRACOTTA)
                .stairs(ModBlocks.WHITE_TERRACOTTA_STAIRS)
                .slab(ModBlocks.WHITE_TERRACOTTA_SLAB)
                .wall(ModBlocks.WHITE_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.ORANGE_TERRACOTTA)
                .stairs(ModBlocks.ORANGE_TERRACOTTA_STAIRS)
                .slab(ModBlocks.ORANGE_TERRACOTTA_SLAB)
                .wall(ModBlocks.ORANGE_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.MAGENTA_TERRACOTTA)
                .stairs(ModBlocks.MAGENTA_TERRACOTTA_STAIRS)
                .slab(ModBlocks.MAGENTA_TERRACOTTA_SLAB)
                .wall(ModBlocks.MAGENTA_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.LIGHT_BLUE_TERRACOTTA)
                .stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS)
                .slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB)
                .wall(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.YELLOW_TERRACOTTA)
                .stairs(ModBlocks.YELLOW_TERRACOTTA_STAIRS)
                .slab(ModBlocks.YELLOW_TERRACOTTA_SLAB)
                .wall(ModBlocks.YELLOW_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.LIME_TERRACOTTA)
                .stairs(ModBlocks.LIME_TERRACOTTA_STAIRS)
                .slab(ModBlocks.LIME_TERRACOTTA_SLAB)
                .wall(ModBlocks.LIME_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.PINK_TERRACOTTA)
                .stairs(ModBlocks.PINK_TERRACOTTA_STAIRS)
                .slab(ModBlocks.PINK_TERRACOTTA_SLAB)
                .wall(ModBlocks.PINK_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.GRAY_TERRACOTTA)
                .stairs(ModBlocks.GRAY_TERRACOTTA_STAIRS)
                .slab(ModBlocks.GRAY_TERRACOTTA_SLAB)
                .wall(ModBlocks.GRAY_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.LIGHT_GRAY_TERRACOTTA)
                .stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS)
                .slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB)
                .wall(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.CYAN_TERRACOTTA)
                .stairs(ModBlocks.CYAN_TERRACOTTA_STAIRS)
                .slab(ModBlocks.CYAN_TERRACOTTA_SLAB)
                .wall(ModBlocks.CYAN_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.PURPLE_TERRACOTTA)
                .stairs(ModBlocks.PURPLE_TERRACOTTA_STAIRS)
                .slab(ModBlocks.PURPLE_TERRACOTTA_SLAB)
                .wall(ModBlocks.PURPLE_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.BLUE_TERRACOTTA)
                .stairs(ModBlocks.BLUE_TERRACOTTA_STAIRS)
                .slab(ModBlocks.BLUE_TERRACOTTA_SLAB)
                .wall(ModBlocks.BLUE_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.BROWN_TERRACOTTA)
                .stairs(ModBlocks.BROWN_TERRACOTTA_STAIRS)
                .slab(ModBlocks.BROWN_TERRACOTTA_SLAB)
                .wall(ModBlocks.BROWN_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.GREEN_TERRACOTTA)
                .stairs(ModBlocks.GREEN_TERRACOTTA_STAIRS)
                .slab(ModBlocks.GREEN_TERRACOTTA_SLAB)
                .wall(ModBlocks.GREEN_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.RED_TERRACOTTA)
                .stairs(ModBlocks.RED_TERRACOTTA_STAIRS)
                .slab(ModBlocks.RED_TERRACOTTA_SLAB)
                .wall(ModBlocks.RED_TERRACOTTA_WALL);

        blockModelGenerators.family(Blocks.BLACK_TERRACOTTA)
                .stairs(ModBlocks.BLACK_TERRACOTTA_STAIRS)
                .slab(ModBlocks.BLACK_TERRACOTTA_SLAB)
                .wall(ModBlocks.BLACK_TERRACOTTA_WALL);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(Kitems.BLACKBONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.BLACKBONE_BONEMEAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK_RAW_ORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.BARNACLE_TOOTH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_HORSE_ARMOR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_NAUTILUS_ARMOR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.MAGIK_WAND, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(Kitems.TITANIUM_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateSpear(Kitems.TITANIUM_SPEAR);

        itemModelGenerators.generateTrimmableItem(Kitems.TITANIUM_HELMET, BArmorMaterials.TITANIUM_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(Kitems.TITANIUM_CHESTPLATE, BArmorMaterials.TITANIUM_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(Kitems.TITANIUM_LEGGINGS, BArmorMaterials.TITANIUM_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(Kitems.TITANIUM_BOOTS, BArmorMaterials.TITANIUM_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
    }
}
