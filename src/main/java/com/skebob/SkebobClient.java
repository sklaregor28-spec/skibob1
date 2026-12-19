package com.skebob;

import com.skebob.client.SkebobModel;
import com.skebob.client.SkebobRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class SkebobClient implements ClientModInitializer {
    public static final EntityModelLayer SKEBOB_LAYER = new EntityModelLayer(
            new Identifier(SkebobMod.MOD_ID, "skebob"), "main"
    );

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(SKEBOB_LAYER, SkebobModel::getTexturedModelData);
        EntityRendererRegistry.register(SkebobMod.SKEBOB, SkebobRenderer::new);
    }
}
