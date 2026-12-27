package com.barancle.fishbite.entity.mob;

import com.barancle.fishbite.registry.FBEntities;
import com.barancle.fishbite.registry.FBItems;
import com.platypushasnohat.sinew.client.animation.SmoothAnimationState;
import com.platypushasnohat.sinew.entity.ai.navigation.SmoothGroundNavigation;
import com.platypushasnohat.sinew.entity.base.AnimatedTamableAnimal;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class CoastalPhas extends AnimatedTamableAnimal {


    public final SmoothAnimationState idleAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState walkAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState swimAnimationState = new SmoothAnimationState();

    /*
        TODO

         (Eeebsie's Work)
            * Make Coastal Phas Lay Eggs
            * Make Coastal Phas Egg's Work Like a Chicken's Egg
            * Make a Smooth Turning Rotation Swimming System


     */

    public CoastalPhas(EntityType<? extends AnimatedTamableAnimal> entityType, Level level) {
        super(entityType, level);
    }

    public static boolean canSpawn(EntityType<? extends AnimatedTamableAnimal> entityType, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
            return Animal.checkAnimalSpawnRules(entityType, level, spawnType, pos, random);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6.0D)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28F);
    }

    protected void registerGoals() {

        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new BreedGoal(this, 0.8D));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.6D));
        this.goalSelector.addGoal(1, new PanicGoal(this,0.8D));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 0.7D));
    }

    protected PathNavigation createNavigation(Level p_27480_) {
        return new SmoothGroundNavigation(this, p_27480_);
    }


    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isSprinting(), this.tickCount);
        this.swimAnimationState.animateWhen(this.isInWaterOrBubble() && !this.isSprinting(), this.tickCount);
        this.walkAnimationState.animateWhen(!this.isSprinting(), this.tickCount);
    }

    private static final Set<Item> FISHY_FOODS = Set.of(
            Items.SALMON,
            Items.COD,
            Items.TROPICAL_FISH,
            FBItems.RAW_FLUKE_SHRIMP.get()
    );

    @Override
    public boolean isFood(ItemStack itemStack) {
            return FISHY_FOODS.contains(itemStack.getItem());
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return new CoastalPhas(FBEntities.COASTAL_PHAS.get(), level());
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.CHICKEN_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource p_28281_) {
        return SoundEvents.CHICKEN_HURT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState block) {
        this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 0.8F);
    }

    @Override
    protected float getSoundVolume() {
        return 0.8F;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.CHICKEN_AMBIENT;
    }
}
