package net.nomonss.bplus.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.block.custom.MagikBlock;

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