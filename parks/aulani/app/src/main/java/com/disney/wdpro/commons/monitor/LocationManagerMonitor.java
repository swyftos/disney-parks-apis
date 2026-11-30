package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.commons.utils.LocationUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class LocationManagerMonitor implements LocationMonitor {
    private Context context;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean initialized = false;
    private Location lastLocation;
    private LocationMonitor.LocationMonitorListener listener;
    private Map<String, LocationListener> locationListeners;
    private LocationManager mgr;

    private static class ExpireSingleShotRequest implements Runnable {
        private LocationListener listener;
        private LocationManager locationManager;

        public ExpireSingleShotRequest(LocationManager locationManager, LocationListener locationListener) {
            this.locationManager = locationManager;
            this.listener = locationListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.locationManager.removeUpdates(this.listener);
        }
    }

    @Inject
    public LocationManagerMonitor(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener, LocationManager locationManager) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(locationMonitorListener);
        Preconditions.checkNotNull(locationManager);
        this.context = context;
        this.listener = locationMonitorListener;
        this.mgr = locationManager;
        this.locationListeners = Maps.newHashMap();
        init();
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public boolean isLastKnownLocationInBounds(LatitudeLongitudeBounds latitudeLongitudeBounds) {
        getBestLastKnownLocation();
        if (this.lastLocation != null) {
            return latitudeLongitudeBounds.contains(new LatitudeLongitude(this.lastLocation.getLatitude(), this.lastLocation.getLongitude()));
        }
        return false;
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public Location getLastKnownLocation(boolean z) {
        if (z) {
            getBestLastKnownLocation();
        }
        return this.lastLocation;
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void scheduleRepeatingLocationUpdates(long j, float f, String str, boolean z) {
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            Preconditions.checkNotNull(str, "tag is required");
            Preconditions.checkArgument(j >= AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, "min time millis must be at least 2000");
            Preconditions.checkArgument(f >= 2.0f, "min distance meters must be at least 2.0");
            if (this.locationListeners.containsKey(str)) {
                this.listener.onLocationAlreadyListening();
                return;
            }
            LocationListener locationListenerCreateLocationListener = createLocationListener();
            String provider = getProvider(z);
            if (provider != null) {
                this.mgr.requestLocationUpdates(provider, j, f, locationListenerCreateLocationListener);
                this.locationListeners.put(str, locationListenerCreateLocationListener);
            } else {
                this.listener.onNoLocationProvider();
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void scheduleSingleLocationUpdate(boolean z) {
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            LocationListener locationListenerCreateLocationListener = createLocationListener();
            String provider = getProvider(z);
            if (provider != null) {
                this.mgr.requestSingleUpdate(provider, locationListenerCreateLocationListener, (Looper) null);
                this.handler.postDelayed(new ExpireSingleShotRequest(this.mgr, locationListenerCreateLocationListener), 15000L);
            } else {
                this.listener.onNoLocationProvider();
            }
        }
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void removeRepeatingLocationUpdates(String str) {
        Preconditions.checkNotNull(str, "tag is required");
        LocationListener locationListener = this.locationListeners.get(str);
        if (locationListener != null) {
            this.mgr.removeUpdates(locationListener);
            this.locationListeners.remove(str);
        }
    }

    private void init() {
        if (this.initialized || !PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            return;
        }
        getBestLastKnownLocation();
        if (this.lastLocation == null) {
            scheduleSingleLocationUpdate(true);
        } else {
            if (this.lastLocation.getTime() < System.currentTimeMillis() - 86400000) {
                scheduleSingleLocationUpdate(true);
            }
        }
        this.initialized = true;
    }

    private String getProvider(boolean z) {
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

    private LocationListener createLocationListener() {
        return new LocationListenerImpl();
    }

    private void getBestLastKnownLocation() {
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            Location location = this.lastLocation;
            Location bestResult = getBestResult(location != null ? location.getTime() : 0L);
            if (bestResult != null) {
                this.lastLocation = bestResult;
            }
        }
    }

    private Location getBestResult(long j) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void publishLocation(boolean z) {
        if (z) {
            GeoCoderTask.execute(this.context, this);
            this.listener.onLocationUpdate(this.lastLocation);
        } else {
            this.listener.onLocationUnchanged(this.lastLocation);
            if (GeoCoderTask.isHasBeenExecuted()) {
                return;
            }
            scheduleSingleLocationUpdate(true);
        }
    }

    private class LocationListenerImpl implements LocationListener {
        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        private LocationListenerImpl() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (LocationUtils.isBetterLocation(location, LocationManagerMonitor.this.lastLocation)) {
                LocationManagerMonitor.this.lastLocation = location;
                LocationManagerMonitor.this.publishLocation(true);
            } else {
                LocationManagerMonitor.this.publishLocation(false);
            }
        }
    }
}
