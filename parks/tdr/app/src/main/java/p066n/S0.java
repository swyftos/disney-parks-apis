package p066n;

import android.hardware.camera2.CameraCaptureSession;
import p112x.AbstractC1447h;

/* JADX INFO: compiled from: CaptureCallbackContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class S0 extends AbstractC1447h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f18564a;

    private S0(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f18564a = captureCallback;
    }

    static S0 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new S0(captureCallback);
    }

    CameraCaptureSession.CaptureCallback g() {
        return this.f18564a;
    }
}
