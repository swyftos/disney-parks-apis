package dg0;

import android.hardware.Camera;
import com.microblink.blinkcard.hardware.camera.CameraType;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d3 {
    public final Camera a;
    public final List b;
    public int c = 0;
    public final int d;

    public d3(Camera camera) {
        this.d = 230400;
        if (camera == null) {
            com.microblink.blinkcard.util.b.b(this, "Camera cannot be null while initializing camera strategy", new Object[0]);
            throw new NullPointerException("Camera for CameraStragy cannot be null");
        }
        this.a = camera;
        this.d = 230400;
        List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
        this.b = supportedPreviewSizes;
        if (com.microblink.blinkcard.util.b.d().ordinal() >= com.microblink.blinkcard.util.b.a.LOG_VERBOSE.ordinal()) {
            if (supportedPreviewSizes == null) {
                com.microblink.blinkcard.util.b.a(this, "List of supported preview sizes is null!", new Object[0]);
                return;
            }
            for (Camera.Size size : supportedPreviewSizes) {
                com.microblink.blinkcard.util.b.a(this, "Camera supported preview size: {}x{}", Integer.valueOf(size.width), Integer.valueOf(size.height));
            }
        }
    }

    public abstract double a(Camera.Size size, double d, long j, CameraType cameraType);

    public abstract Camera.Size b(int i, int i2, CameraType cameraType);

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final Camera.Size c(CameraType cameraType) {
        w3 w3Var;
        if (cameraType == CameraType.CAMERA_FRONTFACE) {
            v5 v5VarA = q4.c().a();
            if (v5VarA == null) {
                w3Var = null;
            } else {
                w3Var = v5VarA.d;
            }
        } else {
            v5 v5VarA2 = q4.c().a();
            if (v5VarA2 == null) {
                w3Var = null;
            } else {
                w3Var = v5VarA2.c;
            }
        }
        if (w3Var != null && this.a != null) {
            Camera camera = this.a;
            Objects.requireNonNull(camera);
            Camera.Size size = new Camera.Size(camera, w3Var.a, w3Var.b);
            List list = this.b;
            if (list != null && list.contains(size)) {
                com.microblink.blinkcard.util.b.k(this, "Using device specific resolution {}x{}", Integer.valueOf(w3Var.a), Integer.valueOf(w3Var.b));
                return size;
            }
            com.microblink.blinkcard.util.b.l(this, "Device specific resolution {}x{} is not supported on Camera1 API. If possible, use Camera2 API.", Integer.valueOf(w3Var.a), Integer.valueOf(w3Var.b));
        }
        return null;
    }

    public final Camera.Size d(List list, double d, long j, CameraType cameraType) {
        Iterator it = list.iterator();
        Camera.Size size = null;
        double d2 = Double.POSITIVE_INFINITY;
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            if (size2.width % 4 == 0) {
                double dA = a(size2, d, j, cameraType);
                if (dA < d2) {
                    size = size2;
                    d2 = dA;
                }
                com.microblink.blinkcard.util.b.k(this, "Compatibility for preview size {}x{} is {}", Integer.valueOf(size2.width), Integer.valueOf(size2.height), Double.valueOf(dA));
            }
        }
        return size;
    }

    public abstract void e();

    public final boolean f(Camera.Size size, CameraType cameraType) {
        Camera.Size sizeC = c(cameraType);
        boolean z = size.height * size.width >= this.d;
        boolean z2 = sizeC != null && sizeC.equals(size);
        if (com.microblink.blinkcard.util.b.d().ordinal() >= com.microblink.blinkcard.util.b.a.LOG_VERBOSE.ordinal()) {
            com.microblink.blinkcard.util.b.k(this, "Resolution {}x{}: resolution high enough: {}, resolution specific for device: {}", Integer.valueOf(size.width), Integer.valueOf(size.height), Boolean.valueOf(z), Boolean.valueOf(z2));
        }
        return z || z2;
    }
}
