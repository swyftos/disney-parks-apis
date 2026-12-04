package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class RepeatingStreamConstraintForVideoRecordingQuirk implements g0 {
    public static boolean c() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    static boolean d() {
        return c();
    }
}
