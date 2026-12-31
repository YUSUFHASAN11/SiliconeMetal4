package com.m3metal4.mixin;
import com.m3metal4.config.SiliconeVideoScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(VideoSettingsScreen.class)
abstract class VideoSettingsMixin {
    @Inject(method = "addOptions", at = @At("HEAD"), cancellable = true)
    private void m3metal4$open(CallbackInfo ci) {
        if (SiliconeVideoScreen.bypassOnce) { SiliconeVideoScreen.bypassOnce = false; return; }
        Minecraft mc = Minecraft.getInstance(); mc.setScreenAndShow(new SiliconeVideoScreen(mc.gui.screen())); ci.cancel();
    }
}
