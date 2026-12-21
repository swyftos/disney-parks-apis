package p183o;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import p222r.m;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f49199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f49200c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f49198a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f49201d = null;

    /* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
    public interface a {
        <T> T a(CameraCharacteristics.Key<T> key);
    }

    private k(CameraCharacteristics cameraCharacteristics, String str) {
        this.f49199b = new h(cameraCharacteristics);
        this.f49200c = str;
    }

    private boolean c(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static k e(CameraCharacteristics cameraCharacteristics, String str) {
        return new k(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (c(key)) {
            return (T) this.f49199b.a(key);
        }
        synchronized (this) {
            try {
                T t10 = (T) this.f49198a.get(key);
                if (t10 != null) {
                    return t10;
                }
                T t11 = (T) this.f49199b.a(key);
                if (t11 != null) {
                    this.f49198a.put((CameraCharacteristics.Key<?>) key, t11);
                }
                return t11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public v b() {
        if (this.f49201d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f49201d = v.e(streamConfigurationMap, new m(this.f49200c));
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f49201d;
    }

    public boolean d() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f49199b.a(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
