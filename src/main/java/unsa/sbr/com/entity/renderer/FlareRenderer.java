package unsa.sbr.com.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.entity.FlareEntity;

public class FlareRenderer extends EntityRenderer<FlareEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(SupplyByAirdrop.MODID, "textures/entity/flare.png");

    public FlareRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(FlareEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // 暂时留空，等待你提供模型和渲染逻辑
    }

    @Override
    public ResourceLocation getTextureLocation(FlareEntity entity) {
        return TEXTURE;
    }
}
