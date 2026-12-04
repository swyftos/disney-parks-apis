package p066n;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p070o.k;

/* JADX INFO: compiled from: VideoStabilizationUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class W1 {
    public static boolean a(k kVar) {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) kVar.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
            for (int i5 : iArr) {
                if (i5 == 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
