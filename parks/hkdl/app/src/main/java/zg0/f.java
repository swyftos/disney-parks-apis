package zg0;

import android.content.Context;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.CameraType;
import xg0.k3;
import xg0.p4;
import xg0.t5;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class f {
    private static g a;

    public static boolean a(CameraType cameraType, Context context) {
        return t5.c(cameraType, context.getApplicationContext());
    }

    public static g b(Context context) {
        if (a == null) {
            try {
                k3.b();
                if (p4.e == null) {
                    p4.e = new p4(context.getApplicationContext());
                }
                p4 p4VarC = p4.c();
                if (!MicroblinkDeviceManager.c) {
                    e.b(f.class, "Device has ARMv7 processor without NEON support. These processors are not supported!", new Object[0]);
                    a = g.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
                } else if (p4.b() < 21) {
                    e.b(f.class, "Device is running an unsupported Android version!", new Object[0]);
                    a = g.UNSUPPORTED_ANDROID_VERSION;
                } else if (p4VarC.g()) {
                    a = g.RECOGNIZER_SUPPORTED;
                } else {
                    e.b(f.class, "Device does not have a camera", new Object[0]);
                    a = g.NO_CAMERA;
                }
            } catch (Throwable th) {
                e.c(f.class, th, "Unable to load native library. Native recognizer will not be supported!", new Object[0]);
                a = g.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
            }
        }
        return a;
    }
}
