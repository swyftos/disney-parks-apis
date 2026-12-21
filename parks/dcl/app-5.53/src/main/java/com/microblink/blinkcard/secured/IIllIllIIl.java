package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIllIllIIl {
    public boolean llIIlIlIIl = false;
    public boolean IlIllIlIIl = false;

    public final void llIIlIlIIl(CameraCharacteristics cameraCharacteristics) {
        if (lllIllIIll.llIIlIlIIl()) {
            try {
                int[] iArr = (int[]) cameraCharacteristics.get(lIllIIlllI.IlIllIlIIl);
                if (iArr != null) {
                    for (int i : iArr) {
                        if (i == 0) {
                            this.llIIlIlIIl = true;
                            break;
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
                Log.i(this, "Unable to query device for OIS operation mode availability", new Object[0]);
                this.llIIlIlIIl = false;
            }
            Log.i(this, "Samsung optical image stabilisation picture mode supported: {}", Boolean.valueOf(this.llIIlIlIIl));
        }
        int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                if (i2 == 1) {
                    this.IlIllIlIIl = true;
                    break;
                }
            }
        }
        Log.i(this, "Optical image stabilisation supported: {}", Boolean.valueOf(this.IlIllIlIIl));
    }

    public final void llIIlIlIIl(CaptureRequest.Builder builder) {
        if (this.IlIllIlIIl) {
            Log.d(this, "Activating optical image stabilisation", new Object[0]);
            builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            if (this.llIIlIlIIl) {
                Log.d(this, "Activating Samsung picture mode for optical image stabilisation", new Object[0]);
                builder.set(IIlIIIIllI.IlIllIlIIl, 0);
            }
        }
    }
}
