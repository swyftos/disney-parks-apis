package dg0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;

/* JADX INFO: loaded from: classes8.dex */
public final class p1 extends d3 {
    public final VideoResolutionPreset e;

    public p1(Camera camera, VideoResolutionPreset videoResolutionPreset) {
        super(camera);
        this.e = videoResolutionPreset;
    }

    @Override // dg0.d3
    public final double a(Camera.Size size, double d, long j, CameraType cameraType) {
        if (!f(size, cameraType)) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs((((double) size.width) / ((double) size.height)) - d) * 1100.0d) + (Math.abs(((((double) size.width) * ((double) size.height)) / j) - 1.0d) * 1200.0d);
    }

    @Override // dg0.d3
    public final Camera.Size b(int i, int i2, CameraType cameraType) {
        Camera.Size sizeC;
        Camera.Size size = null;
        if (this.b == null) {
            return null;
        }
        com.microblink.blinkcard.util.b.k(this, "surface size is: {}x{}", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.e == VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT && (sizeC = c(cameraType)) != null) {
            return sizeC;
        }
        VideoResolutionPreset videoResolutionPreset = this.e;
        if (videoResolutionPreset != VideoResolutionPreset.VIDEO_RESOLUTION_MAX_AVAILABLE) {
            long jRound = Math.round(((double) videoResolutionPreset.getIdealHeight()) * 1.7777777777777777d);
            com.microblink.blinkcard.util.b.g(this, "Ideal camera resolution is {}x{}", Long.valueOf(jRound), Integer.valueOf(this.e.getIdealHeight()));
            return d(this.b, 1.7777777777777777d, ((long) this.e.getIdealHeight()) * jRound, cameraType);
        }
        long j = 0;
        for (Camera.Size size2 : this.b) {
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

    @Override // dg0.d3
    public final void e() {
        com.microblink.blinkcard.util.b.g(this, "Using VideoPreset strategy with preset: {}", this.e);
    }
}
