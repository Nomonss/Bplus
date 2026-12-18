package net.nomonss.bplus.item.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.nomonss.bplus.block.ModBlocks;

import java.util.Map;
import java.util.function.Consumer;

public class MagikWand extends Item {
    private static final Map<Block, Block> MAGIK_WAND_MAP =
            Map.of(
                    Blocks.STONE, ModBlocks.MAGIK_ORE,
                    Blocks.DEEPSLATE, ModBlocks.DEEPSLATE_MAGIK_ORE,
                    Blocks.COBBLESTONE, Blocks.GOLD_BLOCK
            );

    public MagikWand(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if (MAGIK_WAND_MAP.containsKey(clickedBlock) && !level.isClientSide()) {
            level.setBlockAndUpdate(context.getClickedPos(), MAGIK_WAND_MAP.get(clickedBlock).defaultBlockState());
            context.getItemInHand().hurtAndBreak(1, context.getPlayer(), context.getHand());

        }

        return InteractionResult.SUCCESS;
    }
}
