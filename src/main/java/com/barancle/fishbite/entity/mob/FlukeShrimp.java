package com.barancle.fishbite.entity.mob;

import com.barancle.fishbite.entity.base.BucketableSchoolingWaterAnimal;
import com.barancle.fishbite.entity.goal.FollowSchoolLeaderGoal;
import com.barancle.fishbite.registry.FBItems;
import com.barancle.fishbite.registry.FBSoundEvents;
import com.platypushasnohat.sinew.entity.ai.goal.AquaticPanicGoal;
import com.platypushasnohat.sinew.entity.ai.navigation.SmoothWaterNavigation;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class FlukeShrimp extends BucketableSchoolingWaterAnimal {
    private float currentRoll;
    private float prevRoll;

    private final boolean isSchool = true;

    public FlukeShrimp(EntityType<? extends BucketableSchoolingWaterAnimal> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    protected PathNavigation createNavigation(Level p_27480_) {
        return new SmoothWaterNavigation(this, p_27480_);
    }


    public int getMaxSpawnClusterSize() {
        return 2;
    }

    public boolean isMaxGroupSizeReached(int p_30035_) {
        return !this.isSchool;
    }

    public int getMaxSchoolSize() {
        return 4;
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide) {
            this.prevRoll = this.currentRoll;
            float yawDiff = Mth.wrapDegrees(this.yBodyRot - this.yBodyRotO);
            float targetRoll = Mth.clamp(yawDiff * 2.5F, -35.0F, 35.0F);
            this.currentRoll = Mth.lerp(0.2F, this.currentRoll, targetRoll);
        }
    }

    public float getRoll(float partialTick) {
        return Mth.lerp(partialTick, this.prevRoll, this.currentRoll);
    }

    protected SoundEvent getDeathSound() {
        return FBSoundEvents.FLUKE_SHRIMP_DEATH.get();
    }

    protected SoundEvent getHurtSound(DamageSource p_28281_) {
        return FBSoundEvents.FLUKE_SHRIMP_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return FBSoundEvents.FLUKE_SHRIMP_IDLE.get();
    }

    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 6.0D);
    }

    protected void registerGoals() {

        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(0, new TryFindWaterGoal(this));
        this.goalSelector.addGoal(1, new AquaticPanicGoal(this,1.0D));
        this.goalSelector.addGoal(4, new FollowSchoolLeaderGoal(this));
        this.goalSelector.addGoal(1, new RandomSwimmingGoal(this, 0.8D, 1) {
            @Override
            public boolean canUse() {
                return super.canUse() && isInWater();
            }
        });
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.8D, 15) {
            @Override
            public boolean canUse() {
                return !this.mob.isInWater() && super.canUse();
            }
        });
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(FBItems.FLUKE_SHRIMP_BUCKET.get());
    }
}
