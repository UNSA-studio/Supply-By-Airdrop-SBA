package unsa.sbr.com.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import unsa.sbr.com.SupplyByAirdrop;

import java.util.function.Supplier;

public class CreativeTabInit {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SupplyByAirdrop.MODID);

    public static final Supplier<CreativeModeTab> SUPPLY_TAB = TABS.register("supply_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.supplybyairdrop"))
                    .icon(() -> new ItemStack(ItemInit.FLARE_GUN.get()))
                    .displayItems((params, output) -> {
                        output.accept(ItemInit.FLARE_GUN.get());
                        output.accept(ItemInit.FLARE.get());
                        output.accept(BlockInit.SUPPLY_CRATE.get());
                    })
                    .build());
}
