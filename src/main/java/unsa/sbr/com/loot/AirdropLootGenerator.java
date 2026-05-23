package unsa.sbr.com.loot;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import unsa.sbr.com.block.entity.SupplyCrateBlockEntity;
import unsa.sbr.com.config.AirdropConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AirdropLootGenerator {
    private static List<Item> cachedItemPool = null;

    public static void fillCrate(SupplyCrateBlockEntity crate) {
        Level level = crate.getLevel();
        if (level == null) return;
        RandomSource random = level.random;

        if (cachedItemPool == null) {
            buildItemPool();
        }

        int itemCount = random.nextInt(AirdropConfig.minItems, AirdropConfig.maxItems + 1);
        for (int i = 0; i < itemCount; i++) {
            if (i >= 27) break; // 箱子只有27格
            Item item = cachedItemPool.get(random.nextInt(cachedItemPool.size()));
            int maxStack = item.getDefaultMaxStackSize();
            int amount = random.nextInt(1, Math.min(maxStack, item.getDefaultMaxStackSize()) + 1); // 随机堆叠
            crate.setItem(i, new ItemStack(item, amount));
        }
    }

    private static void buildItemPool() {
        List<Item> pool = new ArrayList<>();
        for (Item item : BuiltInRegistries.ITEM) {
            // 过滤条件：仅排除已知不安全的实体/技术物品
            if (isAllowed(item)) {
                pool.add(item);
            }
        }
        cachedItemPool = pool;
    }

    private static boolean isAllowed(Item item) {
        // 保留空气，命令方块等，不做特殊屏蔽，仅排除极少部分确认不安全的物品
        // 此处可扩展黑名单配置
        String id = BuiltInRegistries.ITEM.getKey(item).toString();
        return !AirdropConfig.lootBlacklist.contains(id);
    }
}
