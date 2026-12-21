package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIIlllIIlI {
    public final List IlIllIlIIl;
    public int IllIIIllII = 0;
    public final int llIIIlllll;
    public final Camera llIIlIlIIl;

    public lIIlllIIlI(Camera camera) {
        this.llIIIlllll = 230400;
        if (camera == null) {
            Log.e(this, "Camera cannot be null while initializing camera strategy", new Object[0]);
            throw new NullPointerException("Camera for CameraStragy cannot be null");
        }
        this.llIIlIlIIl = camera;
        this.llIIIlllll = 230400;
        List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
        this.IlIllIlIIl = supportedPreviewSizes;
        if (Log.getCurrentLogLevel().ordinal() >= Log.LogLevel.LOG_VERBOSE.ordinal()) {
            if (supportedPreviewSizes == null) {
                Log.d(this, "List of supported preview sizes is null!", new Object[0]);
                return;
            }
            for (Camera.Size size : supportedPreviewSizes) {
                Log.d(this, "Camera supported preview size: {}x{}", Integer.valueOf(size.width), Integer.valueOf(size.height));
            }
        }
    }

    public abstract double llIIlIlIIl(Camera.Size size, double d, long j, CameraType cameraType);

    public abstract Camera.Size llIIlIlIIl(int i, int i2, CameraType cameraType);

    public abstract void llIIlIlIIl();

    public final boolean llIIlIlIIl(Camera.Size size, CameraType cameraType) {
        Camera.Size sizeLlIIlIlIIl = llIIlIlIIl(cameraType);
        boolean z = size.height * size.width >= this.llIIIlllll;
        boolean z2 = sizeLlIIlIlIIl != null && sizeLlIIlIlIIl.equals(size);
        if (Log.getCurrentLogLevel().ordinal() >= Log.LogLevel.LOG_VERBOSE.ordinal()) {
            Log.v(this, "Resolution {}x{}: resolution high enough: {}, resolution specific for device: {}", Integer.valueOf(size.width), Integer.valueOf(size.height), Boolean.valueOf(z), Boolean.valueOf(z2));
        }
        return z || z2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final Camera.Size llIIlIlIIl(CameraType cameraType) {
        lIllIlIlIl lillililil;
        if (cameraType == CameraType.CAMERA_FRONTFACE) {
            lllllIIIlI llllliiiliIlIllIlIIl = llIIllllIl.IllIIIllII().IlIllIlIIl();
            if (llllliiiliIlIllIlIIl == null) {
                lillililil = null;
            } else {
                lillililil = llllliiiliIlIllIlIIl.llIIIlllll;
            }
        } else {
            lllllIIIlI llllliiiliIlIllIlIIl2 = llIIllllIl.IllIIIllII().IlIllIlIIl();
            if (llllliiiliIlIllIlIIl2 == null) {
                lillililil = null;
            } else {
                lillililil = llllliiiliIlIllIlIIl2.IllIIIllII;
            }
        }
        if (lillililil != null && this.llIIlIlIIl != null) {
            Camera camera = this.llIIlIlIIl;
            Objects.requireNonNull(camera);
            Camera.Size size = new Camera.Size(camera, lillililil.llIIlIlIIl, lillililil.IlIllIlIIl);
            List list = this.IlIllIlIIl;
            if (list != null && list.contains(size)) {
                Log.v(this, "Using device specific resolution {}x{}", Integer.valueOf(lillililil.llIIlIlIIl), Integer.valueOf(lillililil.IlIllIlIIl));
                return size;
            }
            Log.w(this, "Device specific resolution {}x{} is not supported on Camera1 API. If possible, use Camera2 API.", Integer.valueOf(lillililil.llIIlIlIIl), Integer.valueOf(lillililil.IlIllIlIIl));
        }
        return null;
    }

    public final Camera.Size llIIlIlIIl(List list, double d, long j, CameraType cameraType) {
        Iterator it = list.iterator();
        Camera.Size size = null;
        double d2 = Double.POSITIVE_INFINITY;
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            if (size2.width % 4 == 0) {
                double dLlIIlIlIIl = llIIlIlIIl(size2, d, j, cameraType);
                if (dLlIIlIlIIl < d2) {
                    size = size2;
                    d2 = dLlIIlIlIIl;
                }
                Log.v(this, "Compatibility for preview size {}x{} is {}", Integer.valueOf(size2.width), Integer.valueOf(size2.height), Double.valueOf(dLlIIlIlIIl));
            }
        }
        return size;
    }
}
