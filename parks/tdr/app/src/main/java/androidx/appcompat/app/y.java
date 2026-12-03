package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static y f6144d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f6146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f6147c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f6148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f6149b;

        a() {
        }
    }

    y(Context context, LocationManager locationManager) {
        this.f6145a = context;
        this.f6146b = locationManager;
    }

    static y a(Context context) {
        if (f6144d == null) {
            Context applicationContext = context.getApplicationContext();
            f6144d = new y(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f6144d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.d.b(this.f6145a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.d.b(this.f6145a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f6146b.isProviderEnabled(str)) {
                return this.f6146b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e5) {
            Log.d("TwilightManager", "Failed to get last known location", e5);
            return null;
        }
    }

    private boolean e() {
        return this.f6147c.f6149b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j5;
        a aVar = this.f6147c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        x xVarB = x.b();
        xVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        xVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z4 = xVarB.f6143c == 1;
        long j6 = xVarB.f6142b;
        long j7 = xVarB.f6141a;
        xVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j8 = xVarB.f6142b;
        if (j6 == -1 || j7 == -1) {
            j5 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j7) {
                j6 = j8;
            } else if (jCurrentTimeMillis > j6) {
                j6 = j7;
            }
            j5 = j6 + 60000;
        }
        aVar.f6148a = z4;
        aVar.f6149b = j5;
    }

    boolean d() {
        a aVar = this.f6147c;
        if (e()) {
            return aVar.f6148a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f6148a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i5 = Calendar.getInstance().get(11);
        return i5 < 6 || i5 >= 22;
    }
}
