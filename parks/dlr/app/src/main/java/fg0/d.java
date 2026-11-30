package fg0;

import android.content.Context;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.CameraType;
import dg0.l3;
import dg0.q4;
import dg0.u5;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    private static e a;

    public static boolean a(CameraType cameraType, Context context) {
        return u5.c(cameraType, context.getApplicationContext());
    }

    public static e b(Context context) {
        if (a == null) {
            try {
                l3.b();
                if (q4.e == null) {
                    q4.e = new q4(context.getApplicationContext());
                }
                q4 q4VarC = q4.c();
                if (!MicroblinkDeviceManager.c) {
                    com.microblink.blinkcard.util.b.b(d.class, "Device has ARMv7 processor without NEON support. These processors are not supported!", new Object[0]);
                    a = e.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
                } else if (q4.b() < 21) {
                    com.microblink.blinkcard.util.b.b(d.class, "Device is running an unsupported Android version!", new Object[0]);
                    a = e.UNSUPPORTED_ANDROID_VERSION;
                } else if (q4VarC.g()) {
                    a = e.RECOGNIZER_SUPPORTED;
                } else {
                    com.microblink.blinkcard.util.b.b(d.class, "Device does not have a camera", new Object[0]);
                    a = e.NO_CAMERA;
                }
            } catch (Throwable th) {
                com.microblink.blinkcard.util.b.c(d.class, th, "Unable to load native library. Native recognizer will not be supported!", new Object[0]);
                a = e.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
            }
        }
        return a;
    }
}
