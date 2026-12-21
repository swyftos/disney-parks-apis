package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
