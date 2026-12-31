package com.m3metal4.mixin;
import com.m3metal4.config.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(LocalPlayer.class)
abstract class PlayerLightTickMixin {
    @Unique private BlockPos m3$pos = BlockPos.ZERO; @Unique private int m3$lvl = 0; @Unique private boolean m3$fb = false;
    @Inject(method = "tick", at = @At("TAIL"))
    private void m3metal4$tick(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance(); if (mc.level == null) return;
        LocalPlayer self = (LocalPlayer)(Object)this;
        int lvl = M3Metal4Config.dynamicLights ? Math.max(DynamicLightHelper.itemLightLevel(self.getMainHandItem()), DynamicLightHelper.itemLightLevel(self.getOffhandItem())) : 0;
        BlockPos pos = self.blockPosition();
        if (m3$fb != M3Metal4Config.fullbright || lvl != m3$lvl || (lvl > 0 && !pos.equals(m3$pos))) {
            int r = (m3$fb != M3Metal4Config.fullbright) ? 4 : 1;
            for (int x = -r; x <= r; x++) for (int y = -2; y <= 2; y++) for (int z = -r; z <= r; z++)
                mc.level.setSectionDirtyWithNeighbors((pos.getX() >> 4) + x, (pos.getY() >> 4) + y, (pos.getZ() >> 4) + z);
            m3$fb = M3Metal4Config.fullbright; m3$pos = pos; m3$lvl = lvl;
        }
    }
}
