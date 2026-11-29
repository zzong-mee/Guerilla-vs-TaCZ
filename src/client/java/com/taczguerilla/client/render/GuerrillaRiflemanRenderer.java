package com.taczguerilla.client.render;

import com.taczguerilla.GuerillaVsTacz;
import com.taczguerilla.entity.GuerrillaRiflemanEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

/** Uses the vanilla humanoid mesh with an original 64x64 skin. */
public final class GuerrillaRiflemanRenderer extends HumanoidMobRenderer<
        GuerrillaRiflemanEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
        GuerillaVsTacz.MOD_ID, "textures/entity/guerrilla_rifleman.png");

    public GuerrillaRiflemanRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) {
        return TEXTURE;
    }
}
