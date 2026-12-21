package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIllIIlI {
    public static final List IllIIIIllI;
    public static final List llIIIlllll;
    public final Camera.Parameters llIIlIlIIl;
    public static final List IlIllIlIIl = Arrays.asList("continuous-picture", "macro", "auto");
    public static final List IllIIIllII = Arrays.asList("continuous-picture", "auto", "macro");

    static {
        Arrays.asList("macro", "auto");
        llIIIlllll = Arrays.asList("macro", "auto");
        IllIIIIllI = Collections.singletonList("auto");
    }

    public lIlIllIIlI(Camera camera) {
        this.llIIlIlIIl = camera.getParameters();
    }

    public final void IlIllIlIIl() {
        List<String> supportedWhiteBalance = this.llIIlIlIIl.getSupportedWhiteBalance();
        if (supportedWhiteBalance == null || !supportedWhiteBalance.contains("auto")) {
            Log.w(this, "Automatic white balance not supported!!!", new Object[0]);
        } else {
            this.llIIlIlIIl.setWhiteBalance("auto");
            Log.v(this, "Activated automatic white balance correction", new Object[0]);
        }
    }

    public final void IllIIIIllI() {
        this.llIIlIlIIl.setPictureFormat(256);
        this.llIIlIlIIl.setJpegQuality(100);
        List<Camera.Size> supportedPictureSizes = this.llIIlIlIIl.getSupportedPictureSizes();
        if (supportedPictureSizes.isEmpty()) {
            return;
        }
        Camera.Size size = supportedPictureSizes.get(0);
        int i = size.height * size.width;
        for (Camera.Size size2 : supportedPictureSizes) {
            int i2 = size2.height * size2.width;
            if (i2 > i) {
                size = size2;
                i = i2;
            }
        }
        this.llIIlIlIIl.setPictureSize(size.width, size.height);
    }

    public final void IllIIIllII() {
        this.llIIlIlIIl.setPreviewFpsRange(30000, 30000);
    }

    public final void llIIIlllll() {
        this.llIIlIlIIl.setRecordingHint(true);
        this.llIIlIlIIl.setPictureSize(3264, 2448);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public final lIlIllIIlI llIIlIlIIl(float f) {
        float f2 = 1.0f;
        if (f > 1.0f) {
            f = f2;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                f = f2;
            }
        }
        this.llIIlIlIIl.setZoom(Math.round(f * this.llIIlIlIIl.getMaxZoom()));
        return this;
    }

    public final String toString() {
        return this.llIIlIlIIl.flatten();
    }

    public final void llIIlIlIIl() {
        if (this.llIIlIlIIl.isVideoStabilizationSupported()) {
            Log.i(this, "Enabling video stabilization", new Object[0]);
            this.llIIlIlIIl.setVideoStabilization(true);
        }
    }

    public final boolean llIIlIlIIl(boolean z) {
        if (z) {
            this.llIIlIlIIl.setFlashMode("torch");
            return true;
        }
        List<String> supportedFlashModes = this.llIIlIlIIl.getSupportedFlashModes();
        if (supportedFlashModes != null && supportedFlashModes.contains("off")) {
            this.llIIlIlIIl.setFlashMode("off");
            return true;
        }
        Log.e(this, "Flash mode OFF not supported!!!!", new Object[0]);
        return false;
    }

    public final String llIIlIlIIl(List list) {
        List<String> supportedFocusModes = this.llIIlIlIIl.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            return "noSupport";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (supportedFocusModes.contains(str)) {
                this.llIIlIlIIl.setFocusMode(str);
                return str;
            }
        }
        return "noSupport";
    }
}
