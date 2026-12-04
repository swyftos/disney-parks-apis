package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CaptureOutputSurfaceOccupiedQuirk implements g0 {
    static boolean c() {
        return Build.BRAND.equalsIgnoreCase("Xiaomi");
    }
}
