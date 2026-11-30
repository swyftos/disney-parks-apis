package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.common.collect.v0;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class i implements l {
    private Context context;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean initialized = false;
    private Location lastLocation;
    private l.a listener;
    private Map<String, LocationListener> locationListeners;
    private LocationManager mgr;

    private static class a implements Runnable {
        private LocationListener listener;
        private LocationManager locationManager;

        public a(LocationManager locationManager, LocationListener locationListener) {
            this.locationManager = locationManager;
            this.listener = locationListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.locationManager.removeUpdates(this.listener);
        }
    }

    private class b implements LocationListener {
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!bp.t.a(location, i.this.lastLocation)) {
                i.this.n(false);
            } else {
                i.this.lastLocation = location;
                i.this.n(true);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        private b() {
        }
    }

    @Inject
    public i(Context context, l.a aVar, LocationManager locationManager) {
        com.google.common.base.p.s(context);
        com.google.common.base.p.s(aVar);
        com.google.common.base.p.s(locationManager);
        this.context = context;
        this.listener = aVar;
        this.mgr = locationManager;
        this.locationListeners = v0.n();
        m();
    }

    private LocationListener i() {
        return new b();
    }

    private void j() {
        if (wo.g.c(this.context, wo.f.LOCATION) || wo.g.c(this.context, wo.f.LOCATION_COURSE)) {
            Location location = this.lastLocation;
            Location locationK = k(location != null ? location.getTime() : 0L);
            if (locationK != null) {
                this.lastLocation = locationK;
            }
        }
    }

    private Location k(long j) {
        Iterator<String> it = this.mgr.getAllProviders().iterator();
        Location lastKnownLocation = null;
        long j2 = Long.MIN_VALUE;
        float f = Float.MAX_VALUE;
        while (it.hasNext()) {
            lastKnownLocation = this.mgr.getLastKnownLocation(it.next());
            if (lastKnownLocation != null) {
                float accuracy = lastKnownLocation.getAccuracy();
                long time = lastKnownLocation.getTime();
                if (time > j && accuracy < f) {
                    f = accuracy;
                } else if (time >= j || f != Float.MAX_VALUE || time <= j2) {
                }
                j2 = time;
            }
        }
        return lastKnownLocation;
    }

    private String l(boolean z) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(2);
        if (z) {
            criteria.setPowerRequirement(1);
        }
        String bestProvider = this.mgr.getBestProvider(criteria, true);
        if (bestProvider == null || "passive".equalsIgnoreCase(bestProvider)) {
            return null;
        }
        return bestProvider;
    }

    private void m() {
        if (this.initialized || !wo.g.c(this.context, wo.f.LOCATION)) {
            return;
        }
        j();
        if (this.lastLocation == null) {
            a(true);
        } else {
            if (this.lastLocation.getTime() < System.currentTimeMillis() - 86400000) {
                a(true);
            }
        }
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z) {
        if (z) {
            h.h(this.context, this);
            this.listener.b(this.lastLocation);
        } else {
            this.listener.c(this.lastLocation);
            if (h.j()) {
                return;
            }
            a(true);
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void a(boolean z) {
        if (wo.g.c(this.context, wo.f.LOCATION)) {
            LocationListener locationListenerI = i();
            String strL = l(z);
            if (strL == null) {
                this.listener.a();
            } else {
                this.mgr.requestSingleUpdate(strL, locationListenerI, (Looper) null);
                this.handler.postDelayed(new a(this.mgr, locationListenerI), 15000L);
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public Location b(boolean z) {
        if (z) {
            j();
        }
        return this.lastLocation;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void c(long j, float f, String str, boolean z) {
        if (wo.g.c(this.context, wo.f.LOCATION)) {
            com.google.common.base.p.t(str, "tag is required");
            com.google.common.base.p.e(j >= 2000, "min time millis must be at least 2000");
            com.google.common.base.p.e(f >= 2.0f, "min distance meters must be at least 2.0");
            if (this.locationListeners.containsKey(str)) {
                this.listener.d();
                return;
            }
            LocationListener locationListenerI = i();
            String strL = l(z);
            if (strL == null) {
                this.listener.a();
            } else {
                this.mgr.requestLocationUpdates(strL, j, f, locationListenerI);
                this.locationListeners.put(str, locationListenerI);
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public boolean d(bp.q qVar) {
        j();
        Location location = this.lastLocation;
        if (location != null) {
            return qVar.b(new bp.p(location.getLatitude(), this.lastLocation.getLongitude()));
        }
        return false;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void e(String str) {
        com.google.common.base.p.t(str, "tag is required");
        LocationListener locationListener = this.locationListeners.get(str);
        if (locationListener != null) {
            this.mgr.removeUpdates(locationListener);
            this.locationListeners.remove(str);
        }
    }
}
