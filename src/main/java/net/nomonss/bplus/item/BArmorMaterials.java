package net.nomonss.bplus.item;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.nomonss.bplus.B1;
import net.nomonss.bplus.tags.ModTags;

public class BArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>>
            REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> TITANIUM_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(B1.MOD_ID, "titanium"));
    public static final ArmorMaterial TITANIUM_ARMOR_MATERIAL = new ArmorMaterial(22,
            ArmorMaterials.makeDefense(2, 5, 7, 2, 8), 9, SoundEvents.ARMOR_EQUIP_NETHERITE, 0, 0.05f, ModTags.Items.TITANIUM_REPAIRABLE, TITANIUM_KEY);
}
