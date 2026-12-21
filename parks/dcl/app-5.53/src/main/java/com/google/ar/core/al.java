package com.google.ar.core;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final /* synthetic */ class al implements Runnable {
    private final /* synthetic */ int a;
    private final /* synthetic */ Object b;
    private final /* synthetic */ Object c;

    /* synthetic */ al(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* synthetic */ al(Consumer consumer, ArCoreApk.Availability availability, int i) {
        this.a = i;
        this.c = consumer;
        this.b = availability;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.function.Consumer] */
    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.a) {
            case 0:
                int i = ak.$r8$clinit;
                ((CameraDevice.StateCallback) this.b).onOpened((CameraDevice) this.c);
                break;
            case 1:
                this.c.accept(this.b);
                break;
            case 2:
                int i2 = ak.$r8$clinit;
                ((CameraDevice.StateCallback) this.b).onDisconnected((CameraDevice) this.c);
                break;
            case 3:
                int i3 = ak.$r8$clinit;
                ((CameraDevice.StateCallback) this.b).onClosed((CameraDevice) this.c);
                break;
            case 4:
                int i4 = an.$r8$clinit;
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) this.c);
                break;
            case 5:
                int i5 = an.$r8$clinit;
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) this.c);
                break;
            case 6:
                int i6 = an.$r8$clinit;
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) this.c);
                break;
            case 7:
                int i7 = an.$r8$clinit;
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) this.c);
                break;
            default:
                int i8 = an.$r8$clinit;
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) this.c);
                break;
        }
    }
}
