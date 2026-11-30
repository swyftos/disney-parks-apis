package q4;

import android.annotation.SuppressLint;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import t4.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final WeakHashMap<Object, WeakReference<Object>> f21147a = new WeakHashMap<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f21148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f21149b;

        @SuppressLint({"BanUncheckedReflection"})
        static boolean a(LocationManager locationManager, String str, d dVar, q4.a aVar, Looper looper) {
            try {
                if (f21148a == null) {
                    f21148a = Class.forName("android.location.LocationRequest");
                }
                if (f21149b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f21148a, LocationListener.class, Looper.class);
                    f21149b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestI = dVar.i(str);
                if (locationRequestI == null) {
                    return false;
                }
                f21149b.invoke(locationManager, locationRequestI, aVar, looper);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: q4.b$b, reason: collision with other inner class name */
    private static class C0257b {
        static void a(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    public static void a(LocationManager locationManager, String str, d dVar, q4.a aVar, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            C0257b.a(locationManager, str, dVar.h(), h.a(new Handler(looper)), aVar);
        } else {
            if (a.a(locationManager, str, dVar, aVar, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, dVar.b(), dVar.e(), aVar, looper);
        }
    }
}
