package com.unity3d.player;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: com.unity3d.player.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0086s extends CameraCaptureSession.StateCallback {
    final /* synthetic */ C0094w a;

    C0086s(C0094w c0094w) {
        this.a = c0094w;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        AbstractC0100z.Log(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        StringBuilder sb;
        C0094w c0094w = this.a;
        if (c0094w.b == null) {
            return;
        }
        synchronized (c0094w.s) {
            C0094w c0094w2 = this.a;
            c0094w2.r = cameraCaptureSession;
            try {
                try {
                    c0094w2.q = c0094w2.b.createCaptureRequest(1);
                    C0094w c0094w3 = this.a;
                    c0094w3.q.addTarget(c0094w3.v);
                    C0094w c0094w4 = this.a;
                    c0094w4.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c0094w4.n);
                    this.a.g();
                } catch (CameraAccessException e) {
                    e = e;
                    sb = new StringBuilder("Camera2: CameraAccessException ");
                    sb.append(e);
                    AbstractC0100z.Log(6, sb.toString());
                }
            } catch (IllegalStateException e2) {
                e = e2;
                sb = new StringBuilder("Camera2: IllegalStateException ");
                sb.append(e);
                AbstractC0100z.Log(6, sb.toString());
            }
        }
    }
}
