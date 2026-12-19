package net.nomonss.bplus.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.nomonss.bplus.B1;

public class ModTags {
    public static class  Blocks {
        public static final TagKey<Block> NEEDS_TITANIUM_TOOL = createTag("needs_titanium_tool");
        public static final TagKey<Block> INCORRECT_FOR_TITANIUM_TOOL = createTag("incorrect_for_titanium_tool");
        public static final TagKey<Block> TERRACOTA_BLOCKS = createTag("terracotta_blocks");
        private static TagKey<Block> createTag(String name){
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(B1.MOD_ID, name));
        }
    }
    public static class  Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");
        public static final TagKey<Item> TERRACOTA_BLOCKS = createTag("terracotta_blocks");
        public static final TagKey<Item> TITANIUM_REPAIRABLE = createTag("titanium_repairable");
        private static TagKey<Item> createTag(String name){
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(B1.MOD_ID, name));
        }
    }
}
