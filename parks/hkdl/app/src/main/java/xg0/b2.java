package xg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class b2 {
    public static int a;
    public static boolean b;

    public static void a(Camera camera, int i, int i2, boolean z) {
        if (camera != null) {
            if (b) {
                camera.setDisplayOrientation(z ? (((i2 - 270) + i) + 360) % 360 : (((i2 - 90) + i) + 360) % 360);
            } else {
                zg0.e.l(b2.class, "Set DisplayOrientationMethod not supported.", new Object[0]);
            }
        }
    }
}
