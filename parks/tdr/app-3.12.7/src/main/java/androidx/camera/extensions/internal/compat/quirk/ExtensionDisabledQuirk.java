package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ExtensionDisabledQuirk implements g0 {
    private static boolean c() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean d() {
        return "google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean e() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    static boolean f() {
        return d() || c() || e();
    }
}
