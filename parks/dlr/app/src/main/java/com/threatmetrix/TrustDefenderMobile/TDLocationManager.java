package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class TDLocationManager {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.TDLocationManager";
    private int m_accuracy;
    private Context m_context;
    private long m_highPowerUpdateTime;
    private Location m_location;
    private TDLocationListener m_locationListener;
    private LocationManager m_locationManager;
    private long m_lowPowerUpdateTime;
    private boolean m_paused = false;

    TDLocationManager() {
    }

    private boolean enabled() {
        return (this.m_locationManager == null || this.m_locationListener == null) ? false : true;
    }

    private void getLastLocation() {
        Iterator<String> it = this.m_locationManager.getAllProviders().iterator();
        long j = 0;
        Location lastKnownLocation = null;
        float f = Float.MAX_VALUE;
        while (it.hasNext()) {
            lastKnownLocation = this.m_locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null) {
                lastKnownLocation.getProvider();
                lastKnownLocation.getLatitude();
                lastKnownLocation.getLongitude();
                lastKnownLocation.getAccuracy();
                float accuracy = lastKnownLocation.getAccuracy();
                long time = lastKnownLocation.getTime();
                long j2 = this.m_lowPowerUpdateTime;
                if (time > j2 && accuracy < f) {
                    f = accuracy;
                } else if (time >= j2 || f != Float.MAX_VALUE || time <= j) {
                }
                j = time;
            }
        }
        if (lastKnownLocation != null) {
            this.m_location = new Location(lastKnownLocation);
        }
    }

    private void setLocation(Location location) {
        this.m_location = new Location(location);
    }

    public final Location getLocation() {
        TDLocationListener tDLocationListener;
        Location location = this.m_location;
        return (location != null || (tDLocationListener = this.m_locationListener) == null) ? location : tDLocationListener.getLastLocation();
    }

    public final void pause() {
        if (this.m_paused || !enabled()) {
            return;
        }
        this.m_locationManager.removeUpdates(this.m_locationListener);
        this.m_paused = true;
    }

    public final boolean registerLocationServices(Context context, long j, long j2, int i) {
        this.m_context = context;
        this.m_lowPowerUpdateTime = j;
        this.m_highPowerUpdateTime = j2;
        this.m_accuracy = i;
        return registerLocationServices();
    }

    public final void resume() {
        if (this.m_paused) {
            registerLocationServices();
            this.m_paused = false;
        }
    }

    public final void unregister() {
        if (enabled()) {
            this.m_locationManager.removeUpdates(this.m_locationListener);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.location.LocationManager, com.threatmetrix.TrustDefenderMobile.TDLocationListener] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    private boolean registerLocationServices() {
        Object obj;
        ?? r12;
        LocationManager locationManager = (LocationManager) this.m_context.getSystemService("location");
        this.m_locationManager = locationManager;
        boolean z = false;
        if (locationManager == null) {
            LogInstrumentation.e(TAG, "Insufficient permissions to acquire location manager");
            return false;
        }
        TDLocationListener tDLocationListener = this.m_locationListener;
        if (tDLocationListener != null) {
            locationManager.removeUpdates(tDLocationListener);
        }
        Criteria criteria = new Criteria();
        criteria.setAccuracy(this.m_accuracy);
        criteria.setAltitudeRequired(false);
        criteria.setBearingAccuracy(0);
        criteria.setCostAllowed(false);
        criteria.setSpeedAccuracy(0);
        criteria.setSpeedRequired(false);
        criteria.setVerticalAccuracy(0);
        Criteria criteria2 = new Criteria();
        boolean z2 = true;
        criteria2.setPowerRequirement(1);
        criteria2.setAccuracy(2);
        String bestProvider = this.m_locationManager.getBestProvider(criteria, true);
        String bestProvider2 = this.m_locationManager.getBestProvider(criteria2, true);
        if (bestProvider == null && bestProvider2 == null) {
            this.m_locationListener = null;
            this.m_locationManager = null;
            LogInstrumentation.e(TAG, "Unable to find location provider, possibly incorrect permissions. Check that android.permission.ACCESS_COARSE_LOCATION or android.permission.ACCESS_FINE_LOCATION is set");
            return false;
        }
        getLastLocation();
        boolean zEquals = (bestProvider == null || bestProvider2 == null) ? false : bestProvider.equals(bestProvider2);
        TDLocationListener tDLocationListener2 = new TDLocationListener();
        this.m_locationListener = tDLocationListener2;
        try {
            this.m_locationManager.requestLocationUpdates(this.m_lowPowerUpdateTime, 0.0f, criteria2, tDLocationListener2, (Looper) null);
            try {
                this.m_locationManager.getBestProvider(criteria2, true);
                z = true;
            } catch (SecurityException e) {
                e = e;
                z = true;
                LogInstrumentation.e(TAG, "Security settings error:" + e.getLocalizedMessage());
            }
        } catch (SecurityException e2) {
            e = e2;
        }
        if (zEquals) {
            r12 = 0;
            z2 = z;
        } else {
            try {
                try {
                    obj = null;
                    try {
                        this.m_locationManager.requestLocationUpdates(this.m_highPowerUpdateTime, 0.0f, criteria, this.m_locationListener, (Looper) null);
                        try {
                            this.m_locationManager.getBestProvider(criteria, true);
                            r12 = obj;
                        } catch (SecurityException e3) {
                            e = e3;
                            LogInstrumentation.e(TAG, "Security settings error:" + e.getLocalizedMessage());
                            r12 = obj;
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        z2 = z;
                        LogInstrumentation.e(TAG, "Security settings error:" + e.getLocalizedMessage());
                        r12 = obj;
                        if (!z2) {
                            this.m_locationListener = r12;
                            this.m_locationManager = r12;
                        }
                        return z2;
                    }
                } catch (SecurityException e5) {
                    e = e5;
                    obj = null;
                }
            } catch (SecurityException e6) {
                e = e6;
                obj = null;
            }
        }
        if (!z2) {
            this.m_locationListener = r12;
            this.m_locationManager = r12;
        }
        return z2;
    }
}
