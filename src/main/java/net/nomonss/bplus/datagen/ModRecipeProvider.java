package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                List<ItemLike> MAGIK_SMELTABLES = List.of(Kitems.MAGIK_RAW_ORE, ModBlocks.MAGIK_ORE, ModBlocks.DEEPSLATE_MAGIK_ORE);
                oreSmelting(MAGIK_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Kitems.MAGIK, 0.25f, 100, "magik");
                oreBlasting(MAGIK_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Kitems.MAGIK, 0.25f, 50, "magik");
                nineBlockStorageRecipes(RecipeCategory.MISC, Kitems.MAGIK, RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGIK_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, Kitems.BLACKBONE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACKBONE_BLOCK);
                shaped(RecipeCategory.MISC, ModBlocks.DEEPSLATE_MAGIK_ORE)
                        .pattern("RR")
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .group("magik")
                        .save(output);
                shapeless(RecipeCategory.MISC,Kitems.BLACKBONE_BONEMEAL )
                        .unlockedBy(getHasName(Kitems.BLACKBONE), has(Kitems.BLACKBONE))
                        .requires(Kitems.BLACKBONE)
                        .group("blackbone")
                        .save(output,"blackbone_bonemeal_from_blackbone");
                shaped(RecipeCategory.MISC, Kitems.TITANIUM_INGOT, 6) //idks
                        .pattern("RRD")
                        .pattern("RBD")
                        .pattern("BB ")
                        .define('R', Items.IRON_INGOT)
                        .define('B', Items.COPPER_INGOT)
                        .define('D', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("titanium")
                        .save(output);
                shaped(RecipeCategory.MISC, Kitems.MAGIK_WAND)
                        .pattern(" R ")
                        .pattern(" B ")
                        .pattern(" B ")
                        .define('R', Kitems.MAGIK)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Kitems.MAGIK), has(Kitems.MAGIK))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("magik_wand")
                        .save(output);
                shaped(RecipeCategory.COMBAT, Items.TRIDENT)
                        .pattern(" TH")
                        .pattern(" ST")
                        .pattern("C  ")
                        .define('T', Kitems.BARNACLE_TOOTH)
                        .define('H', Items.HEART_OF_THE_SEA)
                        .define('S', Items.PRISMARINE_SHARD)
                        .define('C', Items.PRISMARINE_CRYSTALS)
                        .unlockedBy(getHasName(Kitems.BARNACLE_TOOTH), has(Kitems.BARNACLE_TOOTH))
                        .unlockedBy(getHasName(Items.HEART_OF_THE_SEA), has(Items.HEART_OF_THE_SEA))
                        .unlockedBy(getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_SHARD))
                        .unlockedBy(getHasName(Items.PRISMARINE_CRYSTALS), has(Items.PRISMARINE_CRYSTALS))
                        .unlockedBy(getHasName(Items.TRIDENT), has(Items.TRIDENT))
                        .group("trident")
                        .save(output);
                stairBuilder(ModBlocks.SMOOTH_STONE_STAIRS, Ingredient.of(Blocks.SMOOTH_STONE))
                        .unlockedBy(getHasName(Blocks.SMOOTH_STONE), has(Blocks.SMOOTH_STONE))
                        .group("smooth_stone_stairs")
                        .save(output);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_WALL, Blocks.SMOOTH_STONE);
                //Terracotta Stuff
                stairBuilder(ModBlocks.TERRACOTTA_STAIRS, Ingredient.of(Blocks.TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.TERRACOTTA), has(Blocks.TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_SLAB, Blocks.TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRACOTTA_WALL, Blocks.TERRACOTTA);

                stairBuilder(ModBlocks.WHITE_TERRACOTTA_STAIRS, Ingredient.of(Blocks.WHITE_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.WHITE_TERRACOTTA), has(Blocks.WHITE_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_SLAB, Blocks.WHITE_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_TERRACOTTA_WALL, Blocks.WHITE_TERRACOTTA);

                stairBuilder(ModBlocks.ORANGE_TERRACOTTA_STAIRS, Ingredient.of(Blocks.ORANGE_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.ORANGE_TERRACOTTA), has(Blocks.ORANGE_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_SLAB, Blocks.ORANGE_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_TERRACOTTA_WALL, Blocks.ORANGE_TERRACOTTA);

                stairBuilder(ModBlocks.MAGENTA_TERRACOTTA_STAIRS, Ingredient.of(Blocks.MAGENTA_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.MAGENTA_TERRACOTTA), has(Blocks.MAGENTA_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_SLAB, Blocks.MAGENTA_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_TERRACOTTA_WALL, Blocks.MAGENTA_TERRACOTTA);

                stairBuilder(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS, Ingredient.of(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.LIGHT_BLUE_TERRACOTTA), has(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB, Blocks.LIGHT_BLUE_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL, Blocks.LIGHT_BLUE_TERRACOTTA);

                stairBuilder(ModBlocks.YELLOW_TERRACOTTA_STAIRS, Ingredient.of(Blocks.YELLOW_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.YELLOW_TERRACOTTA), has(Blocks.YELLOW_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_SLAB, Blocks.YELLOW_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_TERRACOTTA_WALL, Blocks.YELLOW_TERRACOTTA);

                stairBuilder(ModBlocks.LIME_TERRACOTTA_STAIRS, Ingredient.of(Blocks.LIME_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.LIME_TERRACOTTA), has(Blocks.LIME_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_SLAB, Blocks.LIME_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_TERRACOTTA_WALL, Blocks.LIME_TERRACOTTA);

                stairBuilder(ModBlocks.PINK_TERRACOTTA_STAIRS, Ingredient.of(Blocks.PINK_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.PINK_TERRACOTTA), has(Blocks.PINK_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_SLAB, Blocks.PINK_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_TERRACOTTA_WALL, Blocks.PINK_TERRACOTTA);

                stairBuilder(ModBlocks.GRAY_TERRACOTTA_STAIRS, Ingredient.of(Blocks.GRAY_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.GRAY_TERRACOTTA), has(Blocks.GRAY_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_SLAB, Blocks.GRAY_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_TERRACOTTA_WALL, Blocks.GRAY_TERRACOTTA);

                stairBuilder(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS, Ingredient.of(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.LIGHT_GRAY_TERRACOTTA), has(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB, Blocks.LIGHT_GRAY_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL, Blocks.LIGHT_GRAY_TERRACOTTA);

                stairBuilder(ModBlocks.CYAN_TERRACOTTA_STAIRS, Ingredient.of(Blocks.CYAN_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.CYAN_TERRACOTTA), has(Blocks.CYAN_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_SLAB, Blocks.CYAN_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_TERRACOTTA_WALL, Blocks.CYAN_TERRACOTTA);

                stairBuilder(ModBlocks.PURPLE_TERRACOTTA_STAIRS, Ingredient.of(Blocks.PURPLE_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.PURPLE_TERRACOTTA), has(Blocks.PURPLE_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_SLAB, Blocks.PURPLE_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_TERRACOTTA_WALL, Blocks.PURPLE_TERRACOTTA);

                stairBuilder(ModBlocks.BLUE_TERRACOTTA_STAIRS, Ingredient.of(Blocks.BLUE_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.BLUE_TERRACOTTA), has(Blocks.BLUE_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_SLAB, Blocks.BLUE_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_TERRACOTTA_WALL, Blocks.BLUE_TERRACOTTA);

                stairBuilder(ModBlocks.BROWN_TERRACOTTA_STAIRS, Ingredient.of(Blocks.BROWN_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.BROWN_TERRACOTTA), has(Blocks.BROWN_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_SLAB, Blocks.BROWN_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_TERRACOTTA_WALL, Blocks.BROWN_TERRACOTTA);

                stairBuilder(ModBlocks.GREEN_TERRACOTTA_STAIRS, Ingredient.of(Blocks.GREEN_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.GREEN_TERRACOTTA), has(Blocks.GREEN_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_SLAB, Blocks.GREEN_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_TERRACOTTA_WALL, Blocks.GREEN_TERRACOTTA);

                stairBuilder(ModBlocks.RED_TERRACOTTA_STAIRS, Ingredient.of(Blocks.RED_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.RED_TERRACOTTA), has(Blocks.RED_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_SLAB, Blocks.RED_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_TERRACOTTA_WALL, Blocks.RED_TERRACOTTA);

                stairBuilder(ModBlocks.BLACK_TERRACOTTA_STAIRS, Ingredient.of(Blocks.BLACK_TERRACOTTA))
                        .unlockedBy(getHasName(Blocks.BLACK_TERRACOTTA), has(Blocks.BLACK_TERRACOTTA))
                        .group("terracotta_stairs")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_SLAB, Blocks.BLACK_TERRACOTTA);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_TERRACOTTA_WALL, Blocks.BLACK_TERRACOTTA);
                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("B")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Kitems.TITANIUM_PICKAXE)
                        .pattern("RRR")
                        .pattern(" B ")
                        .pattern(" B ")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Kitems.TITANIUM_AXE)
                        .pattern("RR")
                        .pattern("BR")
                        .pattern("B ")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Kitems.TITANIUM_SHOVEL)
                        .pattern("R")
                        .pattern("B")
                        .pattern("B")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Kitems.TITANIUM_HOE)
                        .pattern("RR")
                        .pattern("B ")
                        .pattern("B ")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);
                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_SPEAR)
                        .pattern("  R")
                        .pattern(" B ")
                        .pattern("B  ")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .define('B', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);

                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_HELMET)
                        .pattern("RRR")
                        .pattern("R R")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);

                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_CHESTPLATE)
                        .pattern("R R")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);

                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_LEGGINGS)
                        .pattern("RRR")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);

                shaped(RecipeCategory.COMBAT, Kitems.TITANIUM_BOOTS)
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Kitems.TITANIUM_INGOT)
                        .unlockedBy(getHasName(Kitems.TITANIUM_INGOT), has(Kitems.TITANIUM_INGOT))
                        .save(output);

            }
        };
    }

    @Override
    public String getName() {
        return "Bplus Recipes";
    }
}
