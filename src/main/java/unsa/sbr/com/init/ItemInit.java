package unsa.sbr.com.init;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.item.FlareGunItem;
import unsa.sbr.com.item.FlareItem;

public class ItemInit {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SupplyByAirdrop.MODID);

    public static final DeferredItem<FlareGunItem> FLARE_GUN = ITEMS.register("flare_gun",
            () -> new FlareGunItem(new Item.Properties().stacksTo(1).durability(64)));
    public static final DeferredItem<FlareItem> FLARE = ITEMS.register("flare",
            () -> new FlareItem(new Item.Properties().stacksTo(64)));
}
