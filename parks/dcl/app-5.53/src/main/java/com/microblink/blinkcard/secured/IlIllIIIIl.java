package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIllIIIIl extends lIIlllIIlI {
    public final VideoResolutionPreset IllIIIIllI;

    public IlIllIIIIl(Camera camera, VideoResolutionPreset videoResolutionPreset) {
        super(camera);
        this.IllIIIIllI = videoResolutionPreset;
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final void llIIlIlIIl() {
        Log.i(this, "Using VideoPreset strategy with preset: {}", this.IllIIIIllI);
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final double llIIlIlIIl(Camera.Size size, double d, long j, CameraType cameraType) {
        if (!llIIlIlIIl(size, cameraType)) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs((((double) size.width) / ((double) size.height)) - d) * 1100.0d) + (Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1200.0d);
    }

    @Override // com.microblink.blinkcard.secured.lIIlllIIlI
    public final Camera.Size llIIlIlIIl(int i, int i2, CameraType cameraType) {
        Camera.Size sizeLlIIlIlIIl;
        Camera.Size size = null;
        if (this.IlIllIlIIl == null) {
            return null;
        }
        Log.v(this, "surface size is: {}x{}", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.IllIIIIllI == VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT && (sizeLlIIlIlIIl = llIIlIlIIl(cameraType)) != null) {
            return sizeLlIIlIlIIl;
        }
        VideoResolutionPreset videoResolutionPreset = this.IllIIIIllI;
        if (videoResolutionPreset != VideoResolutionPreset.VIDEO_RESOLUTION_MAX_AVAILABLE) {
            long jRound = Math.round(((double) videoResolutionPreset.getIdealHeight()) * 1.7777777777777777d);
            Log.i(this, "Ideal camera resolution is {}x{}", Long.valueOf(jRound), Integer.valueOf(this.IllIIIIllI.getIdealHeight()));
            return llIIlIlIIl(this.IlIllIlIIl, 1.7777777777777777d, ((long) this.IllIIIIllI.getIdealHeight()) * jRound, cameraType);
        }
        long j = 0;
        for (Camera.Size size2 : this.IlIllIlIIl) {
            int i3 = size2.width;
            if (i3 % 4 == 0) {
                long j2 = ((long) i3) * ((long) size2.height);
                if (j2 > j) {
                    size = size2;
                    j = j2;
                }
            }
        }
        return size;
    }
}
