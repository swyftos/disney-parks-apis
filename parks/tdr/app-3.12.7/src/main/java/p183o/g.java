package p183o;

import android.hardware.camera2.CameraCaptureSession;
import p146l0.h;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f49195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f49196b;

    g(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f49195a = (CameraCaptureSession) h.g(cameraCaptureSession);
        this.f49196b = obj;
    }

    @Override // o.e.a
    public CameraCaptureSession a() {
        return this.f49195a;
    }
}
