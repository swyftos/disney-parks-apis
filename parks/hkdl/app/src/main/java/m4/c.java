package m4;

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
import p4.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final WeakHashMap<Object, WeakReference<Object>> f19804a = new WeakHashMap<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f19805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f19806b;

        @SuppressLint({"BanUncheckedReflection"})
        static boolean a(LocationManager locationManager, String str, e eVar, m4.b bVar, Looper looper) {
            try {
                if (f19805a == null) {
                    f19805a = Class.forName("android.location.LocationRequest");
                }
                if (f19806b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f19805a, LocationListener.class, Looper.class);
                    f19806b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestI = eVar.i(str);
                if (locationRequestI == null) {
                    return false;
                }
                f19806b.invoke(locationManager, locationRequestI, bVar, looper);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    private static class b {
        static void a(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    public static void a(LocationManager locationManager, String str, e eVar, m4.b bVar, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            b.a(locationManager, str, eVar.h(), h.a(new Handler(looper)), bVar);
        } else {
            if (a.a(locationManager, str, eVar, bVar, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, eVar.b(), eVar.e(), bVar, looper);
        }
    }
}
