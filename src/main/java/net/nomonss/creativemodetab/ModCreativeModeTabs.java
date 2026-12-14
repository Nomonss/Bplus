package net.nomonss.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.item.Kitems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackbone_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.BLACKBONE))
                    .title(Component.translatable("creativemodetab.B1.blackbone_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(Kitems.BLACKBONE);
                        output.accept(Kitems.BLACKBONE_BONEMEAL);


                    }).build());

    public static final CreativeModeTab FLUORITE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(B1.MOD_ID, "fluorite_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.BLACKBONE_BONEMEAL))
                    .title(Component.translatable("creativemodetab.B1.blackbone_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(Kitems.BLACKBONE_BONEMEAL);


                    }).build());


    public static void registerModCreativeModeTabs() {
        B1.LOGGER.info("Registering Creative Mode Tabs for " + B1.MOD_ID);
    }
}

/*public class ModCreativeModeTabs {
    public static final CreativeModeTab BLACKBONE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
        Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackbone_items"),
        FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.BLACKBONE))
                .title(Component.translatable("creativemodetab.B1.blackbone_items"))
                .displayItems((parameters, output) -> {
                    output.accept(Kitems.BLACKBONE);
                    output.accept(Kitems.BLACKBONE_BONEMEAL);
                }).build());
    }
    public static final CreativeModeTab BLACKBONE_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
        Identifier.fromNamespaceAndPath(B1.MOD_ID, "blackbone_blocks"),
        FabricCreativeModeTab.builder().icon(() -> new ItemStack(Kitems.BLACKBONE_BONEMEAL))
                .title(Component.translatable("creativemodetab.B1.blackbone_blocks"))
                .displayItems((parameters, output) -> {
                    output.accept(Kitems.BLACKBONE_BONEMEAL);
                }).build());
    public static void registerModCreativeModeTabs() {
        B1.LOGGER.info("Registering Creative Mode Tabs for " + B1.MOD_ID);
    }
}

 */


