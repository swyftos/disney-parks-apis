package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.microblink.blinkcard.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIIllI {
    public int IllIIIllII;
    public AtomicBoolean llIIIlllll;
    public boolean llIIlIlIIl = false;
    public boolean IlIllIlIIl = false;

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final void llIIlIlIIl(CameraCharacteristics cameraCharacteristics, llIIllllIl lliillllil) {
        boolean z;
        Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
        boolean zLlIIlIlIIl = true;
        if (f != null) {
            Log.v(this, "Minimum focus distance: {}", f);
            if (f.floatValue() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        Log.i(this, "Camera has fixed lens: {}", Boolean.valueOf(z));
        this.llIIlIlIIl = !z;
        if (lllIllIIll.llIIlIlIIl()) {
            try {
                Boolean bool = (Boolean) cameraCharacteristics.get(lIllIIlllI.llIIlIlIIl);
                if (bool != null) {
                    if (bool.booleanValue()) {
                        lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
                        if (llllliiiliIlIllIlIIl != null) {
                            zLlIIlIlIIl = true ^ lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.lllIlIlIIl);
                        }
                        if (zLlIIlIlIIl) {
                            Log.i(this, "Samsung Phase AF is supported, but buggy on this device. Will not enabled it!", new Object[0]);
                            bool = Boolean.FALSE;
                        }
                    }
                    this.IlIllIlIIl = bool.booleanValue();
                }
            } catch (IllegalArgumentException unused) {
                Log.i(this, "Unable to query device for PAF availability", new Object[0]);
                this.IlIllIlIIl = false;
            }
            Log.i(this, "Samsung Phase AF supported: {}", Boolean.valueOf(this.IlIllIlIIl));
        }
    }

    public final void llIIlIlIIl(CaptureRequest.Builder builder) {
        if (this.llIIlIlIIl) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
        } else {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 0);
        }
        if (this.IlIllIlIIl) {
            Log.d(this, "Activating Samsung Phase AF", new Object[0]);
            builder.set(IIlIIIIllI.llIIlIlIIl, 1);
        }
    }
}
