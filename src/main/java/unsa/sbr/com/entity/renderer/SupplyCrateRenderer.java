package unsa.sbr.com.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.entity.SupplyCrateEntity;

public class SupplyCrateRenderer extends EntityRenderer<SupplyCrateEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(SupplyByAirdrop.MODID, "textures/entity/supply_crate.png");

    public SupplyCrateRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(SupplyCrateEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // 暂时留空，等待运输机模型
    }

    @Override
    public ResourceLocation getTextureLocation(SupplyCrateEntity entity) {
        return TEXTURE;
    }
}
