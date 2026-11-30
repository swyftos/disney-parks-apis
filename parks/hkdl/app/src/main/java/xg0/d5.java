package xg0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d5 extends c3 {
    public d5(Camera camera) {
        super(camera);
    }

    @Override // xg0.c3
    public final double a(Camera.Size size, double d, long j, CameraType cameraType) {
        if (f(size, cameraType)) {
            return Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1200.0d;
        }
        return Double.POSITIVE_INFINITY;
    }

    @Override // xg0.c3
    public final Camera.Size b(int i, int i2, CameraType cameraType) {
        if (this.b == null) {
            return null;
        }
        zg0.e.k(this, "surface size is: {}x{}", Integer.valueOf(i), Integer.valueOf(i2));
        Camera.Size sizeC = c(cameraType);
        if (sizeC != null) {
            return sizeC;
        }
        if (b2.a == 1) {
            i2 = i;
            i = i2;
        }
        return d(this.b, ((double) i) / ((double) i2), 2073600L, cameraType);
    }

    @Override // xg0.c3
    public final void e() {
        zg0.e.g(this, "Using HQ strategy", new Object[0]);
    }

    public final String toString() {
        return "HQ camera strategy!";
    }
}
