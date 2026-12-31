package com.m3metal4.config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
public final class DynamicLightHelper {
    public static int itemLightLevel(ItemStack st) {
        if (st == null || st.isEmpty()) return 0;
        String id = BuiltInRegistries.ITEM.getKey(st.getItem()).getPath();
        if (id.equals("soul_torch") || id.equals("soul_lantern") || id.equals("soul_campfire") || id.equals("blaze_rod") || id.equals("magma_block")) return 10;
        if (id.equals("redstone_torch")) return 7;
        if (id.contains("lantern") || id.contains("torch") || id.equals("glowstone") || id.equals("shroomlight") ||
            id.equals("sea_lantern") || id.equals("jack_o_lantern") || id.equals("campfire") || id.equals("lava_bucket") || id.contains("froglight")) return 15;
        return 0;
    }
    public static int getHeldLightAt(BlockPos pos) {
        if (!M3Metal4Config.dynamicLights) return 0;
        LocalPlayer p = Minecraft.getInstance().player;
        if (p == null) return 0;
        int lvl = Math.max(itemLightLevel(p.getMainHandItem()), itemLightLevel(p.getOffhandItem()));
        if (lvl <= 0) return 0;
        return Math.max(0, Math.min(15, (int) Math.round(lvl - Math.sqrt(p.blockPosition().distSqr(pos)))));
    }
}
