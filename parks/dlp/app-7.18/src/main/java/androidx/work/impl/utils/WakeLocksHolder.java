package androidx.work.impl.utils;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class WakeLocksHolder {
    public static final WakeLocksHolder INSTANCE = new WakeLocksHolder();
    private static final WeakHashMap wakeLocks = new WeakHashMap();

    private WakeLocksHolder() {
    }

    public final WeakHashMap getWakeLocks() {
        return wakeLocks;
    }
}
