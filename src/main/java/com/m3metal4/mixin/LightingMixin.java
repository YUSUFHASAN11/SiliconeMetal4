package com.m3metal4.mixin;
import com.m3metal4.config.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(LevelReader.class)
public interface LightingMixin {
    @Inject(method = "getMaxLocalRawBrightness(Lnet/minecraft/core/BlockPos;)I", at = @At("RETURN"), cancellable = true)
    private void m3metal4$l1(BlockPos p, CallbackInfoReturnable<Integer> cir) {
        if (M3Metal4Config.fullbright) { cir.setReturnValue(15); return; }
        int d = DynamicLightHelper.getHeldLightAt(p); if (d > cir.getReturnValue()) cir.setReturnValue(d);
    }
    @Inject(method = "getMaxLocalRawBrightness(Lnet/minecraft/core/BlockPos;I)I", at = @At("RETURN"), cancellable = true)
    private void m3metal4$l2(BlockPos p, int s, CallbackInfoReturnable<Integer> cir) {
        if (M3Metal4Config.fullbright) { cir.setReturnValue(15); return; }
        int d = DynamicLightHelper.getHeldLightAt(p); if (d > cir.getReturnValue()) cir.setReturnValue(d);
    }
}
