package dg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c2 {
    public static int a;
    public static boolean b;

    public static void a(Camera camera, int i, int i2, boolean z) {
        if (camera != null) {
            if (b) {
                camera.setDisplayOrientation(z ? (((i2 - 270) + i) + 360) % 360 : (((i2 - 90) + i) + 360) % 360);
            } else {
                com.microblink.blinkcard.util.b.l(c2.class, "Set DisplayOrientationMethod not supported.", new Object[0]);
            }
        }
    }
}
