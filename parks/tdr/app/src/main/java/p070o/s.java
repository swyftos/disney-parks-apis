package p070o;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi29Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class s extends r {
    s(Context context) {
        super(context);
    }

    @Override // o.q.a
    public CameraCharacteristics b(String str) throws CameraAccessExceptionCompat {
        try {
            return this.f19068a.getCameraCharacteristics(str);
        } catch (CameraAccessException e5) {
            throw CameraAccessExceptionCompat.d(e5);
        }
    }

    @Override // o.q.a
    public void d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            this.f19068a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e5) {
            throw CameraAccessExceptionCompat.d(e5);
        }
    }
}
