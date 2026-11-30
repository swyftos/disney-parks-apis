package com.google.ar.core;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import java.util.function.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final /* synthetic */ class m implements Runnable {
    private final /* synthetic */ int a;
    private final /* synthetic */ Object b;
    private final /* synthetic */ Object c;

    /* synthetic */ m(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.function.Consumer] */
    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.a) {
            case ImageMetadata.COLOR_CORRECTION_MODE /* 0 */:
                int i = l.d;
                ((CameraDevice.StateCallback) this.b).onOpened((CameraDevice) this.c);
                break;
            case ImageMetadata.COLOR_CORRECTION_TRANSFORM /* 1 */:
                this.c.accept(this.b);
                break;
            case ImageMetadata.COLOR_CORRECTION_GAINS /* 2 */:
                int i2 = l.d;
                ((CameraDevice.StateCallback) this.b).onDisconnected((CameraDevice) this.c);
                break;
            case ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE /* 3 */:
                int i3 = l.d;
                ((CameraDevice.StateCallback) this.b).onClosed((CameraDevice) this.c);
                break;
            case 4:
                int i4 = o.d;
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) this.c);
                break;
            case 5:
                int i5 = o.d;
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) this.c);
                break;
            case 6:
                int i6 = o.d;
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) this.c);
                break;
            case 7:
                int i7 = o.d;
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) this.c);
                break;
            default:
                int i8 = o.d;
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) this.c);
                break;
        }
    }

    /* synthetic */ m(Consumer consumer, ArCoreApk.Availability availability, int i) {
        this.a = i;
        this.c = consumer;
        this.b = availability;
    }
}
