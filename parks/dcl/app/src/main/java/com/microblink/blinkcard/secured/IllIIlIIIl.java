package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IllIIlIIIl extends lIIlllIIlI {
    public IllIIlIIIl(Camera camera) {
        super(camera);
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final void llIIlIlIIl() {
        Log.i(this, "Using LQ strategy", new Object[0]);
    }

    public final String toString() {
        return "LQ camera strategy";
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final double llIIlIlIIl(Camera.Size size, double d, long j, CameraType cameraType) {
        if (!llIIlIlIIl(size, cameraType)) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1000.0d) + (Math.abs((((double) size.width) / ((double) size.height)) - d) * 2000.0d);
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final Camera.Size llIIlIlIIl(int i, int i2, CameraType cameraType) {
        if (this.IlIllIlIIl == null) {
            return null;
        }
        Camera.Size sizeLlIIlIlIIl = llIIlIlIIl(cameraType);
        if (sizeLlIIlIlIIl != null) {
            return sizeLlIIlIlIIl;
        }
        if (IllIllIllI.llIIlIlIIl == 1) {
            i2 = i;
            i = i2;
        }
        return llIIlIlIIl(this.IlIllIlIIl, ((double) i) / ((double) i2), 384000L, cameraType);
    }
}
