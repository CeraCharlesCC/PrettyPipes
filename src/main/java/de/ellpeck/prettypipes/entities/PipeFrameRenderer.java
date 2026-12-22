package de.ellpeck.prettypipes.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;

public class PipeFrameRenderer extends ItemFrameRenderer<PipeFrameEntity> {

    public PipeFrameRenderer(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn);
    }

    @Override
    public void render(PipeFrameEntity entityIn, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
        super.render(entityIn, entityYaw, partialTicks, matrixStackIn, bufferIn, packedLightIn);
        matrixStackIn.pushPose();
        var direction = entityIn.getDirection();
        var vec3d = this.getRenderOffset(entityIn, partialTicks);
        matrixStackIn.translate(-vec3d.x, -vec3d.y, -vec3d.z);
        matrixStackIn.translate(direction.getStepX() * 0.46875, direction.getStepY() * 0.46875, direction.getStepZ() * 0.46875);
        matrixStackIn.mulPose(Axis.XP.rotationDegrees(entityIn.getXRot()));
        matrixStackIn.mulPose(Axis.YP.rotationDegrees(180.0F - entityIn.getYRot()));

        matrixStackIn.translate(0, 0, entityIn.isInvisible() ? 0.5F : 0.4375F);
        matrixStackIn.mulPose(Axis.ZP.rotationDegrees(entityIn.getRotation() * 45.0F));

        var font = this.getFont();
        var amount = entityIn.getAmount();
        var amountStrg = amount < 0 ? "?" : String.valueOf(amount);
        var x = 0.5F - font.width(amountStrg) / 2F;
        matrixStackIn.translate(0, 0.32F, 0);
        matrixStackIn.scale(-0.02F, -0.02F, 0.02F);
        font.drawInBatch(amountStrg, x, 0, 0xFFFFFFFF, false, matrixStackIn.last().pose(), bufferIn, Font.DisplayMode.NORMAL, 0, packedLightIn);

        matrixStackIn.popPose();
    }
}
