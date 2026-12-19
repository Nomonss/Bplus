package net.nomonss.bplus.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorType;
import net.nomonss.bplus.B1;

import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.nomonss.bplus.food.ModFoods;
import net.nomonss.bplus.item.custom.BlackboneBonemealItem;
import net.nomonss.bplus.item.custom.MagikWand;
import net.nomonss.bplus.tags.ModTags;

public class Kitems {
    public static final Item BLACKBONE = registerItem("blackbone", Item::new);
    public static final Item BLACKBONE_BONEMEAL = registerItem("blackbone_bonemeal", properties -> new BlackboneBonemealItem(properties));
    public static final Item TITANIUM_INGOT = registerItem("titanium_ingot", Item::new);
    public static final Item MAGIK_RAW_ORE = registerItem("magik_raw_ore", properties -> new Item(properties.food(ModFoods.MAGIK_RAW_ORE)));
    public static final Item MAGIK = registerItem("magik", properties -> new Item(properties.food(ModFoods.MAGIK_RAW_ORE, ModFoods.MAGIK)));
    public static final Item BARNACLE_TOOTH = registerItem("barnacle_tooth", properties -> new Item(properties.stacksTo(16)));
    public static final Item MAGIK_WAND = registerItem("magik_wand", properties -> new MagikWand(properties.durability(32)));
    public static final Item TITANIUM_HORSE_ARMOR = registerItem("titanium_horse_armor", properties -> new Item(properties.horseArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL)));
    public static final Item TITANIUM_NAUTILUS_ARMOR = registerItem("titanium_nautilus_armor", properties -> new Item(properties.nautilusArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL)));
    //Titanium Set
    public static final Item TITANIUM_SWORD = registerItem("titanium_sword",
            properties -> new Item(properties.sword(ToolMaterials.TITANIUM, 3, -2.4f)));

    public static final Item TITANIUM_PICKAXE = registerItem("titanium_pickaxe",
            properties -> new Item(properties.pickaxe(ToolMaterials.TITANIUM, 1, -2.8f)));

    public static final Item TITANIUM_AXE = registerItem("titanium_axe",
            properties -> new AxeItem(ToolMaterials.TITANIUM, 6f, -3.2f, properties));

    public static final Item TITANIUM_SHOVEL = registerItem("titanium_shovel",
            properties -> new ShovelItem(ToolMaterials.TITANIUM, 1.5f, -2.8f, properties));

    public static final Item TITANIUM_HOE = registerItem("titanium_hoe",
            properties -> new HoeItem(ToolMaterials.TITANIUM, 0f, -3f, properties));

    public static final Item TITANIUM_SPEAR = registerItem("titanium_spear",
            properties -> new Item(properties.spear(ToolMaterials.TITANIUM, 1F, 1F, 0.6F, 2.75F, 10.5F, 6.75F, 5.1F, 11F, 4.6F)));

    public static final Item TITANIUM_HELMET = registerItem("titanium_helmet",
            properties -> new Item(properties.humanoidArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.HELMET)));

    public static final Item TITANIUM_CHESTPLATE = registerItem("titanium_chestplate",
            properties -> new Item(properties.humanoidArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));

    public static final Item TITANIUM_LEGGINGS = registerItem("titanium_leggings",
            properties -> new Item(properties.humanoidArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS)));

    public static final Item TITANIUM_BOOTS = registerItem("titanium_boots",
            properties -> new Item(properties.humanoidArmor(BArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.BOOTS)));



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
