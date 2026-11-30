package xg0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class b0 {
    public static CaptureRequest.Key a(String str, Class cls) {
        if (q2.a(cls)) {
            throw new IllegalArgumentException("Including a type variable in a type reference is not allowed");
        }
        cls.hashCode();
        if (!o5.a()) {
            return null;
        }
        try {
            return (CaptureRequest.Key) l3.a(new Object[]{str, cls, 1});
        } catch (Exception e) {
            zg0.e.c(b0.class, e, "Failed to create Camera Key", new Object[0]);
            return null;
        }
    }

    public static CameraCharacteristics.Key b(String str, Class cls) {
        if (q2.a(cls)) {
            throw new IllegalArgumentException("Including a type variable in a type reference is not allowed");
        }
        cls.hashCode();
        if (!o5.a()) {
            return null;
        }
        try {
            return (CameraCharacteristics.Key) l3.a(new Object[]{str, cls, 0});
        } catch (Exception e) {
            zg0.e.c(b0.class, e, "Fail to create Camera Key.", new Object[0]);
            return null;
        }
    }
}
