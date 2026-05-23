package unsa.sbr.com.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Arrays;
import java.util.List;

public class AirdropConfig {
    public static final ModConfigSpec SPEC;
    public static final AirdropConfig INSTANCE;

    public static int cooldownSeconds;
    public static int flareFlightDuration;
    public static int durabilityPerUse;
    public static boolean signalFlareRequired;
    public static int minItems;
    public static int maxItems;
    public static List<String> lootBlacklist;

    static {
        Pair<AirdropConfig, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(AirdropConfig::new);
        SPEC = pair.getRight();
        INSTANCE = pair.getLeft();
    }

    private AirdropConfig(ModConfigSpec.Builder builder) {
        builder.comment("Supply by Airdrop Configuration");
        cooldownSeconds = builder
                .comment("Cooldown between flare gun uses in seconds")
                .defineInRange("cooldownSeconds", 30, 0, 3600);
        flareFlightDuration = builder
                .comment("Flare flight duration in seconds before airdrop appears")
                .defineInRange("flareFlightDuration", 3, 1, 60);
        durabilityPerUse = builder
                .comment("Durability consumed per flare gun use")
                .defineInRange("durabilityPerUse", 1, 0, 64);
        signalFlareRequired = builder
                .comment("Whether a signal flare item is required to use flare gun")
                .define("signalFlareRequired", true);
        minItems = builder
                .comment("Minimum number of items in a supply crate")
                .defineInRange("minItems", 5, 1, 27);
        maxItems = builder
                .comment("Maximum number of items in a supply crate")
                .defineInRange("maxItems", 15, 1, 27);
        lootBlacklist = builder
                .comment("Item IDs (e.g. 'minecraft:air') to exclude from random loot, even though nothing is blocked by default")
                .define("lootBlacklist", Arrays.asList("create:super_glue")); // 例子
    }
}
