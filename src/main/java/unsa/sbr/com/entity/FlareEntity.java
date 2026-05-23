package unsa.sbr.com.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import unsa.sbr.com.config.AirdropConfig;
import unsa.sbr.com.init.EntityInit;

public class FlareEntity extends Projectile {
    private int life = 0;
    private static final int MAX_LIFE = 60; // 3秒 @ 20tick/s

    public FlareEntity(EntityType<? extends FlareEntity> type, Level level) {
        super(type, level);
    }

    public FlareEntity(Level level, LivingEntity shooter) {
        super(EntityInit.FLARE.get(), shooter, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            life++;
            if (life >= AirdropConfig.flareFlightDuration * 20) {
                // 生成空投
                BlockPos pos = this.blockPosition().above(20); // 高空出现
                SupplyCrateEntity crate = new SupplyCrateEntity(level());
                crate.setPos(pos.getX() + random.nextInt(16) - 8, pos.getY(), pos.getZ() + random.nextInt(16) - 8);
                level().addFreshEntity(crate);
                this.discard();
            }
        }
    }

    @Override
    protected void onHit(HitResult result) {
        // 命中时不处理，由时间控制
    }

    @Override
    protected boolean canHitEntity(net.minecraft.world.entity.Entity target) {
        return false;
    }
}
