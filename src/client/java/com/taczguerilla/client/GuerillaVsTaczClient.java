package com.taczguerilla.client;

import com.taczguerilla.client.render.GuerrillaRiflemanRenderer;
import com.taczguerilla.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class GuerillaVsTaczClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.RIFLEMAN, GuerrillaRiflemanRenderer::new);
    }
}
