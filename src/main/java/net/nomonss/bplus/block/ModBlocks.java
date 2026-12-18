package net.nomonss.bplus.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.block.custom.MagikBlock;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {
    public static final Block BLACKBONE_BLOCK = registerBlock("blackbone_block",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK)));
    public static final Block MAGIK_ORE = registerBlock("magik_ore",
            properties -> new DropExperienceBlock(UniformInt.of(10,30), properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block DEEPSLATE_MAGIK_ORE = registerBlock("deepslate_magik_ore",
            properties -> new DropExperienceBlock(UniformInt.of(10,30), properties.strength(3.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final Block MAGIK_BLOCK = registerBlock("magik_block",
            properties -> new MagikBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final Block TERRACOTTA_STAIRS = registerBlock("terracotta_stairs",
            properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(),
                    properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block TERRACOTTA_SLAB = registerBlock("terracotta_slab",
            properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block TERRACOTTA_WALL = registerBlock("terracotta_wall",
            properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Terracotta stuff
    //White Terracotta

    public static final Block WHITE_TERRACOTTA_STAIRS = registerBlock("white_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block WHITE_TERRACOTTA_SLAB = registerBlock("white_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block WHITE_TERRACOTTA_WALL = registerBlock("white_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Orange Terracotta

    public static final Block ORANGE_TERRACOTTA_STAIRS = registerBlock("orange_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block ORANGE_TERRACOTTA_SLAB = registerBlock("orange_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block ORANGE_TERRACOTTA_WALL = registerBlock("orange_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Magenta Terracotta

    public static final Block MAGENTA_TERRACOTTA_STAIRS = registerBlock("magenta_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block MAGENTA_TERRACOTTA_SLAB = registerBlock("magenta_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block MAGENTA_TERRACOTTA_WALL = registerBlock("magenta_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Light-Blue Terracotta

    public static final Block LIGHT_BLUE_TERRACOTTA_STAIRS = registerBlock("light_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIGHT_BLUE_TERRACOTTA_SLAB = registerBlock("light_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIGHT_BLUE_TERRACOTTA_WALL = registerBlock("light_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Yellow Terracotta

    public static final Block YELLOW_TERRACOTTA_STAIRS = registerBlock("yellow_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block YELLOW_TERRACOTTA_SLAB = registerBlock("yellow_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block YELLOW_TERRACOTTA_WALL = registerBlock("yellow_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Lime Terracotta

    public static final Block LIME_TERRACOTTA_STAIRS = registerBlock("lime_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIME_TERRACOTTA_SLAB = registerBlock("lime_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIME_TERRACOTTA_WALL = registerBlock("lime_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Pink Terracotta

    public static final Block PINK_TERRACOTTA_STAIRS = registerBlock("pink_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block PINK_TERRACOTTA_SLAB = registerBlock("pink_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block PINK_TERRACOTTA_WALL = registerBlock("pink_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Gray Terracotta

    public static final Block GRAY_TERRACOTTA_STAIRS = registerBlock("gray_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block GRAY_TERRACOTTA_SLAB = registerBlock("gray_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block GRAY_TERRACOTTA_WALL = registerBlock("gray_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Light-Gray Terracotta

    public static final Block LIGHT_GRAY_TERRACOTTA_STAIRS = registerBlock("light_gray_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(),properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIGHT_GRAY_TERRACOTTA_SLAB = registerBlock("light_gray_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block LIGHT_GRAY_TERRACOTTA_WALL = registerBlock("light_gray_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Cyan terracotta

    public static final Block CYAN_TERRACOTTA_STAIRS = registerBlock("cyan_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block CYAN_TERRACOTTA_SLAB = registerBlock("cyan_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block CYAN_TERRACOTTA_WALL = registerBlock("cyan_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Purple Terracotta

    public static final Block PURPLE_TERRACOTTA_STAIRS = registerBlock("purple_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block PURPLE_TERRACOTTA_SLAB = registerBlock("purple_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block PURPLE_TERRACOTTA_WALL = registerBlock("purple_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Blue Terracotta

    public static final Block BLUE_TERRACOTTA_STAIRS = registerBlock("blue_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BLUE_TERRACOTTA_SLAB = registerBlock("blue_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BLUE_TERRACOTTA_WALL = registerBlock("blue_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Brown Terracotta

    public static final Block BROWN_TERRACOTTA_STAIRS = registerBlock("brown_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(),properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BROWN_TERRACOTTA_SLAB = registerBlock("brown_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BROWN_TERRACOTTA_WALL = registerBlock("brown_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Green Terracotta

    public static final Block GREEN_TERRACOTTA_STAIRS = registerBlock("green_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block GREEN_TERRACOTTA_SLAB = registerBlock("green_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block GREEN_TERRACOTTA_WALL = registerBlock("green_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Red Terracotta

    public static final Block RED_TERRACOTTA_STAIRS = registerBlock("red_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block RED_TERRACOTTA_SLAB = registerBlock("red_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block RED_TERRACOTTA_WALL = registerBlock("red_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    //Black Terracotta

    public static final Block BLACK_TERRACOTTA_STAIRS = registerBlock("black_terracotta_stairs", properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BLACK_TERRACOTTA_SLAB = registerBlock("black_terracotta_slab", properties -> new SlabBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block BLACK_TERRACOTTA_WALL = registerBlock("black_terracotta_wall", properties -> new WallBlock(properties.strength(1.25F, 4.2F).requiresCorrectToolForDrops()));
    public static final Block SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_STONE.defaultBlockState(),
                    properties.requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall",
            properties -> new WallBlock(properties.requiresCorrectToolForDrops().strength(2.0F, 6.0F)));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, Component... tooltips){
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,Identifier.fromNamespaceAndPath(B1.MOD_ID, name))));
        registerBlockItems(name, toRegister, tooltips);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(B1.MOD_ID, name), toRegister);
    }
    private static void registerBlockItems(String name, Block block, Component... tooltips){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(B1.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(B1.MOD_ID, name)))){
                    @Override
                    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                        for (var component : tooltips){
                            builder.accept(component);
                        }
                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                });
    }
    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function){
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,Identifier.fromNamespaceAndPath(B1.MOD_ID, name))));
        registerBlockItems(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(B1.MOD_ID, name), toRegister);
    }
    private static void registerBlockItems(String name, Block block){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(B1.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(B1.MOD_ID, name)))));
    }
    public static void registerModBlocks(){
        B1.LOGGER.info("Registering Mod Blocks for " + B1.MOD_ID);

    }
}
/*"bone_block",
RotatedPillarBlock::new,
        BlockBehaviour.Properties.of()
			.mapColor(MapColor.SAND)
			.instrument(NoteBlockInstrument.XYLOPHONE)
			.requiresCorrectToolForDrops()
			.strength(2.0F)
			.sound(SoundType.BONE_BLOCK)*/