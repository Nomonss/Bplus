package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.tags.ModTags;

import java.util.concurrent.CompletableFuture;


public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.BLACKBONE_BLOCK)
                .add(ModBlocks.MAGIK_BLOCK)
                .add(ModBlocks.MAGIK_ORE)
                .add(ModBlocks.DEEPSLATE_MAGIK_ORE)
                .add(ModBlocks.SMOOTH_STONE_STAIRS)
                //Terracotta Stuff
                //Slabs
                .add(ModBlocks.TERRACOTTA_SLAB)
                .add(ModBlocks.WHITE_TERRACOTTA_SLAB)
                .add(ModBlocks.ORANGE_TERRACOTTA_SLAB)
                .add(ModBlocks.MAGENTA_TERRACOTTA_SLAB)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB)
                .add(ModBlocks.YELLOW_TERRACOTTA_SLAB)
                .add(ModBlocks.LIME_TERRACOTTA_SLAB)
                .add(ModBlocks.PINK_TERRACOTTA_SLAB)
                .add(ModBlocks.GRAY_TERRACOTTA_SLAB)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB)
                .add(ModBlocks.CYAN_TERRACOTTA_SLAB)
                .add(ModBlocks.PURPLE_TERRACOTTA_SLAB)
                .add(ModBlocks.BLUE_TERRACOTTA_SLAB)
                .add(ModBlocks.BROWN_TERRACOTTA_SLAB)
                .add(ModBlocks.GREEN_TERRACOTTA_SLAB)
                .add(ModBlocks.RED_TERRACOTTA_SLAB)
                .add(ModBlocks.BLACK_TERRACOTTA_SLAB)
                //Stairs
                .add(ModBlocks.TERRACOTTA_STAIRS)
                .add(ModBlocks.WHITE_TERRACOTTA_STAIRS)
                .add(ModBlocks.ORANGE_TERRACOTTA_STAIRS)
                .add(ModBlocks.MAGENTA_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS)
                .add(ModBlocks.YELLOW_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIME_TERRACOTTA_STAIRS)
                .add(ModBlocks.PINK_TERRACOTTA_STAIRS)
                .add(ModBlocks.GRAY_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS)
                .add(ModBlocks.CYAN_TERRACOTTA_STAIRS)
                .add(ModBlocks.PURPLE_TERRACOTTA_STAIRS)
                .add(ModBlocks.BLUE_TERRACOTTA_STAIRS)
                .add(ModBlocks.BROWN_TERRACOTTA_STAIRS)
                .add(ModBlocks.GREEN_TERRACOTTA_STAIRS)
                .add(ModBlocks.RED_TERRACOTTA_STAIRS)
                .add(ModBlocks.BLACK_TERRACOTTA_STAIRS)
                //Walls
                .add(ModBlocks.TERRACOTTA_WALL)
                .add(ModBlocks.WHITE_TERRACOTTA_WALL)
                .add(ModBlocks.ORANGE_TERRACOTTA_WALL)
                .add(ModBlocks.MAGENTA_TERRACOTTA_WALL)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL)
                .add(ModBlocks.YELLOW_TERRACOTTA_WALL)
                .add(ModBlocks.LIME_TERRACOTTA_WALL)
                .add(ModBlocks.PINK_TERRACOTTA_WALL)
                .add(ModBlocks.GRAY_TERRACOTTA_WALL)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL)
                .add(ModBlocks.CYAN_TERRACOTTA_WALL)
                .add(ModBlocks.PURPLE_TERRACOTTA_WALL)
                .add(ModBlocks.BLUE_TERRACOTTA_WALL)
                .add(ModBlocks.BROWN_TERRACOTTA_WALL)
                .add(ModBlocks.GREEN_TERRACOTTA_WALL)
                .add(ModBlocks.RED_TERRACOTTA_WALL)
                .add(ModBlocks.BLACK_TERRACOTTA_WALL);
        valueLookupBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.BLACKBONE_BLOCK);
        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.MAGIK_ORE)
                .add(ModBlocks.MAGIK_BLOCK)
                .add(ModBlocks.DEEPSLATE_MAGIK_ORE);
        valueLookupBuilder(BlockTags.STAIRS)
                .add(ModBlocks.SMOOTH_STONE_STAIRS)
                //Terracotta Stairs
                .add(ModBlocks.TERRACOTTA_STAIRS)
                .add(ModBlocks.WHITE_TERRACOTTA_STAIRS)
                .add(ModBlocks.ORANGE_TERRACOTTA_STAIRS)
                .add(ModBlocks.MAGENTA_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS)
                .add(ModBlocks.YELLOW_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIME_TERRACOTTA_STAIRS)
                .add(ModBlocks.PINK_TERRACOTTA_STAIRS)
                .add(ModBlocks.GRAY_TERRACOTTA_STAIRS)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS)
                .add(ModBlocks.CYAN_TERRACOTTA_STAIRS)
                .add(ModBlocks.PURPLE_TERRACOTTA_STAIRS)
                .add(ModBlocks.BLUE_TERRACOTTA_STAIRS)
                .add(ModBlocks.BROWN_TERRACOTTA_STAIRS)
                .add(ModBlocks.GREEN_TERRACOTTA_STAIRS)
                .add(ModBlocks.RED_TERRACOTTA_STAIRS)
                .add(ModBlocks.BLACK_TERRACOTTA_STAIRS);
        valueLookupBuilder(BlockTags.SLABS)
                //Terracotta Slabs
                .add(ModBlocks.TERRACOTTA_SLAB)
                .add(ModBlocks.WHITE_TERRACOTTA_SLAB)
                .add(ModBlocks.ORANGE_TERRACOTTA_SLAB)
                .add(ModBlocks.MAGENTA_TERRACOTTA_SLAB)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB)
                .add(ModBlocks.YELLOW_TERRACOTTA_SLAB)
                .add(ModBlocks.LIME_TERRACOTTA_SLAB)
                .add(ModBlocks.PINK_TERRACOTTA_SLAB)
                .add(ModBlocks.GRAY_TERRACOTTA_SLAB)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB)
                .add(ModBlocks.CYAN_TERRACOTTA_SLAB)
                .add(ModBlocks.PURPLE_TERRACOTTA_SLAB)
                .add(ModBlocks.BLUE_TERRACOTTA_SLAB)
                .add(ModBlocks.BROWN_TERRACOTTA_SLAB)
                .add(ModBlocks.GREEN_TERRACOTTA_SLAB)
                .add(ModBlocks.RED_TERRACOTTA_SLAB)
                .add(ModBlocks.BLACK_TERRACOTTA_SLAB);
        valueLookupBuilder(BlockTags.WALLS)
                //Terracotta Walls
                .add(ModBlocks.TERRACOTTA_WALL)
                .add(ModBlocks.WHITE_TERRACOTTA_WALL)
                .add(ModBlocks.ORANGE_TERRACOTTA_WALL)
                .add(ModBlocks.MAGENTA_TERRACOTTA_WALL)
                .add(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL)
                .add(ModBlocks.YELLOW_TERRACOTTA_WALL)
                .add(ModBlocks.LIME_TERRACOTTA_WALL)
                .add(ModBlocks.PINK_TERRACOTTA_WALL)
                .add(ModBlocks.GRAY_TERRACOTTA_WALL)
                .add(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL)
                .add(ModBlocks.CYAN_TERRACOTTA_WALL)
                .add(ModBlocks.PURPLE_TERRACOTTA_WALL)
                .add(ModBlocks.BLUE_TERRACOTTA_WALL)
                .add(ModBlocks.BROWN_TERRACOTTA_WALL)
                .add(ModBlocks.GREEN_TERRACOTTA_WALL)
                .add(ModBlocks.RED_TERRACOTTA_WALL)
                .add(ModBlocks.BLACK_TERRACOTTA_WALL)
                .add(ModBlocks.SMOOTH_STONE_WALL);
        valueLookupBuilder(ModTags.Blocks.INCORRECT_FOR_TITANIUM_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);
        valueLookupBuilder(ModTags.Blocks.NEEDS_TITANIUM_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);


    }
}
