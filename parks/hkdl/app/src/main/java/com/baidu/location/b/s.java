package com.baidu.location.b;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<d> f11512a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationManager f11513b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f11514c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11515d = false;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static s f11516a = new s();
    }

    private class c implements LocationListener {
        private c() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            try {
                Iterator<d> it = s.this.f11512a.iterator();
                while (it.hasNext()) {
                    it.next().a(location);
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i6, Bundle bundle) {
        }
    }

    public interface d {
        void a(Location location);
    }

    public static s a() {
        return b.f11516a;
    }

    public void b() {
        LocationManager locationManager;
        c cVar = this.f11514c;
        if (cVar == null || (locationManager = this.f11513b) == null) {
            return;
        }
        locationManager.removeUpdates(cVar);
        this.f11514c = null;
    }

    public void a(Context context, Looper looper) {
        try {
            if (this.f11513b == null) {
                this.f11513b = (LocationManager) context.getSystemService("location");
            }
            if (this.f11514c == null) {
                this.f11514c = new c();
            }
            LocationManager locationManager = this.f11513b;
            if (locationManager == null || !locationManager.isProviderEnabled("network")) {
                return;
            }
            this.f11513b.requestLocationUpdates("network", 1000L, 0.0f, this.f11514c, looper);
        } catch (Exception unused) {
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        this.f11512a.remove(dVar);
        if (this.f11512a.size() == 0 && this.f11515d) {
            b();
            this.f11515d = false;
        }
    }

    public void a(d dVar, Context context, Looper looper) {
        if (dVar == null) {
            return;
        }
        if (!this.f11512a.contains(dVar)) {
            this.f11512a.add(dVar);
        }
        if (this.f11512a.size() != 1 || this.f11515d) {
            return;
        }
        a(context, looper);
        this.f11515d = true;
    }
}
