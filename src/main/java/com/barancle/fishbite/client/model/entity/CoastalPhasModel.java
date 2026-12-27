package com.barancle.fishbite.client.model.entity;

import com.barancle.fishbite.client.animation.entity.CoastalPhasAnimations;
import com.barancle.fishbite.entity.mob.CoastalPhas;
import com.platypushasnohat.sinew.client.model.entity.SinewEntityModel;
import com.platypushasnohat.sinew.entity.base.AnimatedTamableAnimal;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CoastalPhasModel<C extends AnimatedTamableAnimal> extends SinewEntityModel<CoastalPhas> {

    @Override
    public ModelPart root() {
            return Root;
    }

    @Override
    protected void setupAnimations(CoastalPhas coastalPhas, float limbSwing, float limbSwingAmount, float ageInTicks, float partialTicks, float netHeadYaw, float headPitch) {
        this.animateWalkSmooth(coastalPhas.walkAnimationState, CoastalPhasAnimations.WALK, limbSwing, limbSwingAmount, 5.0F, 1.21F, partialTicks);
        this.animateWalkSmooth(coastalPhas.swimAnimationState, CoastalPhasAnimations.WALK, limbSwing, limbSwingAmount, 5.0F, 1.21F, partialTicks);
        this.animateIdleSmooth(coastalPhas.idleAnimationState, CoastalPhasAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount);
        this.Head.yRot += Math.clamp(netHeadYaw * Mth.DEG_TO_RAD, Mth.PI / -4.0F, Mth.PI / 4.0F);
        this.Head.xRot += Math.clamp(headPitch * Mth.DEG_TO_RAD, Mth.PI / -4.0F, Mth.PI / 4.0F);
    }

    private final ModelPart Root;
    private final ModelPart All;
    private final ModelPart Body;
    private final ModelPart Head;
    private final ModelPart Tail;
    private final ModelPart LeftLeg;
    private final ModelPart RightLeg;

    public CoastalPhasModel(ModelPart root) {
        this.Root = root.getChild("Root");
        this.All = this.Root.getChild("All");
        this.Body = this.All.getChild("Body");
        this.Head = this.All.getChild("Head");
        this.Tail = this.All.getChild("Tail");
        this.LeftLeg = this.All.getChild("LeftLeg");
        this.RightLeg = this.All.getChild("RightLeg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition All = Root.addOrReplaceChild("All", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Body = All.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.0F, -5.0F, 8.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(4.0F, -2.0F, -4.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-6.0F, -2.0F, -4.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

        PartDefinition Head = All.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 15).addBox(-2.9699F, -5.0F, -3.0301F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 31).addBox(0.0301F, 0.0F, -3.0301F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -3.7F, 0.0F, 0.7854F, 0.0F));

        PartDefinition Tail = All.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(24, 15).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 4.0F));

        PartDefinition leftLeg = All.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(14, 30).addBox(-1.0F, 0.0F, -3.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -4.2F, 1.0F));

        PartDefinition rightLeg = All.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(26, 30).addBox(-2.0F, 0.0F, -3.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -4.2F, 1.0F));

        return LayerDefinition.create(meshdefinition, 48, 48);
    }

    public static LayerDefinition createBabyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition All = Root.addOrReplaceChild("All", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Body = All.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.4142F, -3.0F, -1.5858F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition LeftLeg = All.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(0, 6).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, -2.0F, 0.4F));

        PartDefinition RightLeg = All.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(4, 6).addBox(0.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, -2.0F, 0.4F));

        PartDefinition Head = All.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Tail = All.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 16, 16);
    }
}
