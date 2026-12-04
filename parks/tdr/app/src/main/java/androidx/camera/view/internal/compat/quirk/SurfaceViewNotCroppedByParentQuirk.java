package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SurfaceViewNotCroppedByParentQuirk implements g0 {
    static boolean c() {
        return "XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL);
    }
}
