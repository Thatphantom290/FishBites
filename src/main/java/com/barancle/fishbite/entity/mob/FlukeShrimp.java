package com.barancle.fishbite.entity.mob;

import com.barancle.fishbite.entity.ai.goal.FollowSchoolLeaderGoal;
import com.barancle.fishbite.entity.base.BucketableSchoolingWaterAnimal;
import com.barancle.fishbite.registry.FBItems;
import com.barancle.fishbite.registry.FBSoundEvents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class FlukeShrimp extends BucketableSchoolingWaterAnimal {

    public FlukeShrimp(EntityType<? extends FlukeShrimp> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.05F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 7.0D)
                .add(Attributes.WATER_MOVEMENT_EFFICIENCY,19.0D);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(2, new RandomSwimmingGoal(this, 1.0D, 1) {
            @Override
            public boolean canUse() {
                return super.canUse() && isInWater();
            }
        });
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new FollowSchoolLeaderGoal(this));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));
    }

    @Override
    public ItemStack getBucketStack() {
        return new ItemStack(FBItems.FLUKE_SHRIMP_BUCKET.get());
    }

    @Override
    public SoundEvent getPickupSound() {
        return SoundEvents.BUCKET_FILL_FISH;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return FBSoundEvents.FLUKE_SHRIMP_DEATH.get();
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return FBSoundEvents.FLUKE_SHRIMP_IDLE.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource damageSource) {
        return FBSoundEvents.FLUKE_SHRIMP_HURT.get();
    }
}
