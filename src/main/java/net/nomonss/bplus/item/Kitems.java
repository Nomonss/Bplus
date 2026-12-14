package net.nomonss.bplus.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.nomonss.bplus.B1;

import java.util.function.Function;
import net.minecraft.core.Registry;

public class Kitems {
    public static final Item BLACKBONE = registerItem("blackbone", Item::new);
    public static final Item BLACKBONE_BONEMEAL = registerItem("blackbone_bonemeal", Item::new);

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
