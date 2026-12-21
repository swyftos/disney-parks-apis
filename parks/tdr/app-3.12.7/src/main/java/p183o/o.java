package p183o;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import p146l0.h;
import p196p.q;

/* JADX INFO: compiled from: CameraDeviceCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class o extends n {
    o(CameraDevice cameraDevice) {
        super((CameraDevice) h.g(cameraDevice), null);
    }

    @Override // o.l.a
    public void a(q qVar) throws CameraAccessExceptionCompat {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) qVar.e();
        h.g(sessionConfiguration);
        try {
            this.f49203a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.d(e10);
        }
    }
}
