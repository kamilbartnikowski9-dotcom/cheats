package mod;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class Cheat {
    public static boolean aura, esp;
    private static boolean rWas, gWas;

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;
        boolean r = InputConstants.isKeyDown(mc.getWindow(), 82); // R
        boolean g = InputConstants.isKeyDown(mc.getWindow(), 71); // G
        if (mc.screen == null) {
            if (r && !rWas) aura = !aura;
            if (g && !gWas) esp = !esp;
        }
        rWas = r;
        gWas = g;

        if (!aura || mc.screen != null || mc.player.getAttackStrengthScale(0.5f) < 1f) return;
        Entity best = null;
        double bestDist = 9; // zasieg 3 bloki (do kwadratu)
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e == mc.player || !(e instanceof LivingEntity l) || !l.isAlive()) continue;
            double d = mc.player.distanceToSqr(e);
            if (d < bestDist && mc.player.hasLineOfSight(e)) {
                best = e;
                bestDist = d;
            }
        }
        if (best != null) {
            mc.gameMode.attack(mc.player, best);
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
}
