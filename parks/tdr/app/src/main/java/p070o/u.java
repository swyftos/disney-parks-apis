package p070o;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class u implements q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f19068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f19069b;

    u(Context context, Object obj) {
        this.f19068a = (CameraManager) context.getSystemService("camera");
        this.f19069b = obj;
    }

    @Override // o.q.a
    public String[] e() throws CameraAccessExceptionCompat {
        try {
            return this.f19068a.getCameraIdList();
        } catch (CameraAccessException e5) {
            throw CameraAccessExceptionCompat.d(e5);
        }
    }
}
