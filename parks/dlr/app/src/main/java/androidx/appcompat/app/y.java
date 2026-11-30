package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static y f1051d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f1053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f1054c = new a();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1056b;

        a() {
        }
    }

    y(Context context, LocationManager locationManager) {
        this.f1052a = context;
        this.f1053b = locationManager;
    }

    static y a(Context context) {
        if (f1051d == null) {
            Context applicationContext = context.getApplicationContext();
            f1051d = new y(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1051d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.f.c(this.f1052a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.f.c(this.f1052a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f1053b.isProviderEnabled(str)) {
                return this.f1053b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean e() {
        return this.f1054c.f1056b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j6;
        a aVar = this.f1054c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        x xVarB = x.b();
        xVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        xVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z5 = xVarB.f1050c == 1;
        long j7 = xVarB.f1049b;
        long j8 = xVarB.f1048a;
        xVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j9 = xVarB.f1049b;
        if (j7 == -1 || j8 == -1) {
            j6 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j8) {
                j7 = j9;
            } else if (jCurrentTimeMillis > j7) {
                j7 = j8;
            }
            j6 = j7 + 60000;
        }
        aVar.f1055a = z5;
        aVar.f1056b = j6;
    }

    boolean d() {
        a aVar = this.f1054c;
        if (e()) {
            return aVar.f1055a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f1055a;
        }
        int i6 = Calendar.getInstance().get(11);
        return i6 < 6 || i6 >= 22;
    }
}
