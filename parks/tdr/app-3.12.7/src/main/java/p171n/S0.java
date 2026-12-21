package p171n;

import android.hardware.camera2.CameraCaptureSession;
import p300x.AbstractC5660h;

/* JADX INFO: compiled from: CaptureCallbackContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class S0 extends AbstractC5660h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f48312a;

    private S0(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f48312a = captureCallback;
    }

    static S0 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new S0(captureCallback);
    }

    CameraCaptureSession.CaptureCallback g() {
        return this.f48312a;
    }
}
