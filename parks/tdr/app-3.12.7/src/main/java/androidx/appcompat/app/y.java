package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static y f15496d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f15498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f15499c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f15500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f15501b;

        a() {
        }
    }

    y(Context context, LocationManager locationManager) {
        this.f15497a = context;
        this.f15498b = locationManager;
    }

    static y a(Context context) {
        if (f15496d == null) {
            Context applicationContext = context.getApplicationContext();
            f15496d = new y(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f15496d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.d.b(this.f15497a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.d.b(this.f15497a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f15498b.isProviderEnabled(str)) {
                return this.f15498b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f15499c.f15501b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f15499c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        x xVarB = x.b();
        xVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        xVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = xVarB.f15495c == 1;
        long j11 = xVarB.f15494b;
        long j12 = xVarB.f15493a;
        xVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = xVarB.f15494b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f15500a = z10;
        aVar.f15501b = j10;
    }

    boolean d() {
        a aVar = this.f15499c;
        if (e()) {
            return aVar.f15500a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f15500a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
