package com.example.physicsmod.client;

import com.example.physicsmod.entity.DebrisEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

public class DebrisRenderer extends EntityRenderer<DebrisEntity> {

    private final BlockRenderDispatcher blockRenderer;

    public DebrisRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.blockRenderer = Minecraft.getInstance().getBlockRenderer();
    }

    @Override
    public void render(DebrisEntity entity, float yaw, float partialTick,
                       PoseStack pose, MultiBufferSource buffer, int light) {
        BlockState state = entity.getBlockState();
        if (state.isAir()) return;

        float t = entity.tickCount + partialTick;

        pose.pushPose();
        pose.scale(0.25f, 0.25f, 0.25f);
        pose.translate(-0.5, 0, -0.5);

        pose.translate(0.5, 0.5, 0.5);
        pose.mulPose(Axis.YP.rotationDegrees(t * 9.0f));
        pose.mulPose(Axis.XP.rotationDegrees(t * 13.0f));
        pose.translate(-0.5, -0.5, -0.5);

        blockRenderer.renderSingleBlock(state, pose, buffer, light, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(DebrisEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
