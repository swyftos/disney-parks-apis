package com.unity3d.player;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: com.unity3d.player.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0256s extends CameraCaptureSession.StateCallback {
    final /* synthetic */ C0264w a;

    C0256s(C0264w c0264w) {
        this.a = c0264w;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        AbstractC0270z.Log(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        StringBuilder sb;
        AbstractC0270z.Log(4, "Camera2: CaptureSession is configured.");
        C0264w c0264w = this.a;
        if (c0264w.b == null) {
            return;
        }
        synchronized (c0264w.s) {
            C0264w c0264w2 = this.a;
            c0264w2.r = cameraCaptureSession;
            try {
                c0264w2.q = c0264w2.b.createCaptureRequest(1);
                C0264w c0264w3 = this.a;
                c0264w3.q.addTarget(c0264w3.v);
                C0264w c0264w4 = this.a;
                c0264w4.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c0264w4.n);
                this.a.g();
            } catch (CameraAccessException e) {
                sb = new StringBuilder("Camera2: CameraAccessException ");
                sb.append(e);
                AbstractC0270z.Log(6, sb.toString());
            } catch (IllegalStateException e2) {
                sb = new StringBuilder("Camera2: IllegalStateException ");
                sb.append(e2);
                AbstractC0270z.Log(6, sb.toString());
            }
        }
    }
}
