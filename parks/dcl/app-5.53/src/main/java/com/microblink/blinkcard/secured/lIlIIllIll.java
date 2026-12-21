package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIlIIllIll {
    public static Error IlIllIlIIl = null;
    public static boolean llIIlIlIIl = false;

    public static boolean IlIllIlIIl() {
        if (!llIIlIlIIl) {
            try {
                if (!MicroblinkDeviceManager.IllIIIllII) {
                    throw new UnsatisfiedLinkError("Incompatible CPU!");
                }
                String str = IllIIlIIII.llIIlIlIIl[0];
                Log.d(lIlIIllIll.class, "Loading lib{}.so", str);
                System.loadLibrary(str);
                llIIlIlIIl = true;
            } catch (Error e) {
                llIIlIlIIl = false;
                Log.e(lIlIIllIll.class, e, "error loading native library", new Object[0]);
                IlIllIlIIl = e;
            }
        }
        return llIIlIlIIl;
    }

    public static void llIIlIlIIl() {
        if (IlIllIlIIl()) {
            return;
        }
        Error error = IlIllIlIIl;
        if (error == null) {
            throw new RuntimeException("Native library is not loaded");
        }
        throw error;
    }
}
