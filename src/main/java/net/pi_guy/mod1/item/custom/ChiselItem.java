package net.pi_guy.mod1.item.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.pi_guy.mod1.block.ModBlocks;

import java.util.Map;
import java.util.function.Consumer;

public class ChiselItem extends Item {
    public static final Map<Block,Block> CHISEL_MAP =
            Map.<Block, Block>ofEntries(
                    //Huge thanks to @MC_Orion_Modder from YT, he wrote the looping for everything other than the alien blocks on a comment on a YT vid :D


                    //Custom Blocks
                    Map.entry(ModBlocks.ALIEN_OIL_BLOCK,Blocks.COAL_ORE),
                    // The Stone Loop
                    Map.entry(Blocks.STONE, Blocks.STONE_BRICKS),
                    Map.entry(Blocks.STONE_BRICKS, Blocks.MOSSY_STONE_BRICKS),
                    Map.entry(Blocks.MOSSY_STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS),
                    Map.entry(Blocks.CHISELED_STONE_BRICKS, Blocks.STONE),

                    // Igneous Stones
                    Map.entry(Blocks.ANDESITE, Blocks.POLISHED_ANDESITE),
                    Map.entry(Blocks.POLISHED_ANDESITE, Blocks.ANDESITE),
                    Map.entry(Blocks.GRANITE, Blocks.POLISHED_GRANITE),
                    Map.entry(Blocks.POLISHED_GRANITE, Blocks.GRANITE),
                    Map.entry(Blocks.DIORITE, Blocks.POLISHED_DIORITE),
                    Map.entry(Blocks.POLISHED_DIORITE, Blocks.DIORITE),

                    // The Netherrack & Nether Brick Loop
                    Map.entry(Blocks.NETHERRACK, Blocks.NETHER_BRICKS),
                    Map.entry(Blocks.NETHER_BRICKS, Blocks.CHISELED_NETHER_BRICKS),
                    Map.entry(Blocks.CHISELED_NETHER_BRICKS, Blocks.RED_NETHER_BRICKS),
                    Map.entry(Blocks.RED_NETHER_BRICKS, Blocks.NETHERRACK),

                    // The End Stone Loop
                    Map.entry(Blocks.END_STONE, Blocks.END_STONE_BRICKS),
                    Map.entry(Blocks.END_STONE_BRICKS, Blocks.END_STONE),

                    // The Resin Loop
                    Map.entry(Blocks.RESIN_BLOCK, Blocks.RESIN_BRICKS),
                    Map.entry(Blocks.RESIN_BRICKS, Blocks.CHISELED_RESIN_BRICKS),
                    Map.entry(Blocks.CHISELED_RESIN_BRICKS, Blocks.RESIN_BLOCK),

                    // The Tuff Loop
                    Map.entry(Blocks.TUFF, Blocks.POLISHED_TUFF),
                    Map.entry(Blocks.POLISHED_TUFF, Blocks.TUFF_BRICKS),
                    Map.entry(Blocks.TUFF_BRICKS, Blocks.CHISELED_TUFF),
                    Map.entry(Blocks.CHISELED_TUFF, Blocks.TUFF),

                    // The Deepslate Loop
                    Map.entry(Blocks.COBBLED_DEEPSLATE, Blocks.POLISHED_DEEPSLATE),
                    Map.entry(Blocks.POLISHED_DEEPSLATE, Blocks.DEEPSLATE_BRICKS),
                    Map.entry(Blocks.DEEPSLATE_BRICKS, Blocks.DEEPSLATE_TILES),
                    Map.entry(Blocks.DEEPSLATE_TILES, Blocks.CHISELED_DEEPSLATE),
                    Map.entry(Blocks.CHISELED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE),

                    // The Blackstone Loop
                    Map.entry(Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE),
                    Map.entry(Blocks.POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS),
                    Map.entry(Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CHISELED_POLISHED_BLACKSTONE),
                    Map.entry(Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.BLACKSTONE),

                    // The Quartz Loop
                    Map.entry(Blocks.QUARTZ_BLOCK, Blocks.QUARTZ_BRICKS),
                    Map.entry(Blocks.QUARTZ_BRICKS, Blocks.CHISELED_QUARTZ_BLOCK),
                    Map.entry(Blocks.CHISELED_QUARTZ_BLOCK, Blocks.QUARTZ_PILLAR),
                    Map.entry(Blocks.QUARTZ_PILLAR, Blocks.SMOOTH_QUARTZ),
                    Map.entry(Blocks.SMOOTH_QUARTZ, Blocks.QUARTZ_BLOCK),

                    // Sandstones
                    Map.entry(Blocks.SANDSTONE, Blocks.CHISELED_SANDSTONE),
                    Map.entry(Blocks.CHISELED_SANDSTONE, Blocks.CUT_SANDSTONE),
                    Map.entry(Blocks.CUT_SANDSTONE, Blocks.SMOOTH_SANDSTONE),
                    Map.entry(Blocks.SMOOTH_SANDSTONE, Blocks.SANDSTONE),
                    Map.entry(Blocks.RED_SANDSTONE, Blocks.CHISELED_RED_SANDSTONE),
                    Map.entry(Blocks.CHISELED_RED_SANDSTONE, Blocks.CUT_RED_SANDSTONE),
                    Map.entry(Blocks.CUT_RED_SANDSTONE, Blocks.SMOOTH_RED_SANDSTONE),
                    Map.entry(Blocks.SMOOTH_RED_SANDSTONE, Blocks.RED_SANDSTONE),

                    // Mud & Ocean/End loops
                    Map.entry(Blocks.MUD, Blocks.PACKED_MUD),
                    Map.entry(Blocks.PACKED_MUD, Blocks.MUD_BRICKS),
                    Map.entry(Blocks.MUD_BRICKS, Blocks.MUD),
                    Map.entry(Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS),
                    Map.entry(Blocks.PRISMARINE_BRICKS, Blocks.DARK_PRISMARINE),
                    Map.entry(Blocks.DARK_PRISMARINE, Blocks.PRISMARINE),
                    Map.entry(Blocks.PURPUR_BLOCK, Blocks.PURPUR_PILLAR),
                    Map.entry(Blocks.PURPUR_PILLAR, Blocks.PURPUR_BLOCK)

            );


    public ChiselItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        //Right click Block
        //Change Block from A to B...

        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if(CHISEL_MAP.containsKey(clickedBlock) && !level.isClientSide()){
            // We are on the Server!
            level.setBlockAndUpdate(context.getClickedPos(), CHISEL_MAP.get(clickedBlock).defaultBlockState());
            level.playSound(
                    null,
                    context.getClickedPos(),
                    SoundEvents.UI_STONECUTTER_TAKE_RESULT,
                    SoundSource.BLOCKS,
                    1.0f,
                    1.0f
            );
            context.getItemInHand().hurtAndBreak(1,context.getPlayer(),context.getHand());
        }


        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {

        if(Minecraft.getInstance().hasShiftDown()){
            builder.accept(Component.translatable("tooltip.mod-1.chisel.shift_down"));
        } else {
            builder.accept(Component.translatable("tooltip.mod-1.chisel"));
        }

        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
