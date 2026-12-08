package dev.lumenmc.mending.core;

import dev.lumenmc.mending.core.util.Utilities;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;


public class Common {
    public static final String MODID = "lumenmending";

    public static boolean willMend(Player player, ItemStack stack) {
        MendingConfig cfg = MendingConfig.get();
        return (!cfg.requireSneak || player.isShiftKeyDown()) && stack.isDamaged()
               && EnchantmentHelper.has(stack, EnchantmentEffectComponents.REPAIR_WITH_XP)
               && Utilities.getPlayerXP(player) - cfg.minXpLeft > 0;
    }

    /** Durability restored per XP point for this stack (mending multipliers included). */
    private static float durabilityPerXp(ServerPlayer player, ItemStack stack) {
        return EnchantmentHelper.modifyDurabilityToRepairFromXp(player.level(), stack, 1000) / 1000f;
    }

    private static final HoldRamp RAMP = new HoldRamp();

    public static void doMend(ServerPlayer player, ItemStack stack, float ratio) {
        MendingConfig cfg = MendingConfig.get();
        int available = Utilities.getPlayerXP(player) - cfg.minXpLeft;
        int perClick = cfg.holdRamp
                ? HoldRamp.allowed(cfg.xpPerClick, cfg.holdMaxXp, RAMP.next(player.getUUID(), player.level().getGameTime()))
                : cfg.xpPerClick;
        int xp = Math.min(perClick, available);
        float perXp = durabilityPerXp(player, stack) * ratio;
        if (cfg.capToNeeded && perXp > 0) {
            xp = Math.min(xp, (int) Math.ceil(stack.getDamageValue() / perXp));
        }
        if (xp <= 0) {
            return;
        }
        int couldRepair = EnchantmentHelper.modifyDurabilityToRepairFromXp(player.level(), stack, (int) (xp * ratio));
        int toRepair = Math.min(couldRepair, stack.getDamageValue());
        stack.setDamageValue(stack.getDamageValue() - toRepair);
        Utilities.spendPlayerXP(player, xp);
        // The server only resends XP when totalExperience differs from the last one sent; /xp add levels leaves it at 0.
        player.setExperienceLevels(player.experienceLevel);
    }
}
