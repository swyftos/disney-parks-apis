package p070o;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import p084r.m;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f19060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19061c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f19059a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f19062d = null;

    /* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
    public interface a {
        <T> T a(CameraCharacteristics.Key<T> key);
    }

    private k(CameraCharacteristics cameraCharacteristics, String str) {
        this.f19060b = new h(cameraCharacteristics);
        this.f19061c = str;
    }

    private boolean c(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static k e(CameraCharacteristics cameraCharacteristics, String str) {
        return new k(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (c(key)) {
            return (T) this.f19060b.a(key);
        }
        synchronized (this) {
            try {
                T t5 = (T) this.f19059a.get(key);
                if (t5 != null) {
                    return t5;
                }
                T t6 = (T) this.f19060b.a(key);
                if (t6 != null) {
                    this.f19059a.put((CameraCharacteristics.Key<?>) key, t6);
                }
                return t6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public v b() {
        if (this.f19062d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f19062d = v.e(streamConfigurationMap, new m(this.f19061c));
            } catch (AssertionError | NullPointerException e5) {
                throw new IllegalArgumentException(e5.getMessage());
            }
        }
        return this.f19062d;
    }

    public boolean d() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f19060b.a(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i5 : iArr) {
                if (i5 == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
