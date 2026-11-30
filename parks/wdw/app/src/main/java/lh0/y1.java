package lh0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 extends d3 {
    public y1(Camera camera) {
        super(camera);
    }

    @Override // lh0.d3
    public final double a(Camera.Size size, double d, long j, CameraType cameraType) {
        if (!f(size, cameraType)) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1000.0d) + (Math.abs((((double) size.width) / ((double) size.height)) - d) * 2000.0d);
    }

    @Override // lh0.d3
    public final Camera.Size b(int i, int i2, CameraType cameraType) {
        if (this.b == null) {
            return null;
        }
        Camera.Size sizeC = c(cameraType);
        if (sizeC != null) {
            return sizeC;
        }
        if (c2.a == 1) {
            i2 = i;
            i = i2;
        }
        return d(this.b, ((double) i) / ((double) i2), 384000L, cameraType);
    }

    @Override // lh0.d3
    public final void e() {
        com.microblink.blinkcard.util.b.g(this, "Using LQ strategy", new Object[0]);
    }

    public final String toString() {
        return "LQ camera strategy";
    }
}
