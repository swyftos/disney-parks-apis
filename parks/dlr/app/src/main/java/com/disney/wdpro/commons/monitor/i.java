package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.common.collect.q1;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import p000kotlin.time.DurationKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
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
            if (!com.disney.wdpro.commons.utils.t.a(location, i.this.lastLocation)) {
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
        com.google.common.base.s.s(context);
        com.google.common.base.s.s(aVar);
        com.google.common.base.s.s(locationManager);
        this.context = context;
        this.listener = aVar;
        this.mgr = locationManager;
        this.locationListeners = q1.t();
        m();
    }

    private LocationListener i() {
        return new b();
    }

    private void j() {
        if (jm.g.e(this.context, jm.f.LOCATION) || jm.g.e(this.context, jm.f.LOCATION_COURSE)) {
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
        if (this.initialized || !jm.g.e(this.context, jm.f.LOCATION)) {
            return;
        }
        j();
        if (this.lastLocation == null) {
            b(true);
        } else {
            if (this.lastLocation.getTime() < System.currentTimeMillis() - DurationKt.MILLIS_IN_DAY) {
                b(true);
            }
        }
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z) {
        if (z) {
            h.b(this.context, this);
            this.listener.onLocationUpdate(this.lastLocation);
        } else {
            this.listener.onLocationUnchanged(this.lastLocation);
            if (h.d()) {
                return;
            }
            b(true);
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public boolean a(com.disney.wdpro.commons.utils.q qVar) {
        j();
        Location location = this.lastLocation;
        if (location != null) {
            return qVar.b(new com.disney.wdpro.commons.utils.p(location.getLatitude(), this.lastLocation.getLongitude()));
        }
        return false;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void b(boolean z) {
        if (jm.g.e(this.context, jm.f.LOCATION)) {
            LocationListener locationListenerI = i();
            String strL = l(z);
            if (strL == null) {
                this.listener.onNoLocationProvider();
            } else {
                this.mgr.requestSingleUpdate(strL, locationListenerI, (Looper) null);
                this.handler.postDelayed(new a(this.mgr, locationListenerI), 15000L);
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public Location c(boolean z) {
        if (z) {
            j();
        }
        return this.lastLocation;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void d(long j, float f, String str, boolean z) {
        if (jm.g.e(this.context, jm.f.LOCATION)) {
            com.google.common.base.s.t(str, "tag is required");
            com.google.common.base.s.e(j >= 2000, "min time millis must be at least 2000");
            com.google.common.base.s.e(f >= 2.0f, "min distance meters must be at least 2.0");
            if (this.locationListeners.containsKey(str)) {
                this.listener.onLocationAlreadyListening();
                return;
            }
            LocationListener locationListenerI = i();
            String strL = l(z);
            if (strL == null) {
                this.listener.onNoLocationProvider();
            } else {
                this.mgr.requestLocationUpdates(strL, j, f, locationListenerI);
                this.locationListeners.put(str, locationListenerI);
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void e(String str) {
        com.google.common.base.s.t(str, "tag is required");
        LocationListener locationListener = this.locationListeners.get(str);
        if (locationListener != null) {
            this.mgr.removeUpdates(locationListener);
            this.locationListeners.remove(str);
        }
    }
}
