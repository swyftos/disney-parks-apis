package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Preview3AThreadCrashQuirk implements g0 {
    static boolean c() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
