package net.nomonss.bplus.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.BLACKBONE_BLOCK);
        dropSelf(ModBlocks.MAGIK_BLOCK);
        dropSelf(ModBlocks.SMOOTH_STONE_STAIRS);
        dropSelf(ModBlocks.SMOOTH_STONE_WALL);

        // Teracotta stuff
        dropSelf(ModBlocks.TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.TERRACOTTA_WALL);
        add(ModBlocks.TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.WHITE_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.WHITE_TERRACOTTA_WALL);
        add(ModBlocks.WHITE_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.ORANGE_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.ORANGE_TERRACOTTA_WALL);
        add(ModBlocks.ORANGE_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.MAGENTA_TERRACOTTA_WALL);
        add(ModBlocks.MAGENTA_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);
        add(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.YELLOW_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.YELLOW_TERRACOTTA_WALL);
        add(ModBlocks.YELLOW_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.LIME_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.LIME_TERRACOTTA_WALL);
        add(ModBlocks.LIME_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.PINK_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.PINK_TERRACOTTA_WALL);
        add(ModBlocks.PINK_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.GRAY_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.GRAY_TERRACOTTA_WALL);
        add(ModBlocks.GRAY_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);
        add(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.CYAN_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.CYAN_TERRACOTTA_WALL);
        add(ModBlocks.CYAN_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.PURPLE_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.PURPLE_TERRACOTTA_WALL);
        add(ModBlocks.PURPLE_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.BLUE_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.BLUE_TERRACOTTA_WALL);
        add(ModBlocks.BLUE_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.BROWN_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.BROWN_TERRACOTTA_WALL);
        add(ModBlocks.BROWN_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.GREEN_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.GREEN_TERRACOTTA_WALL);
        add(ModBlocks.GREEN_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.RED_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.RED_TERRACOTTA_WALL);
        add(ModBlocks.RED_TERRACOTTA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.BLACK_TERRACOTTA_STAIRS);
        dropSelf(ModBlocks.BLACK_TERRACOTTA_WALL);
        add(ModBlocks.BLACK_TERRACOTTA_SLAB, this::createSlabItemTable);



        add(ModBlocks.MAGIK_ORE, createMultipleOreDrops(ModBlocks.MAGIK_ORE, Kitems.MAGIK_RAW_ORE, 2, 10));
        add(ModBlocks.DEEPSLATE_MAGIK_ORE, createMultipleOreDrops(ModBlocks.DEEPSLATE_MAGIK_ORE, Kitems.MAGIK_RAW_ORE, 2, 10));

    }
    public LootTable.Builder createMultipleOreDrops(final Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(
                block,
                (LootPoolEntryContainer.Builder<?>)this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }
}
