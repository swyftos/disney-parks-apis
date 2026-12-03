package p070o;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Set;

/* JADX INFO: compiled from: CameraManagerCompatApi30Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class t extends s {
    t(Context context) {
        super(context);
    }

    @Override // o.q.a
    public Set<Set<String>> c() throws CameraAccessExceptionCompat {
        try {
            return this.f19068a.getConcurrentCameraIds();
        } catch (CameraAccessException e5) {
            throw CameraAccessExceptionCompat.d(e5);
        }
    }
}
