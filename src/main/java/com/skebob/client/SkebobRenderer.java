package com.skebob.client;

import com.skebob.SkebobClient;
import com.skebob.SkebobMod;
import com.skebob.entity.SkebobEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class SkebobRenderer extends MobEntityRenderer<SkebobEntity, SkebobModel> {
    private static final Identifier TEXTURE = new Identifier(SkebobMod.MOD_ID, "textures/entity/skebob.png");

    public SkebobRenderer(EntityRendererFactory.Context context) {
        super(context, new SkebobModel(context.getPart(SkebobClient.SKEBOB_LAYER)), 0.4F);
    }

    @Override
    public Identifier getTexture(SkebobEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(SkebobEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(0.65F, 0.65F, 0.65F);
    }
}
