package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class CameraCharacteristicsCompat {
    private final CameraCharacteristics mCameraCharacteristics;
    private final Map<CameraCharacteristics.Key<?>, Object> mValuesCache = new HashMap();

    private CameraCharacteristicsCompat(CameraCharacteristics cameraCharacteristics) {
        this.mCameraCharacteristics = cameraCharacteristics;
    }

    public static CameraCharacteristicsCompat toCameraCharacteristicsCompat(CameraCharacteristics cameraCharacteristics) {
        return new CameraCharacteristicsCompat(cameraCharacteristics);
    }

    public <T> T get(CameraCharacteristics.Key<T> key) {
        synchronized (this) {
            try {
                T t6 = (T) this.mValuesCache.get(key);
                if (t6 != null) {
                    return t6;
                }
                T t7 = (T) this.mCameraCharacteristics.get(key);
                if (t7 != null) {
                    this.mValuesCache.put((CameraCharacteristics.Key<?>) key, t7);
                }
                return t7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CameraCharacteristics toCameraCharacteristics() {
        return this.mCameraCharacteristics;
    }
}
