package com.unity3d.player;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: renamed from: com.unity3d.player.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1552t extends CameraDevice.StateCallback {
    final /* synthetic */ C1558w a;

    C1552t(C1558w c1558w) {
        this.a = c1558w;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        AbstractC1564z.Log(4, "Camera2: CameraDevice closed.");
        C1558w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        AbstractC1564z.Log(5, "Camera2: CameraDevice disconnected.");
        this.a.a(cameraDevice);
        C1558w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        AbstractC1564z.Log(6, "Camera2: Error opeining CameraDevice " + i);
        this.a.a(cameraDevice);
        C1558w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.a.b = cameraDevice;
        AbstractC1564z.Log(4, "Camera2: CameraDevice opened.");
        C1558w.D.release();
    }
}
