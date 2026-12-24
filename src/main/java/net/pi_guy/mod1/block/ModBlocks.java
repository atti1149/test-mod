package net.pi_guy.mod1.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.block.custom.MysticBlock;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {

    //Standard blocks
    public static final Block FLUORITE_BLOCK = registerBlock("fluorite_block", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block RAW_FLUORITE_BLOCK = registerBlock("raw_fluorite_block", properties -> new Block(properties.strength(3f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHERRACK)));

    public static final Block RAINBOW_WATCHER=registerBlock("rainbow_watcher", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_CLUSTER)));

    public static final Block ALIEN_OIL_BLOCK=registerBlock("alien_oil_block",properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final Block TUNGSTEN_BLOCK=registerBlock("tungsten_block", properties -> new Block(properties.strength(7f,7f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.IRON)));

    public static final Block TUNGSTEN_ORE=registerBlock("tungsten_ore", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final Block TUNGSTONIUM_CARBONATE=registerBlock("tungstonium_carbonate", properties -> new Block(properties.strength(100.0f, 1300.0f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.NETHERITE_BLOCK)),
            Component.translatable("tooltip.mod-1.tungstonium_carbonate"));

    public static final Block OCEANIUM_ORE = registerBlock("oceanium_ore", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));


    //Stairs, Slabs, & others
    public static final Block FLUORITE_STAIRS=registerBlock("fluorite_stairs",
            properties -> new StairBlock(ModBlocks.FLUORITE_BLOCK.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block FLUORITE_SLAB=registerBlock("fluorite_slab",
            properties -> new SlabBlock(
                    properties.strength(3f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block FLUORITE_BUTTON=registerBlock("fluorite_button",
            properties -> new ButtonBlock(BlockSetType.IRON,20,
                    properties.strength(1f).noCollision()));

    public static final Block FLUORITE_PRESSURE_PLATE=registerBlock("fluorite_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.IRON,
                    properties.mapColor(MapColor.COLOR_BLUE).forceSolidOn()
                            .instrument(NoteBlockInstrument.TRUMPET)
                            .noCollision()
                            .strength(0.5f)
                            .pushReaction(PushReaction.POPPED)));

    public static final Block FLUORITE_FENCE=registerBlock("fluorite_fence",
            properties -> new FenceBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block FLUORITE_FENCE_GATE=registerBlock("fluorite_fence_gate",
            properties -> new FenceGateBlock(WoodType.ACACIA, properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block FLUORITE_WALL=registerBlock("fluorite_wall",
            properties -> new WallBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final Block FLUORITE_DOOR = registerBlock("fluorite_door",
            properties -> new DoorBlock(BlockSetType.DEFAULT_WOOD, properties.strength(3f)
                    .requiresCorrectToolForDrops().noOcclusion()
                    .sound(BlockSoundSets.IRON)));

    public static final Block FLUORITE_TRAPDOOR = registerBlock("fluorite_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.DEFAULT_WOOD, properties.strength(3f)
                    .requiresCorrectToolForDrops().noOcclusion()
                    .sound(BlockSoundSets.IRON)));


    //Advanced blocks
    public static final Block MYSTIC_BLOCK=registerBlock("mystic_block",properties -> new MysticBlock(properties.strength(2f)
            .requiresCorrectToolForDrops().sound(BlockSoundSets.WOOL)), Component.translatable("tooltip.mod-1.mystic_block"));


    //Helper methods :D
    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }


    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, Component... tooltips) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name))));
        registerBlockItem(name, toRegister, tooltips);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name),toRegister);
    }

    private static void registerBlockItem(String name, Block block, Component... tooltips) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name)))){
                    @Override
                    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                        for (var component: tooltips){
                            builder.accept(component);
                        }
                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                });
    }
    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name),toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name)))));
    }


    public static void registerModBlocks(){
        Mod1.LOGGER.info("Registering mod blocks for: "+Mod1.MOD_ID);
    }
}
