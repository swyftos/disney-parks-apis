package p070o;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import p062m0.h;
import p074p.q;

/* JADX INFO: compiled from: CameraDeviceCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class o extends n {
    o(CameraDevice cameraDevice) {
        super((CameraDevice) h.g(cameraDevice), null);
    }

    @Override // o.l.a
    public void a(q qVar) throws CameraAccessExceptionCompat {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) qVar.e();
        h.g(sessionConfiguration);
        try {
            this.f19064a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e5) {
            throw CameraAccessExceptionCompat.d(e5);
        }
    }
}
