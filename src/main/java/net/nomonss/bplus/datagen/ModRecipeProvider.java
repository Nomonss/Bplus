package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.level.ItemLike;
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
                shaped(RecipeCategory.MISC, Kitems.TITANIUM_INGOT) //idks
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
            }
        };
    }

    @Override
    public String getName() {
        return "Bplus Recipes";
    }
}
