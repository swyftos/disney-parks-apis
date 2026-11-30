package com.unity3d.player;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: com.unity3d.player.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1550s extends CameraCaptureSession.StateCallback {
    final /* synthetic */ C1558w a;

    C1550s(C1558w c1558w) {
        this.a = c1558w;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        AbstractC1564z.Log(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        StringBuilder sb;
        AbstractC1564z.Log(4, "Camera2: CaptureSession is configured.");
        C1558w c1558w = this.a;
        if (c1558w.b == null) {
            return;
        }
        synchronized (c1558w.s) {
            C1558w c1558w2 = this.a;
            c1558w2.r = cameraCaptureSession;
            try {
                c1558w2.q = c1558w2.b.createCaptureRequest(1);
                C1558w c1558w3 = this.a;
                c1558w3.q.addTarget(c1558w3.v);
                C1558w c1558w4 = this.a;
                c1558w4.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c1558w4.n);
                this.a.g();
            } catch (CameraAccessException e) {
                sb = new StringBuilder("Camera2: CameraAccessException ");
                sb.append(e);
                AbstractC1564z.Log(6, sb.toString());
            } catch (IllegalStateException e2) {
                sb = new StringBuilder("Camera2: IllegalStateException ");
                sb.append(e2);
                AbstractC1564z.Log(6, sb.toString());
            }
        }
    }
}
