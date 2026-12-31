package com.m3metal4.mixin;
import com.m3metal4.config.*;
import java.util.List;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Hud.class)
abstract class HudMixin {
    @Shadow @Final private Minecraft minecraft;
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void m3metal4$shaders(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) {
        if (minecraft.level == null || M3Metal4Config.shaderPreset == M3Metal4Config.ShaderPreset.OFF) return;
        int w = minecraft.getWindow().getGuiScaledWidth(), h = minecraft.getWindow().getGuiScaledHeight();
        if (M3Metal4Config.shaderPreset == M3Metal4Config.ShaderPreset.SILICONE_LITE) {
            g.fillGradient(0, 0, w, h, 0x18FFD27D, 0x101E3A8A); g.fill(0, 0, w, 14, 0x22000000); g.fill(0, h - 14, w, h, 0x22000000);
        } else {
            g.fillGradient(0, 0, w, h, 0x28FFB74D, 0x1E0C4A6E);
            for (int i = -2; i <= 2; i++) { int rx = (int)(w * 0.72) + i * (w / 10); g.fillGradient(rx - 18, 0, rx + 18, (int)(h * 0.78), 0x1CFFE082, 0x00FFE082); }
            g.fill(0, 0, w, 20, 0x38000000); g.fill(0, h - 20, w, h, 0x38000000);
        }
    }
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void m3metal4$telemetry(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) {
        List<String> lines = M3Metal4HudHelper.getLines(minecraft.getDebugOverlay().showDebugScreen());
        if (lines.isEmpty()) return;
        int w = minecraft.getWindow().getGuiScaledWidth(), y = minecraft.getWindow().getGuiScaledHeight() - 10 * lines.size() - 2;
        for (String line : lines) { g.text(minecraft.font, line, w - minecraft.font.width(line) - 2, y, 0xFFFFFFFF, true); y += 10; }
    }
}
