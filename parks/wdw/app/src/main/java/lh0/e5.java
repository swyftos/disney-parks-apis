package lh0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;

/* JADX INFO: loaded from: classes3.dex */
public final class e5 extends d3 {
    public e5(Camera camera) {
        super(camera);
    }

    @Override // lh0.d3
    public final double a(Camera.Size size, double d, long j, CameraType cameraType) {
        if (f(size, cameraType)) {
            return Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1200.0d;
        }
        return Double.POSITIVE_INFINITY;
    }

    @Override // lh0.d3
    public final Camera.Size b(int i, int i2, CameraType cameraType) {
        if (this.b == null) {
            return null;
        }
        com.microblink.blinkcard.util.b.k(this, "surface size is: {}x{}", Integer.valueOf(i), Integer.valueOf(i2));
        Camera.Size sizeC = c(cameraType);
        if (sizeC != null) {
            return sizeC;
        }
        if (c2.a == 1) {
            i2 = i;
            i = i2;
        }
        return d(this.b, ((double) i) / ((double) i2), 2073600L, cameraType);
    }

    @Override // lh0.d3
    public final void e() {
        com.microblink.blinkcard.util.b.g(this, "Using HQ strategy", new Object[0]);
    }

    public final String toString() {
        return "HQ camera strategy!";
    }
}
