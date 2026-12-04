package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p070o.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    private static boolean c() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    static boolean d(k kVar) {
        return c() && ((Integer) kVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
