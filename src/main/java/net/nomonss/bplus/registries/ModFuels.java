package net.nomonss.bplus.registries;

import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.nomonss.bplus.item.Kitems;

public class ModFuels {
    public static void registerFuel(){
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(Kitems.BLACKBONE_BONEMEAL, 1200);
        });
    }
}
