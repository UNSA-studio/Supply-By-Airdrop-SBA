package unsa.sbr.com.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.entity.renderer.FlareRenderer;
import unsa.sbr.com.entity.renderer.SupplyCrateRenderer;
import unsa.sbr.com.init.EntityInit;

@EventBusSubscriber(modid = SupplyByAirdrop.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityInit.FLARE.get(), FlareRenderer::new);
        event.registerEntityRenderer(EntityInit.SUPPLY_CRATE.get(), SupplyCrateRenderer::new);
    }
}
