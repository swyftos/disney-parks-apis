package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class IllIllIllI {
    public static boolean IlIllIlIIl;
    public static int llIIlIlIIl;

    public static void llIIlIlIIl(Camera camera, int i, int i2, boolean z) {
        if (camera != null) {
            if (IlIllIlIIl) {
                camera.setDisplayOrientation(z ? (((i2 - 270) + i) + 360) % 360 : (((i2 - 90) + i) + 360) % 360);
            } else {
                Log.w(IllIllIllI.class, "Set DisplayOrientationMethod not supported.", new Object[0]);
            }
        }
    }
}
