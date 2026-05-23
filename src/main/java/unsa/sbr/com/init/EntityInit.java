package unsa.sbr.com.init;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.entity.FlareEntity;
import unsa.sbr.com.entity.SupplyCrateEntity;

import java.util.function.Supplier;

public class EntityInit {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, SupplyByAirdrop.MODID);

    public static final Supplier<EntityType<FlareEntity>> FLARE = ENTITIES.register("flare",
            () -> EntityType.Builder.<FlareEntity>of(FlareEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .build("flare"));

    public static final Supplier<EntityType<SupplyCrateEntity>> SUPPLY_CRATE = ENTITIES.register("supply_crate",
            () -> EntityType.Builder.<SupplyCrateEntity>of(SupplyCrateEntity::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .clientTrackingRange(80)
                    .updateInterval(3)
                    .build("supply_crate"));
}
