package lh0;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends CameraDevice.StateCallback {
    public final /* synthetic */ g1 a;

    public a0(g1 g1Var) {
        this.a = g1Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        com.microblink.blinkcard.util.b.a(this.a, "Closing from disconnected " + this.a.hashCode(), new Object[0]);
        this.a.c();
        this.a.e.d(new Exception("Camera has been disconnected!"));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        String str;
        com.microblink.blinkcard.util.b.a(this.a, "Closing from error " + this.a.hashCode(), new Object[0]);
        this.a.c();
        if (i == 1) {
            str = "Camera device is already in use.";
        } else if (i == 2) {
            str = "Too many other open camera devices";
        } else if (i == 3) {
            str = "Camera device could not be opened due to a device policy.";
        } else if (i == 4) {
            str = "Camera device has encountered a fatal error.";
        } else if (i != 5) {
            str = "Unknown camera error: " + i;
        } else {
            str = "Camera service has encountered a fatal error. Please reboot the device!";
        }
        this.a.e.d(new Exception(str));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        com.microblink.blinkcard.util.b.a(this.a, "OPENED " + this.a.hashCode(), new Object[0]);
        g1 g1Var = this.a;
        g1Var.a = cameraDevice;
        if (g1Var.g != 4) {
            g1Var.d(5);
            this.a.f.a();
        } else {
            com.microblink.blinkcard.util.b.a(g1Var, "Closing from on opened " + this.a.hashCode(), new Object[0]);
            this.a.c();
        }
    }
}
