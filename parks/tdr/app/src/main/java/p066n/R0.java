package p066n;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import p062m0.h;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.w0;

/* JADX INFO: compiled from: CaptureCallbackAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class R0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1447h f18540a;

    R0(AbstractC1447h abstractC1447h) {
        if (abstractC1447h == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f18540a = abstractC1447h;
    }

    private int a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof w0) && (num = (Integer) ((w0) captureRequest.getTag()).d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        w0 w0VarB;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            h.b(tag instanceof w0, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            w0VarB = (w0) tag;
        } else {
            w0VarB = w0.b();
        }
        this.f18540a.b(a(captureRequest), new C1230f(w0VarB, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f18540a.c(a(captureRequest), new C1449j(C1449j.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j5, long j6) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j5, j6);
        this.f18540a.e(a(captureRequest));
    }
}
