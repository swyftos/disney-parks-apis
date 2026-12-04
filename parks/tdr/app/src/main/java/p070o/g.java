package p070o;

import android.hardware.camera2.CameraCaptureSession;
import p062m0.h;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f19056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f19057b;

    g(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f19056a = (CameraCaptureSession) h.g(cameraCaptureSession);
        this.f19057b = obj;
    }

    @Override // o.e.a
    public CameraCaptureSession a() {
        return this.f19056a;
    }
}
