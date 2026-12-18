package net.nomonss.bplus.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.nomonss.bplus.B1;

import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.nomonss.bplus.food.ModFoods;
import net.nomonss.bplus.item.custom.BlackboneBonemealItem;
import net.nomonss.bplus.item.custom.MagikWand;

public class Kitems {
    public static final Item BLACKBONE = registerItem("blackbone", Item::new);
    public static final Item BLACKBONE_BONEMEAL = registerItem("blackbone_bonemeal", properties -> new BlackboneBonemealItem(properties));
    public static final Item TITANIUM_INGOT = registerItem("titanium_ingot", Item::new);
    public static final Item MAGIK_RAW_ORE = registerItem("magik_raw_ore", properties -> new Item(properties.food(ModFoods.MAGIK_RAW_ORE)));
    public static final Item MAGIK = registerItem("magik", properties -> new Item(properties.food(ModFoods.MAGIK_RAW_ORE, ModFoods.MAGIK)));
    public static final Item BARNACLE_TOOTH = registerItem("barnacle_tooth", properties -> new Item(properties.stacksTo(16)));
    public static final Item MAGIK_WAND = registerItem("magik_wand", properties -> new MagikWand(properties.durability(32)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(B1.MOD_ID, name),
        function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(B1.MOD_ID, name)))));
    }

    public static void registerKitems (){
        B1.LOGGER.info("Registering Mod Items for " + B1.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {output.accept(BLACKBONE);});
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {output.accept(BLACKBONE_BONEMEAL);});
    }
}
