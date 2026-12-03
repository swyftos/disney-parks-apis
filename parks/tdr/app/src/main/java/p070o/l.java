package p070o;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import p074p.q;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19063a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    interface a {
        void a(q qVar) throws CameraAccessExceptionCompat;
    }

    private l(CameraDevice cameraDevice, Handler handler) {
        this.f19063a = new o(cameraDevice);
    }

    public static l b(CameraDevice cameraDevice, Handler handler) {
        return new l(cameraDevice, handler);
    }

    public void a(q qVar) throws CameraAccessExceptionCompat {
        this.f19063a.a(qVar);
    }
}
