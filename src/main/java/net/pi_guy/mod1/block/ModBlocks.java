package net.pi_guy.mod1.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.block.custom.MysticBlock;

import java.util.function.Function;

public class ModBlocks {
    public static final Block FLUORITE_BLOCK = registerBlock("fluorite_block", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final Block RAW_FLUORITE_BLOCK = registerBlock("raw_fluorite_block", properties -> new Block(properties.strength(3f)
            .requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));
    public static final Block RAINBOW_WATCHER=registerBlock("rainbow_watcher", properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(SoundType.AMETHYST_CLUSTER)));
    public static final Block ALIEN_OIL_BLOCK=registerBlock("alien_oil_block",properties -> new Block(properties.strength(4f)
            .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block MYSTIC_BLOCK=registerBlock("mystic_block",properties -> new MysticBlock(properties.strength(2f)
            .requiresCorrectToolForDrops().sound(SoundType.WOOL)));





    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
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
