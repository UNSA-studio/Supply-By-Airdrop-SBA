package unsa.sbr.com.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import unsa.sbr.com.init.BlockInit;
import unsa.sbr.com.init.EntityInit;

public class SupplyCrateEntity extends ItemEntity {
    public SupplyCrateEntity(EntityType<? extends SupplyCrateEntity> type, Level level) {
        super(type, level);
        this.setNoGravity(false);
    }

    public SupplyCrateEntity(Level level) {
        super(EntityInit.SUPPLY_CRATE.get(), level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            // 缓降效果
            Vec3 motion = this.getDeltaMovement();
            if (!this.isNoGravity()) {
                this.setDeltaMovement(motion.x, -0.05, motion.z); // 慢速下降
            }
            if (this.onGround() || this.verticalCollision) {
                // 放置补给箱方块
                BlockPos pos = this.blockPosition();
                level().setBlockAndUpdate(pos, BlockInit.SUPPLY_CRATE.get().defaultBlockState());
                this.discard();
            }
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
}
