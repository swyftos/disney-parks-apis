package com.disney.wdpro.commons.monitor;

import android.annotation.SuppressLint;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.Renderer;
import cn.jiguang.internal.JConstants;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class LocationMonitor {
    private static final int FIVE_MINUTES = 300000;
    private static final float MIN_MIN_DISTANCE_METERS = 2.0f;
    private static final int MIN_MIN_TIME_MILLIS = 5000;
    private Location lastLocation;
    private LocationMonitorListener listener;
    private Map<String, LocationListener> locationListeners;
    private LocationManager mgr;
    private boolean permissionDenied;
    private LocationListener singleShotListener;
    private Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private final int LOCATION_UPDATES_MAX_DURATION_IN_MILLISECONDS = 10000;

    public interface LocationMonitorListener {
        void onLocationAlreadyListening();

        void onLocationUnchanged(Location location);

        void onLocationUpdate(Location location);

        void onNoLocationProvider();
    }

    @Inject
    public LocationMonitor(LocationMonitorListener locationMonitorListener, LocationManager locationManager) {
        Preconditions.checkNotNull(locationMonitorListener);
        Preconditions.checkNotNull(locationManager);
        this.listener = locationMonitorListener;
        this.mgr = locationManager;
        this.locationListeners = Maps.newHashMap();
    }

    private LocationListener createLocationListener() {
        return new LocationListener() { // from class: com.disney.wdpro.commons.monitor.LocationMonitor.4
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                LocationMonitor locationMonitor = LocationMonitor.this;
                if (!locationMonitor.isBetterLocation(location, locationMonitor.lastLocation)) {
                    LocationMonitor.this.publishLocation(false);
                } else {
                    LocationMonitor.this.lastLocation = location;
                    LocationMonitor.this.publishLocation(true);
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
        };
    }

    private LocationListener createSingleShotLocationListener() {
        return new LocationListener() { // from class: com.disney.wdpro.commons.monitor.LocationMonitor.3
            @Override // android.location.LocationListener
            @SuppressLint({"MissingPermission"})
            public void onLocationChanged(Location location) {
                LocationMonitor locationMonitor = LocationMonitor.this;
                if (!locationMonitor.isBetterLocation(location, locationMonitor.lastLocation)) {
                    LocationMonitor.this.publishSingleShotLocation(false);
                } else {
                    LocationMonitor.this.lastLocation = location;
                    LocationMonitor.this.publishSingleShotLocation(true);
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
        };
    }

    private void getBestLastKnownLocation() {
        if (this.permissionDenied) {
            return;
        }
        Location location = this.lastLocation;
        long time = location != null ? location.getTime() : 0L;
        Iterator<String> it = this.mgr.getAllProviders().iterator();
        Location lastKnownLocation = null;
        long j = Long.MIN_VALUE;
        float f = Float.MAX_VALUE;
        while (it.hasNext()) {
            try {
                lastKnownLocation = this.mgr.getLastKnownLocation(it.next());
                if (lastKnownLocation != null) {
                    float accuracy = lastKnownLocation.getAccuracy();
                    long time2 = lastKnownLocation.getTime();
                    if (time2 > time && accuracy < f) {
                        f = accuracy;
                    } else if (time2 >= time || f != Float.MAX_VALUE || time2 <= j) {
                    }
                    j = time2;
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        if (lastKnownLocation != null) {
            this.lastLocation = lastKnownLocation;
            this.lastLocation.getLatitude();
            this.lastLocation.getLongitude();
        }
    }

    private String getProvider(boolean z) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(2);
        if (z) {
            criteria.setPowerRequirement(1);
        }
        String bestProvider = this.mgr.getBestProvider(criteria, true);
        if (bestProvider == null || bestProvider.equalsIgnoreCase("passive")) {
            return null;
        }
        return bestProvider;
    }

    private void init() {
        getBestLastKnownLocation();
        if (this.lastLocation == null) {
            scheduleSingleLocationUpdate(true);
            return;
        }
        if (this.lastLocation.getTime() < System.currentTimeMillis() - JConstants.DAY) {
            scheduleSingleLocationUpdate(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBetterLocation(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 300000;
        boolean z2 = time < -300000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zIsSameProvider = isSameProvider(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zIsSameProvider;
        }
        return true;
    }

    public static boolean isLocationInBounds(LatitudeLongitudeBounds latitudeLongitudeBounds, Location location) {
        if (location != null) {
            return latitudeLongitudeBounds.contains(new LatitudeLongitude(location.getLatitude(), location.getLongitude()));
        }
        return false;
    }

    private boolean isSameProvider(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void publishLocation(boolean z) {
        if (z) {
            this.listener.onLocationUpdate(this.lastLocation);
        } else {
            this.listener.onLocationUnchanged(this.lastLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void publishSingleShotLocation(boolean z) {
        if (z) {
            this.listener.onLocationUpdate(this.lastLocation);
        } else {
            this.listener.onLocationUnchanged(this.lastLocation);
        }
        LocationListener locationListener = this.singleShotListener;
        if (locationListener != null) {
            this.mgr.removeUpdates(locationListener);
        }
    }

    public Location getLastKnownLocation(boolean z) {
        if (z) {
            getBestLastKnownLocation();
        }
        return this.lastLocation;
    }

    public void initAccuracyLocation() {
        try {
            init();
        } catch (SecurityException unused) {
            this.permissionDenied = true;
        }
    }

    public boolean isLastKnownLocationInBounds(LatitudeLongitudeBounds latitudeLongitudeBounds) {
        getBestLastKnownLocation();
        if (this.lastLocation != null) {
            return latitudeLongitudeBounds.contains(new LatitudeLongitude(this.lastLocation.getLatitude(), this.lastLocation.getLongitude()));
        }
        return false;
    }

    public void removeRepeatingLocationUpdates(String str) {
        Preconditions.checkNotNull(str, "tag is required");
        LocationListener locationListener = this.locationListeners.get(str);
        if (locationListener == null || this.permissionDenied) {
            return;
        }
        this.mgr.removeUpdates(locationListener);
        this.locationListeners.remove(str);
    }

    public void scheduleRepeatingLocationUpdates(long j, float f, String str, boolean z) {
        Preconditions.checkNotNull(str, "tag is required");
        Preconditions.checkArgument(j >= 5000, "min time millis must be at least 5000");
        Preconditions.checkArgument(f >= 2.0f, "min distance meters must be at least 2.0");
        if (this.locationListeners.containsKey(str)) {
            this.listener.onLocationAlreadyListening();
            return;
        }
        LocationListener locationListenerCreateLocationListener = createLocationListener();
        String provider = getProvider(z);
        if (provider == null || this.permissionDenied) {
            this.listener.onNoLocationProvider();
        } else {
            this.mgr.requestLocationUpdates(provider, j, f, locationListenerCreateLocationListener);
            this.locationListeners.put(str, locationListenerCreateLocationListener);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void scheduleSingleLocationUpdate(boolean z) {
        if (this.singleShotListener == null) {
            this.singleShotListener = createSingleShotLocationListener();
        }
        final String provider = getProvider(z);
        if (provider == null || this.permissionDenied) {
            this.listener.onNoLocationProvider();
        } else {
            this.mainThreadHandler.post(new Runnable() { // from class: com.disney.wdpro.commons.monitor.LocationMonitor.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    LocationMonitor.this.mgr.requestSingleUpdate(provider, LocationMonitor.this.singleShotListener, (Looper) null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            this.mainThreadHandler.postDelayed(new Runnable() { // from class: com.disney.wdpro.commons.monitor.LocationMonitor.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    LocationMonitor.this.mgr.removeUpdates(LocationMonitor.this.singleShotListener);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }
}
