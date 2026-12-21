package com.microblink.blinkcard.util;

import android.content.Context;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.secured.llllIllllI;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RecognizerCompatibility {
    private static RecognizerCompatibilityStatus llIIlIlIIl;

    public static boolean cameraHasAutofocus(CameraType cameraType, Context context) {
        return llllIllllI.llIIlIlIIl(cameraType, context.getApplicationContext());
    }

    public static RecognizerCompatibilityStatus getRecognizerCompatibilityStatus(Context context) {
        if (llIIlIlIIl == null) {
            try {
                lIlIIllIll.llIIlIlIIl();
                if (llIIllllIl.IllIIIIllI == null) {
                    llIIllllIl.IllIIIIllI = new llIIllllIl(context.getApplicationContext());
                }
                llIIllllIl lliillllilIllIIIllII = llIIllllIl.IllIIIllII();
                if (!MicroblinkDeviceManager.IllIIIllII) {
                    Log.e(RecognizerCompatibility.class, "Device has ARMv7 processor without NEON support. These processors are not supported!", new Object[0]);
                    llIIlIlIIl = RecognizerCompatibilityStatus.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
                } else if (llIIllllIl.IllIIIIllI() < 21) {
                    Log.e(RecognizerCompatibility.class, "Device is running an unsupported Android version!", new Object[0]);
                    llIIlIlIIl = RecognizerCompatibilityStatus.UNSUPPORTED_ANDROID_VERSION;
                } else if (lliillllilIllIIIllII.llIIlIlIIl()) {
                    llIIlIlIIl = RecognizerCompatibilityStatus.RECOGNIZER_SUPPORTED;
                } else {
                    Log.e(RecognizerCompatibility.class, "Device does not have a camera", new Object[0]);
                    llIIlIlIIl = RecognizerCompatibilityStatus.NO_CAMERA;
                }
            } catch (Throwable th) {
                Log.e(RecognizerCompatibility.class, th, "Unable to load native library. Native recognizer will not be supported!", new Object[0]);
                llIIlIlIIl = RecognizerCompatibilityStatus.PROCESSOR_ARCHITECTURE_NOT_SUPPORTED;
            }
        }
        return llIIlIlIIl;
    }
}
