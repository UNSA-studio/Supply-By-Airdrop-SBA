package unsa.sbr.com.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import unsa.sbr.com.SupplyByAirdrop;
import unsa.sbr.com.block.SupplyCrateBlock;
import unsa.sbr.com.block.entity.SupplyCrateBlockEntity;

import java.util.function.Supplier;

public class BlockInit {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SupplyByAirdrop.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SupplyByAirdrop.MODID);

    public static final DeferredBlock<SupplyCrateBlock> SUPPLY_CRATE = BLOCKS.register("supply_crate",
            () -> new SupplyCrateBlock(BlockBehaviour.Properties.of().strength(2.0F).noOcclusion()));

    public static final Supplier<BlockEntityType<SupplyCrateBlockEntity>> SUPPLY_CRATE_ENTITY =
            BLOCK_ENTITIES.register("supply_crate",
                    () -> BlockEntityType.Builder.of(SupplyCrateBlockEntity::new, SUPPLY_CRATE.get()).build(null));
}
