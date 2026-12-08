package dev.lumenmc.mending.client;

import dev.lumenmc.mending.core.MendingConfig;
import dev.lumenmc.ui.config.ConfigBuilder;
import dev.lumenmc.ui.logic.SliderMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The config screen, built with LumenUI's ConfigBuilder. */
public final class MendingConfigScreen {
    private MendingConfigScreen() {
    }

    public static Screen create(Screen parent) {
        MendingConfig cfg = MendingConfig.INSTANCE;
        return ConfigBuilder.create(Component.translatable("lumenmending.config.title"))
                .onSave(cfg::save)
                .slider(Component.translatable("lumenmending.config.xp_per_click"),
                        SliderMapping.linear(1, 200, 1), () -> cfg.xpPerClick, v -> cfg.xpPerClick = (int) v, 40,
                        v -> Component.literal(Integer.toString((int) v)))
                .toggle(Component.translatable("lumenmending.config.hold_ramp"), () -> cfg.holdRamp,
                        v -> cfg.holdRamp = v, true)
                .slider(Component.translatable("lumenmending.config.hold_max_xp"),
                        SliderMapping.linear(40, 2000, 10), () -> cfg.holdMaxXp, v -> cfg.holdMaxXp = (int) v, 1000,
                        v -> Component.literal(Integer.toString((int) v)))
                .slider(Component.translatable("lumenmending.config.min_xp_left"),
                        SliderMapping.linear(0, 500, 1), () -> cfg.minXpLeft, v -> cfg.minXpLeft = (int) v, 0,
                        v -> Component.literal(Integer.toString((int) v)))
                .toggle(Component.translatable("lumenmending.config.cap_to_needed"), () -> cfg.capToNeeded,
                        v -> cfg.capToNeeded = v, true)
                .toggle(Component.translatable("lumenmending.config.require_sneak"), () -> cfg.requireSneak,
                        v -> cfg.requireSneak = v, true)
                .build(parent);
    }
}
