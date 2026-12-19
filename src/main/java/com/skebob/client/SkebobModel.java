package com.skebob.client;

import com.skebob.entity.SkebobEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class SkebobModel extends SinglePartEntityModel<SkebobEntity> {
    private final ModelPart root;
    private final ModelPart legLeft;
    private final ModelPart legRight;
    private final ModelPart headGroup;

    public SkebobModel(ModelPart root) {
        this.root = root;
        this.legLeft = root.getChild("leg_left");
        this.legRight = root.getChild("leg_right");
        this.headGroup = root.getChild("head_group");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        ModelPartData legLeft = root.addChild("leg_left", ModelPartBuilder.create()
                .uv(20, 44).cuboid(-0.6F, 0.0F, -0.9F, 1.2F, 7.5F, 1.8F)
                .uv(20, 44).cuboid(-1.3F, 6.7F, 0.5F, 0.8F, 0.8F, 2.6F)
                .uv(20, 44).cuboid(-0.3F, 6.7F, 0.5F, 0.8F, 0.8F, 2.9F)
                .uv(20, 44).cuboid(0.7F, 6.7F, 0.5F, 0.7F, 0.8F, 2.4F),
                ModelTransform.pivot(-1.7F, 16.5F, -0.3F));

        ModelPartData legRight = root.addChild("leg_right", ModelPartBuilder.create()
                .uv(20, 44).cuboid(-0.6F, 0.0F, -0.9F, 1.2F, 7.5F, 1.8F)
                .uv(20, 44).cuboid(0.5F, 6.7F, 0.5F, 0.8F, 0.8F, 2.6F)
                .uv(20, 44).cuboid(-0.5F, 6.7F, 0.5F, 0.8F, 0.8F, 2.9F)
                .uv(20, 44).cuboid(-1.4F, 6.7F, 0.5F, 0.7F, 0.8F, 2.4F),
                ModelTransform.pivot(1.7F, 16.5F, -0.3F));

        ModelPartData headGroup = root.addChild("head_group", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.2F, -1.0F, -4.2F, 8.4F, 1.0F, 8.4F)
                .uv(0, 0).cuboid(-5.2F, -2.3F, -5.2F, 10.4F, 1.3F, 10.4F)
                .uv(0, 0).cuboid(-5.8F, -6.7F, -5.8F, 11.6F, 4.4F, 11.6F)
                .uv(0, 0).cuboid(-5.2F, -8.0F, -5.2F, 10.4F, 1.3F, 10.4F)
                .uv(0, 0).cuboid(-4.2F, -9.0F, -4.2F, 8.4F, 1.0F, 8.4F)
                .uv(0, 22).cuboid(-4.6F, -10.1F, -4.6F, 9.2F, 1.4F, 9.2F)
                .uv(0, 22).cuboid(-5.4F, -11.1F, -4.2F, 10.8F, 1.6F, 8.4F)
                .uv(0, 22).cuboid(-4.0F, -12.3F, -3.6F, 8.0F, 1.2F, 7.1F)
                .uv(0, 22).cuboid(-6.2F, -11.7F, -1.4F, 1.0F, 1.8F, 2.8F)
                .uv(0, 22).cuboid(5.2F, -11.7F, -1.4F, 1.0F, 1.8F, 2.8F)
                .uv(0, 22).cuboid(-1.4F, -13.9F, -1.4F, 2.8F, 1.6F, 2.8F)
                .uv(0, 22).cuboid(-3.0F, -13.4F, -2.2F, 1.4F, 1.4F, 1.6F)
                .uv(0, 22).cuboid(1.6F, -13.2F, 0.4F, 1.4F, 1.2F, 1.4F)
                .uv(40, 22).cuboid(-2.3F, -5.9F, 5.4F, 4.6F, 3.2F, 2.8F)
                .uv(40, 30).cuboid(-2.0F, -5.3F, 8.2F, 4.0F, 3.0F, 2.6F)
                .uv(40, 37).cuboid(-1.6F, -4.3F, 10.8F, 3.2F, 2.8F, 2.2F)
                .uv(40, 37).cuboid(-1.1F, -3.1F, 13.0F, 2.2F, 2.4F, 1.4F)
                .uv(0, 44).cuboid(-2.7F, -8.3F, 5.2F, 2.4F, 2.4F, 0.9F)
                .uv(0, 44).cuboid(0.3F, -8.3F, 5.2F, 2.4F, 2.4F, 0.9F)
                .uv(12, 44).cuboid(-2.1F, -7.8F, 5.9F, 1.3F, 1.4F, 0.5F)
                .uv(12, 44).cuboid(0.8F, -7.8F, 5.9F, 1.3F, 1.4F, 0.5F),
                ModelTransform.pivot(0.0F, 17.0F, 0.0F));

        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void setAngles(SkebobEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float swing = MathHelper.cos(limbAngle * 0.85F) * 0.75F * limbDistance;
        this.legLeft.pitch = swing;
        this.legRight.pitch = -swing;

        this.headGroup.yaw = headYaw * 0.017453292F * 0.6F;
        this.headGroup.pitch = headPitch * 0.017453292F * 0.4F + MathHelper.cos(limbAngle * 1.7F) * 0.08F * limbDistance;
        this.headGroup.roll = MathHelper.sin(limbAngle * 0.85F) * 0.10F * limbDistance;

        if (entity.isInSittingPose()) {
            this.headGroup.pivotY = 21.5F;
            this.legLeft.pitch = -1.2F;
            this.legRight.pitch = -1.2F;
        } else {
            this.headGroup.pivotY = 17.0F - Math.abs(MathHelper.sin(limbAngle * 0.85F)) * 0.75F * limbDistance;
        }
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha) {
        this.root.render(matrices, vertices, light, overlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
