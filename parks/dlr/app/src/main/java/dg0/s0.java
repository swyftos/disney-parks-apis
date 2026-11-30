package dg0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 {
    public boolean a = false;
    public boolean b = false;

    public final void a(CameraCharacteristics cameraCharacteristics) {
        if (p5.a()) {
            try {
                int[] iArr = (int[]) cameraCharacteristics.get(v3.b);
                if (iArr != null) {
                    for (int i : iArr) {
                        if (i == 0) {
                            this.a = true;
                            break;
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
                com.microblink.blinkcard.util.b.g(this, "Unable to query device for OIS operation mode availability", new Object[0]);
                this.a = false;
            }
            com.microblink.blinkcard.util.b.g(this, "Samsung optical image stabilisation picture mode supported: {}", Boolean.valueOf(this.a));
        }
        int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                if (i2 == 1) {
                    this.b = true;
                    break;
                }
            }
        }
        com.microblink.blinkcard.util.b.g(this, "Optical image stabilisation supported: {}", Boolean.valueOf(this.b));
    }

    public final void b(CaptureRequest.Builder builder) {
        if (this.b) {
            com.microblink.blinkcard.util.b.a(this, "Activating optical image stabilisation", new Object[0]);
            builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            if (this.a) {
                com.microblink.blinkcard.util.b.a(this, "Activating Samsung picture mode for optical image stabilisation", new Object[0]);
                builder.set(x.b, 0);
            }
        }
    }
}
