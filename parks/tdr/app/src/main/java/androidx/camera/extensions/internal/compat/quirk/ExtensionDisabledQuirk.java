package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
