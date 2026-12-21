package p183o;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class u implements q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f49207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f49208b;

    u(Context context, Object obj) {
        this.f49207a = (CameraManager) context.getSystemService("camera");
        this.f49208b = obj;
    }

    @Override // o.q.a
    public String[] e() throws CameraAccessExceptionCompat {
        try {
            return this.f49207a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.d(e10);
        }
    }
}
