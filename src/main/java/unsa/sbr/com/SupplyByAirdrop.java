package unsa.sbr.com;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import unsa.sbr.com.config.AirdropConfig;
import unsa.sbr.com.init.*;

@Mod(SupplyByAirdrop.MODID)
public class SupplyByAirdrop {
    public static final String MODID = "supplybyairdrop";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SupplyByAirdrop(IEventBus modEventBus, ModContainer modContainer) {
        ItemInit.ITEMS.register(modEventBus);
        BlockInit.BLOCKS.register(modEventBus);
        BlockInit.BLOCK_ENTITIES.register(modEventBus);
        EntityInit.ENTITIES.register(modEventBus);
        CreativeTabInit.TABS.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, AirdropConfig.SPEC);
    }
}
