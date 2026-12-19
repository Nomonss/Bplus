package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;
import net.nomonss.bplus.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider{
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {

        super(output,registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(Items.STONE)
                .add(Kitems.TITANIUM_INGOT);
        valueLookupBuilder(ModTags.Items.TERRACOTA_BLOCKS)
                //Terracotta
                .add(Item.byBlock(ModBlocks.TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.TERRACOTTA_WALL))
                //White
                .add(Item.byBlock(ModBlocks.WHITE_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.WHITE_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.WHITE_TERRACOTTA_WALL))
                //Orange
                .add(Item.byBlock(ModBlocks.ORANGE_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.ORANGE_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.ORANGE_TERRACOTTA_WALL))
                //Magenta
                .add(Item.byBlock(ModBlocks.MAGENTA_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.MAGENTA_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.MAGENTA_TERRACOTTA_WALL))
                //Light Blue
                .add(Item.byBlock(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL))
                //Yellow
                .add(Item.byBlock(ModBlocks.YELLOW_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.YELLOW_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.YELLOW_TERRACOTTA_WALL))
                //Lime
                .add(Item.byBlock(ModBlocks.LIME_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.LIME_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.LIME_TERRACOTTA_WALL))
                //Pink
                .add(Item.byBlock(ModBlocks.PINK_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.PINK_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.PINK_TERRACOTTA_WALL))
                //Gray
                .add(Item.byBlock(ModBlocks.GRAY_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.GRAY_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.GRAY_TERRACOTTA_WALL))
                //Light Gray
                .add(Item.byBlock(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL))
                //Cyan
                .add(Item.byBlock(ModBlocks.CYAN_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.CYAN_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.CYAN_TERRACOTTA_WALL))
                //Purple
                .add(Item.byBlock(ModBlocks.PURPLE_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.PURPLE_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.PURPLE_TERRACOTTA_WALL))
                //Blue
                .add(Item.byBlock(ModBlocks.BLUE_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.BLUE_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.BLUE_TERRACOTTA_WALL))
                //Brown
                .add(Item.byBlock(ModBlocks.BROWN_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.BROWN_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.BROWN_TERRACOTTA_WALL))
                //Green
                .add(Item.byBlock(ModBlocks.GREEN_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.GREEN_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.GREEN_TERRACOTTA_WALL))
                //Red
                .add(Item.byBlock(ModBlocks.RED_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.RED_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.RED_TERRACOTTA_WALL))
                //Black
                .add(Item.byBlock(ModBlocks.BLACK_TERRACOTTA_SLAB))
                .add(Item.byBlock(ModBlocks.BLACK_TERRACOTTA_STAIRS))
                .add(Item.byBlock(ModBlocks.BLACK_TERRACOTTA_WALL));
        valueLookupBuilder(ItemTags.SWORDS)
                .add(Kitems.TITANIUM_SWORD);
        valueLookupBuilder(ItemTags.PICKAXES)
                .add(Kitems.TITANIUM_PICKAXE);
        valueLookupBuilder(ItemTags.AXES)
                .add(Kitems.TITANIUM_AXE);
        valueLookupBuilder(ItemTags.SHOVELS)
                .add(Kitems.TITANIUM_SHOVEL);
        valueLookupBuilder(ItemTags.HOES)
                .add(Kitems.TITANIUM_HOE);
        valueLookupBuilder(ItemTags.SPEARS)
                .add(Kitems.TITANIUM_SPEAR);

        valueLookupBuilder(ItemTags.HEAD_ARMOR)
                .add(Kitems.TITANIUM_HELMET);
        valueLookupBuilder(ItemTags.CHEST_ARMOR)
                .add(Kitems.TITANIUM_CHESTPLATE);
        valueLookupBuilder(ItemTags.LEG_ARMOR)
                .add(Kitems.TITANIUM_LEGGINGS);
        valueLookupBuilder(ItemTags.FOOT_ARMOR)
                .add(Kitems.TITANIUM_BOOTS);
    }
}