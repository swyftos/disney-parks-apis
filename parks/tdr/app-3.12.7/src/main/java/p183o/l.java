package p183o;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import p196p.q;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49202a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    interface a {
        void a(q qVar) throws CameraAccessExceptionCompat;
    }

    private l(CameraDevice cameraDevice, Handler handler) {
        this.f49202a = new o(cameraDevice);
    }

    public static l b(CameraDevice cameraDevice, Handler handler) {
        return new l(cameraDevice, handler);
    }

    public void a(q qVar) throws CameraAccessExceptionCompat {
        this.f49202a.a(qVar);
    }
}
