package dg0;

import android.hardware.Camera;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class o3 {
    public static final List b = Arrays.asList("continuous-picture", "macro", ComposeSessionReplayConstants.CSS.AUTO);
    public static final List c = Arrays.asList("continuous-picture", ComposeSessionReplayConstants.CSS.AUTO, "macro");
    public static final List d;
    public static final List e;
    public final Camera.Parameters a;

    static {
        Arrays.asList("macro", ComposeSessionReplayConstants.CSS.AUTO);
        d = Arrays.asList("macro", ComposeSessionReplayConstants.CSS.AUTO);
        e = Collections.singletonList(ComposeSessionReplayConstants.CSS.AUTO);
    }

    public o3(Camera camera) {
        this.a = camera.getParameters();
    }

    public final void a() {
        List<String> supportedWhiteBalance = this.a.getSupportedWhiteBalance();
        if (supportedWhiteBalance == null || !supportedWhiteBalance.contains(ComposeSessionReplayConstants.CSS.AUTO)) {
            com.microblink.blinkcard.util.b.l(this, "Automatic white balance not supported!!!", new Object[0]);
        } else {
            this.a.setWhiteBalance(ComposeSessionReplayConstants.CSS.AUTO);
            com.microblink.blinkcard.util.b.k(this, "Activated automatic white balance correction", new Object[0]);
        }
    }

    public final void b() {
        this.a.setPictureFormat(256);
        this.a.setJpegQuality(100);
        List<Camera.Size> supportedPictureSizes = this.a.getSupportedPictureSizes();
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
        this.a.setPictureSize(size.width, size.height);
    }

    public final void c() {
        this.a.setPreviewFpsRange(30000, 30000);
    }

    public final void d() {
        this.a.setRecordingHint(true);
        this.a.setPictureSize(3264, 2448);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public final o3 e(float f) {
        float f2 = 1.0f;
        if (f > 1.0f) {
            f = f2;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                f = f2;
            }
        }
        this.a.setZoom(Math.round(f * this.a.getMaxZoom()));
        return this;
    }

    public final String f(List list) {
        List<String> supportedFocusModes = this.a.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            return "noSupport";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (supportedFocusModes.contains(str)) {
                this.a.setFocusMode(str);
                return str;
            }
        }
        return "noSupport";
    }

    public final void g() {
        if (this.a.isVideoStabilizationSupported()) {
            com.microblink.blinkcard.util.b.g(this, "Enabling video stabilization", new Object[0]);
            this.a.setVideoStabilization(true);
        }
    }

    public final boolean h(boolean z) {
        if (z) {
            this.a.setFlashMode("torch");
            return true;
        }
        List<String> supportedFlashModes = this.a.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains("off")) {
            com.microblink.blinkcard.util.b.b(this, "Flash mode OFF not supported!!!!", new Object[0]);
            return false;
        }
        this.a.setFlashMode("off");
        return true;
    }

    public final String toString() {
        return this.a.flatten();
    }
}
