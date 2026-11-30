package dg0;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q5 extends CameraCaptureSession.StateCallback {
    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(CameraCaptureSession cameraCaptureSession) {
        super.onActive(cameraCaptureSession);
        com.microblink.blinkcard.util.b.a(j0.class, "Session is now active", new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        super.onClosed(cameraCaptureSession);
        com.microblink.blinkcard.util.b.a(j0.class, "Session is now closed", new Object[0]);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(CameraCaptureSession cameraCaptureSession) {
        super.onReady(cameraCaptureSession);
        com.microblink.blinkcard.util.b.a(j0.class, "Session is now ready", new Object[0]);
    }
}
