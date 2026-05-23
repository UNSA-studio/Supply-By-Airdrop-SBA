package unsa.sbr.com.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import unsa.sbr.com.config.AirdropConfig;
import unsa.sbr.com.init.ItemInit;
import unsa.sbr.com.entity.FlareEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FlareGunItem extends Item {
    private static final Map<UUID, Long> cooldowns = new HashMap<>();

    public FlareGunItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            // 冷却检查
            long now = System.currentTimeMillis();
            long cooldown = AirdropConfig.cooldownSeconds * 1000L;
            if (cooldowns.containsKey(player.getUUID())) {
                long last = cooldowns.get(player.getUUID());
                if (now - last < cooldown) {
                    return InteractionResultHolder.fail(stack);
                }
            }

            // 寻找弹药
            boolean hasFlare = false;
            for (ItemStack invStack : player.getInventory().items) {
                if (invStack.is(ItemInit.FLARE.get())) {
                    hasFlare = true;
                    invStack.shrink(1);
                    break;
                }
            }
            if (!hasFlare && AirdropConfig.signalFlareRequired) {
                return InteractionResultHolder.fail(stack);
            }

            // 生成信号弹实体
            FlareEntity flare = new FlareEntity(level, player);
            flare.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 0.5F);
            level.addFreshEntity(flare);

            // 消耗耐久
            stack.hurtAndBreak(AirdropConfig.durabilityPerUse, player,
                    p -> p.broadcastBreakEvent(hand));
            cooldowns.put(player.getUUID(), now);
        }
        return InteractionResultHolder.success(stack);
    }
}
