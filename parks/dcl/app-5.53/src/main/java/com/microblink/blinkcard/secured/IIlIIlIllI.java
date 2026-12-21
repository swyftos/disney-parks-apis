package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraDevice;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIIlIllI extends CameraDevice.StateCallback {
    public final /* synthetic */ IlIIlllIll llIIlIlIIl;

    public IIlIIlIllI(IlIIlllIll ilIIlllIll) {
        this.llIIlIlIIl = ilIIlllIll;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        Log.d(this.llIIlIlIIl, "Closing from disconnected " + this.llIIlIlIIl.hashCode(), new Object[0]);
        this.llIIlIlIIl.llIIlIlIIl();
        this.llIIlIlIIl.IllIIIIllI.llIIlIlIIl(new Exception("Camera has been disconnected!"));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        String str;
        Log.d(this.llIIlIlIIl, "Closing from error " + this.llIIlIlIIl.hashCode(), new Object[0]);
        this.llIIlIlIIl.llIIlIlIIl();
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
        this.llIIlIlIIl.IllIIIIllI.llIIlIlIIl(new Exception(str));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        Log.d(this.llIIlIlIIl, "OPENED " + this.llIIlIlIIl.hashCode(), new Object[0]);
        IlIIlllIll ilIIlllIll = this.llIIlIlIIl;
        ilIIlllIll.llIIlIlIIl = cameraDevice;
        if (ilIIlllIll.llIIlIIlll != 4) {
            ilIIlllIll.llIIlIlIIl(5);
            this.llIIlIlIIl.lIlIIIIlIl.llIIlIlIIl();
        } else {
            Log.d(ilIIlllIll, "Closing from on opened " + this.llIIlIlIIl.hashCode(), new Object[0]);
            this.llIIlIlIIl.llIIlIlIIl();
        }
    }
}
