package p066n;

import android.hardware.camera2.CameraCharacteristics;
import p070o.k;

/* JADX INFO: compiled from: ZslUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h2 {
    public static boolean a(k kVar, int i5) {
        int[] iArr = (int[]) kVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i6 : iArr) {
                if (i6 == i5) {
                    return true;
                }
            }
        }
        return false;
    }
}
