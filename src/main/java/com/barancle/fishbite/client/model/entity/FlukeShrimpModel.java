package com.barancle.fishbite.client.model.entity;

import com.barancle.fishbite.client.animation.entity.FlukeShrimpAnimations;
import com.barancle.fishbite.entity.mob.FlukeShrimp;
import com.platypushasnohat.sinew.client.model.entity.SinewEntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FlukeShrimpModel extends SinewEntityModel<FlukeShrimp> {

    @Override
    protected void setupAnimations(FlukeShrimp entity, float limbSwing, float limbSwingAmount, float ageInTicks, float partialTicks, float netHeadYaw, float headPitch) {
        this.animateWalkSmooth(entity.swimAnimationState, FlukeShrimpAnimations.Swim, limbSwing, limbSwingAmount, partialTicks);
        this.animateIdleSmooth(entity.swimIdleAnimationState, FlukeShrimpAnimations.Idle, ageInTicks, partialTicks, limbSwingAmount);
        this.animateSmooth(entity.flopAnimationState, FlukeShrimpAnimations.Idle, ageInTicks, partialTicks);
        this.SwimControl.xRot = Mth.lerp( entity.getTicksOutsideWater()/5f, headPitch * ((float)Math.PI / 180F)/1.5f, 0);
    }

    @Override
    public ModelPart root() {
        return Root;
    }

    private final ModelPart Root;
    private final ModelPart All;
    private final ModelPart Tail;
    private final ModelPart TailTip;
    private final ModelPart SwimControl;
    private final ModelPart Body;
    private final ModelPart leftWhisker;
    private final ModelPart rightWhisker;
    private final ModelPart LeftFrontLeg;
    private final ModelPart RightFrontLeg;
    private final ModelPart FrontLegs;
    private final ModelPart MiddleLegs;
    private final ModelPart BackLegs;

    public FlukeShrimpModel(ModelPart root) {
        this.Root = root.getChild("Root");
        this.All = this.Root.getChild("All");
        this.Tail = this.All.getChild("Tail");
        this.TailTip = this.Tail.getChild("TailTip");
        this.SwimControl = this.All.getChild("SwimControl");
        this.Body = this.SwimControl.getChild("Body");
        this.leftWhisker = this.Body.getChild("leftWhisker");
        this.rightWhisker = this.Body.getChild("rightWhisker");
        this.LeftFrontLeg = this.SwimControl.getChild("LeftFrontLeg");
        this.RightFrontLeg = this.SwimControl.getChild("RightFrontLeg");
        this.FrontLegs = this.SwimControl.getChild("FrontLegs");
        this.MiddleLegs = this.SwimControl.getChild("MiddleLegs");
        this.BackLegs = this.SwimControl.getChild("BackLegs");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition All = Root.addOrReplaceChild("All", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Tail = All.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(14, 31).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 5.0F));

        PartDefinition TailTip = Tail.addOrReplaceChild("TailTip", CubeListBuilder.create().texOffs(32, 16).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 7.0F));

        PartDefinition SwimControl = All.addOrReplaceChild("SwimControl", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 5.0F));

        PartDefinition Body = SwimControl.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -1.0F, -12.0F, 5.0F, 4.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 16).addBox(-0.5F, -1.0F, -20.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leftWhisker = Body.addOrReplaceChild("leftWhisker", CubeListBuilder.create().texOffs(18, 16).addBox(0.0F, -7.0F, -7.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.53F, 1.0F, -12.0F));

        PartDefinition rightWhisker = Body.addOrReplaceChild("rightWhisker", CubeListBuilder.create().texOffs(0, 27).addBox(0.0F, -7.0F, -7.0F, 0.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.53F, 1.0F, -12.0F));

        PartDefinition LeftFrontLeg = SwimControl.addOrReplaceChild("LeftFrontLeg", CubeListBuilder.create().texOffs(32, 20).addBox(0.0F, 0.0F, -1.5F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 3.0F, -9.5F));

        PartDefinition RightFrontLeg = SwimControl.addOrReplaceChild("RightFrontLeg", CubeListBuilder.create().texOffs(32, 26).addBox(0.0F, 0.0F, -1.5F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 3.0F, -9.5F));

        PartDefinition FrontLegs = SwimControl.addOrReplaceChild("FrontLegs", CubeListBuilder.create().texOffs(32, 32).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 3.0F, -6.0F));

        PartDefinition MiddleLegs = SwimControl.addOrReplaceChild("MiddleLegs", CubeListBuilder.create().texOffs(34, 0).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 3.0F, -3.5F));

        PartDefinition BackLegs = SwimControl.addOrReplaceChild("BackLegs", CubeListBuilder.create().texOffs(34, 3).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 3.0F, -1.0F));

        return LayerDefinition.create(meshdefinition, 48, 48);
    }
}
