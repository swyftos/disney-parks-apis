package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIlllIIIl extends lIIlllIIlI {
    public llIlllIIIl(Camera camera) {
        super(camera);
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final void llIIlIlIIl() {
        Log.i(this, "Using HQ strategy", new Object[0]);
    }

    public final String toString() {
        return "HQ camera strategy!";
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final double llIIlIlIIl(Camera.Size size, double d, long j, CameraType cameraType) {
        if (llIIlIlIIl(size, cameraType)) {
            return Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1200.0d;
        }
        return Double.POSITIVE_INFINITY;
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final Camera.Size llIIlIlIIl(int i, int i2, CameraType cameraType) {
        if (this.IlIllIlIIl == null) {
            return null;
        }
        Log.v(this, "surface size is: {}x{}", Integer.valueOf(i), Integer.valueOf(i2));
        Camera.Size sizeLlIIlIlIIl = llIIlIlIIl(cameraType);
        if (sizeLlIIlIlIIl != null) {
            return sizeLlIIlIlIIl;
        }
        if (IllIllIllI.llIIlIlIIl == 1) {
            i2 = i;
            i = i2;
        }
        return llIIlIlIIl(this.IlIllIlIIl, ((double) i) / ((double) i2), 2073600L, cameraType);
    }
}
