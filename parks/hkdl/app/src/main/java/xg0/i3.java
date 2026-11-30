package xg0;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i3 extends p5 {
    public final /* synthetic */ j0 a;

    public i3(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        j0 j0Var = this.a;
        j0Var.n = null;
        j0Var.A.c();
        j0 j0Var2 = this.a;
        j0Var2.z = false;
        j0Var2.v = false;
        j0Var2.k.d(new RuntimeException("Failed to configure camera capture session"));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        j0 j0Var = this.a;
        if (j0Var.x) {
            return;
        }
        j0Var.n = cameraCaptureSession;
        j0Var.z = false;
        j0Var.v = true;
        j0Var.t();
    }
}
