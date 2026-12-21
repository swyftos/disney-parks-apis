package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IIlIIllIll {
    public static CaptureRequest.Key IlIllIlIIl(String str, Class cls) {
        if (lIIIlIlIlI.llIIlIlIIl(cls)) {
            throw new IllegalArgumentException("Including a type variable in a type reference is not allowed");
        }
        cls.hashCode();
        if (!lllIllIIll.llIIlIlIIl()) {
            return null;
        }
        try {
            return (CaptureRequest.Key) lIlIIlllII.llIIlIlIIl(new Object[]{str, cls, 1});
        } catch (Exception e) {
            Log.e(IIlIIllIll.class, e, "Failed to create Camera Key", new Object[0]);
            return null;
        }
    }

    public static CameraCharacteristics.Key llIIlIlIIl(String str, Class cls) {
        if (lIIIlIlIlI.llIIlIlIIl(cls)) {
            throw new IllegalArgumentException("Including a type variable in a type reference is not allowed");
        }
        cls.hashCode();
        if (!lllIllIIll.llIIlIlIIl()) {
            return null;
        }
        try {
            return (CameraCharacteristics.Key) lIlIIlllII.llIIlIlIIl(new Object[]{str, cls, 0});
        } catch (Exception e) {
            Log.e(IIlIIllIll.class, e, "Fail to create Camera Key.", new Object[0]);
            return null;
        }
    }
}
