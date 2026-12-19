package net.nomonss.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;
import net.nomonss.bplus.tags.ModTags;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackbone_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.BLACKBONE))
                    .title(Component.translatable("creativemodetab.B1.blackbone_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(Kitems.BLACKBONE);
                        output.accept(Kitems.BLACKBONE_BONEMEAL);
                        output.accept(Kitems.TITANIUM_INGOT);
                        output.accept(Kitems.MAGIK_RAW_ORE);
                        output.accept(Kitems.MAGIK);
                        output.accept(Kitems.MAGIK_WAND);
                        output.accept(Kitems.BARNACLE_TOOTH);


                    }).build());

    public static final CreativeModeTab BLACKCONE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackcone_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BLACKBONE_BLOCK))
                    .title(Component.translatable("creativemodetab.B1.blackbone_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.BLACKBONE_BLOCK);
                        output.accept(ModBlocks.MAGIK_ORE);
                        output.accept(ModBlocks.DEEPSLATE_MAGIK_ORE);
                        output.accept(ModBlocks.MAGIK_BLOCK);
                        output.accept(ModBlocks.SMOOTH_STONE_STAIRS);
                        output.accept(ModBlocks.SMOOTH_STONE_WALL);
                        //Terracotta Stuff
                        //Terracotta
                        output.accept(ModBlocks.TERRACOTTA_SLAB);
                        output.accept(ModBlocks.TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.TERRACOTTA_WALL);
                        //White
                        output.accept(ModBlocks.WHITE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.WHITE_TERRACOTTA_WALL);
                        //Orange
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.ORANGE_TERRACOTTA_WALL);
                        //Magenta
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.MAGENTA_TERRACOTTA_WALL);
                        //Light Blue
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIGHT_BLUE_TERRACOTTA_WALL);
                        //Yellow
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.YELLOW_TERRACOTTA_WALL);
                        //Lime
                        output.accept(ModBlocks.LIME_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIME_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIME_TERRACOTTA_WALL);
                        //Pink
                        output.accept(ModBlocks.PINK_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.PINK_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.PINK_TERRACOTTA_WALL);
                        //Gray
                        output.accept(ModBlocks.GRAY_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.GRAY_TERRACOTTA_WALL);
                        //Light Gray
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.LIGHT_GRAY_TERRACOTTA_WALL);
                        //Cyan
                        output.accept(ModBlocks.CYAN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.CYAN_TERRACOTTA_WALL);
                        //Purple
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.PURPLE_TERRACOTTA_WALL);
                        //Blue
                        output.accept(ModBlocks.BLUE_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BLUE_TERRACOTTA_WALL);
                        //Brown
                        output.accept(ModBlocks.BROWN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BROWN_TERRACOTTA_WALL);
                        //Green
                        output.accept(ModBlocks.GREEN_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.GREEN_TERRACOTTA_WALL);
                        //Red
                        output.accept(ModBlocks.RED_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.RED_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.RED_TERRACOTTA_WALL);
                        //Black
                        output.accept(ModBlocks.BLACK_TERRACOTTA_SLAB);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_STAIRS);
                        output.accept(ModBlocks.BLACK_TERRACOTTA_WALL);

                    }).build());
    public static final CreativeModeTab BLACKBONE_TOOLS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackcone_tools"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.TITANIUM_INGOT))
                    .title(Component.translatable("creativemodetab.B1.blackbone_tools"))
                    .displayItems((parameters, output) -> {
                        output.accept(Kitems.TITANIUM_SWORD);
                        output.accept(Kitems.TITANIUM_PICKAXE);
                        output.accept(Kitems.TITANIUM_AXE);
                        output.accept(Kitems.TITANIUM_SHOVEL);
                        output.accept(Kitems.TITANIUM_HOE);
                        output.accept(Kitems.TITANIUM_SPEAR);
                        output.accept(Kitems.TITANIUM_HELMET);
                        output.accept(Kitems.TITANIUM_CHESTPLATE);
                        output.accept(Kitems.TITANIUM_LEGGINGS);
                        output.accept(Kitems.TITANIUM_BOOTS);
                        output.accept(Kitems.TITANIUM_HORSE_ARMOR);
                        output.accept(Kitems.TITANIUM_NAUTILUS_ARMOR);

                    }).build());

    public static void registerModCreativeModeTabs() {
        B1.LOGGER.info("Registering Creative Mode Tabs for " + B1.MOD_ID);
    }
}




