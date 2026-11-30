package lh0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 {
    public boolean a = false;
    public boolean b = false;
    public int c;
    public AtomicBoolean d;

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final void a(CameraCharacteristics cameraCharacteristics, q4 q4Var) {
        boolean z;
        Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
        boolean zH = true;
        if (f != null) {
            com.microblink.blinkcard.util.b.k(this, "Minimum focus distance: {}", f);
            if (f.floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        com.microblink.blinkcard.util.b.g(this, "Camera has fixed lens: {}", Boolean.valueOf(z));
        this.a = !z;
        if (p5.a()) {
            try {
                Boolean bool = (Boolean) cameraCharacteristics.get(v3.a);
                if (bool != null) {
                    if (bool.booleanValue()) {
                        v5 v5VarA = q4Var.a();
                        if (v5VarA != null) {
                            zH = true ^ q4Var.h(v5VarA.l);
                        }
                        if (zH) {
                            com.microblink.blinkcard.util.b.g(this, "Samsung Phase AF is supported, but buggy on this device. Will not enabled it!", new Object[0]);
                            bool = Boolean.FALSE;
                        }
                    }
                    this.b = bool.booleanValue();
                }
            } catch (IllegalArgumentException unused) {
                com.microblink.blinkcard.util.b.g(this, "Unable to query device for PAF availability", new Object[0]);
                this.b = false;
            }
            com.microblink.blinkcard.util.b.g(this, "Samsung Phase AF supported: {}", Boolean.valueOf(this.b));
        }
    }

    public final void b(CaptureRequest.Builder builder) {
        if (this.a) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
        } else {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 0);
        }
        if (this.b) {
            com.microblink.blinkcard.util.b.a(this, "Activating Samsung Phase AF", new Object[0]);
            builder.set(x.a, 1);
        }
    }
}
