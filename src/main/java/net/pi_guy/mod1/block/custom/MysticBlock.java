package net.pi_guy.mod1.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.pi_guy.mod1.item.ModItems;
import net.pi_guy.mod1.tags.ModTags;

public class MysticBlock extends Block {
    public MysticBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        level.addParticle(ParticleTypes.GLOW, pos.getX()+0.5, pos.getY()+1, pos.getZ() + 0.5, 0, 1,0);

        level.playSound(player, pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 2f, 1f);
        return  InteractionResult.SUCCESS;
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        //Add Effect to player
        if (entity instanceof Player player){
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200)); //Glows for 10 seconds at 20 TPS
        }
        if (entity instanceof Pig pig){
            pig.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200000, 4));
            pig.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 200000, 4));
            pig.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200000, 4));
            pig.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 100));

        }
        //Change Item(s) to other Items
        if (entity instanceof ItemEntity itemEntity) {
            if (isValidItem(itemEntity.getItem())){
                itemEntity.setItem(new ItemStack(ModItems.ALIEN_OIL, itemEntity.getItem().getCount()));
            }
        }

        super.stepOn(level, pos, onState, entity);
    }

    private boolean isValidItem(ItemStack item) {
        return item.is(ModTags.Items.TRANSFORMABLE_ITEMS_FOR_MYSTIC_BLOCK);
    }
}
