package mod.mixin;

import mod.Cheat;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class GuiMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void hud(GuiGraphics g, DeltaTracker dt, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        g.drawString(mc.font, "MojCheat | FPS " + mc.getFps(), 4, 4, 0xFFAA55FF, true);
        g.drawString(mc.font, "[R] KillAura: " + (Cheat.aura ? "ON" : "OFF"), 4, 16, 0xFFFFFFFF, true);
        g.drawString(mc.font, "[G] ESP: " + (Cheat.esp ? "ON" : "OFF"), 4, 28, 0xFFFFFFFF, true);
    }
}
