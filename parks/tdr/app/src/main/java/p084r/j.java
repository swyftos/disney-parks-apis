package p084r;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p061m.a;

/* JADX INFO: compiled from: ImageCapturePixelHDRPlus.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {
    @SuppressLint({"NewApi"})
    public void a(int i5, a.C0191a c0191a) {
        if (((ImageCapturePixelHDRPlusQuirk) b.b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i5 == 0) {
            c0191a.f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i5 != 1) {
                return;
            }
            c0191a.f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
