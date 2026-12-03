package p070o;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p117y.l;

/* JADX INFO: compiled from: CameraManagerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, k> f19067b = new ArrayMap(4);

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public interface a {
        static a g(Context context, Handler handler) {
            return new t(context);
        }

        void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics b(String str) throws CameraAccessExceptionCompat;

        Set<Set<String>> c() throws CameraAccessExceptionCompat;

        void d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        String[] e() throws CameraAccessExceptionCompat;

        void f(CameraManager.AvailabilityCallback availabilityCallback);
    }

    private q(a aVar) {
        this.f19066a = aVar;
    }

    public static q a(Context context) {
        return b(context, l.a());
    }

    public static q b(Context context, Handler handler) {
        return new q(a.g(context, handler));
    }

    public k c(String str) throws CameraAccessExceptionCompat {
        k kVarE;
        synchronized (this.f19067b) {
            kVarE = this.f19067b.get(str);
            if (kVarE == null) {
                try {
                    kVarE = k.e(this.f19066a.b(str), str);
                    this.f19067b.put(str, kVarE);
                } catch (AssertionError e5) {
                    throw new CameraAccessExceptionCompat(10002, e5.getMessage(), e5);
                }
            }
        }
        return kVarE;
    }

    public String[] d() throws CameraAccessExceptionCompat {
        return this.f19066a.e();
    }

    public Set<Set<String>> e() throws CameraAccessExceptionCompat {
        return this.f19066a.c();
    }

    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.f19066a.d(str, executor, stateCallback);
    }

    public void g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f19066a.a(executor, availabilityCallback);
    }

    public void h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f19066a.f(availabilityCallback);
    }
}
