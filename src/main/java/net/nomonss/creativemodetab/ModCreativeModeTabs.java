package net.nomonss.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.block.ModBlocks;
import net.nomonss.bplus.item.Kitems;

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

    public static final CreativeModeTab FLUORITE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "fluorite_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BLACKBONE_BLOCK))
                    .title(Component.translatable("creativemodetab.B1.blackbone_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.BLACKBONE_BLOCK);
                        output.accept(ModBlocks.MAGIK_ORE);
                        output.accept(ModBlocks.DEEPSLATE_MAGIK_ORE);
                        output.accept(ModBlocks.MAGIK_BLOCK);


                    }).build());


    public static void registerModCreativeModeTabs() {
        B1.LOGGER.info("Registering Creative Mode Tabs for " + B1.MOD_ID);
    }
}




