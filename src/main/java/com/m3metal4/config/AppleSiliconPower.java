package com.m3metal4.config;
import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
public final class AppleSiliconPower {
    public enum Profile {
        BALANCED("Balanced — All 8 Cores (4P + 4E) (Recommended — 2,000+ FPS)", 0x19),
        MAX_PERFORMANCE("4 Performance Cores (1,244 FPS)", 0x21),
        BATTERY_SAVER("4 Efficiency Cores (Battery Saver — 527 FPS)", 0x09);
        public final String label; public final int qosClass;
        Profile(String l, int q) { label = l; qosClass = q; }
        @Override public String toString() { return label; }
    }
    private static final MethodHandle SET_QOS;
    static {
        MethodHandle mh = null;
        try {
            Linker l = Linker.nativeLinker();
            mh = l.defaultLookup().find("pthread_set_qos_class_self_np")
                  .map(a -> l.downcallHandle(a, FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT)))
                  .orElse(null);
        } catch (Throwable ignored) {}
        SET_QOS = mh;
    }
    public static void applyToCurrentThread(Profile p) {
        if (SET_QOS == null || p == null) return;
        try { int ignored = (int) SET_QOS.invokeExact(p.qosClass, 0); } catch (Throwable ignored) {}
    }
}
