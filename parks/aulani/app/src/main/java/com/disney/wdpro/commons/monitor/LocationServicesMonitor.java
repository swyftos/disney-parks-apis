package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.commons.utils.LocationUtils;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class LocationServicesMonitor implements LocationMonitor, GoogleApiClient.ConnectionCallbacks {
    private static final String SINGLE_LOCATION_UPDATE_TAG = "scheduleSingleLocationUpdate_TAG";
    private static final int SINGLE_REQUEST_INTERVAL = 2000;
    private static final int SINGLE_REQUEST_UPDATE = 1;
    private Context context;
    private GoogleApiClient googleApiClient;
    private boolean initialized;
    private Location lastLocation;
    private LocationMonitor.LocationMonitorListener listener;
    private Map<String, LocationListenerWrapper> locationListeners = Maps.newHashMap();

    @Retention(RetentionPolicy.SOURCE)
    public @interface LocationPriority {
    }

    @Inject
    public LocationServicesMonitor(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener) {
        this.listener = locationMonitorListener;
        this.context = context;
        GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(context).addConnectionCallbacks(this).addApi(LocationServices.API).build();
        this.googleApiClient = googleApiClientBuild;
        googleApiClientBuild.connect();
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public Location getLastKnownLocation(boolean z) {
        if (z) {
            getBestLastKnownLocation();
        }
        return this.lastLocation;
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
    public void scheduleSingleLocationUpdate(boolean z) {
        if (requestLocationUpdates(z, SINGLE_LOCATION_UPDATE_TAG, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, 0.0f, 1)) {
            this.locationListeners.remove(SINGLE_LOCATION_UPDATE_TAG);
        }
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void scheduleRepeatingLocationUpdates(long j, float f, String str, boolean z) {
        Preconditions.checkNotNull(str, "tag is required");
        Preconditions.checkArgument(j >= AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, "min time millis must be at least 2000");
        Preconditions.checkArgument(f >= 2.0f, "min distance meters must be at least 2.0");
        requestLocationUpdates(z, str, j, f, null);
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void removeRepeatingLocationUpdates(String str) {
        Preconditions.checkNotNull(str, "tag is required");
        LocationListenerWrapper locationListenerWrapper = this.locationListeners.get(str);
        if (locationListenerWrapper != null) {
            if (this.googleApiClient.isConnected()) {
                LocationServices.FusedLocationApi.removeLocationUpdates(this.googleApiClient, locationListenerWrapper.getLocationListener());
            }
            this.locationListeners.remove(str);
        }
    }

    public void onConnected(Bundle bundle) {
        this.listener.onConnected();
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            if (!this.initialized) {
                init();
            }
            Location lastLocation = LocationServices.FusedLocationApi.getLastLocation(this.googleApiClient);
            if (LocationUtils.isBetterLocation(lastLocation, this.lastLocation)) {
                this.lastLocation = lastLocation;
                this.listener.onLocationUpdate(lastLocation);
            }
            for (Map.Entry<String, LocationListenerWrapper> entry : this.locationListeners.entrySet()) {
                LocationListenerWrapper value = entry.getValue();
                LocationServices.FusedLocationApi.requestLocationUpdates(this.googleApiClient, value.getLocationRequest(), value.getLocationListener());
                if (SINGLE_LOCATION_UPDATE_TAG.equals(entry.getKey())) {
                    this.locationListeners.remove(SINGLE_LOCATION_UPDATE_TAG);
                }
            }
        }
    }

    public void onConnectionSuspended(int i) {
        this.listener.onNoLocationProvider();
    }

    private void init() {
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

    private boolean requestLocationUpdates(boolean z, String str, long j, float f, Integer num) {
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION)) {
            LocationListenerWrapper locationListenerWrapper = new LocationListenerWrapper(j, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, z ? 104 : 100, f, num);
            if (this.locationListeners.containsKey(str)) {
                this.listener.onLocationAlreadyListening();
                return false;
            }
            this.locationListeners.put(str, locationListenerWrapper);
            if (this.googleApiClient.isConnected()) {
                LocationServices.FusedLocationApi.requestLocationUpdates(this.googleApiClient, locationListenerWrapper.getLocationRequest(), locationListenerWrapper.getLocationListener());
                return true;
            }
        }
        return false;
    }

    private void getBestLastKnownLocation() {
        if (PermissionsHelper.isPermissionGranted(this.context, Permissions.LOCATION) && this.googleApiClient.isConnected()) {
            Location lastLocation = LocationServices.FusedLocationApi.getLastLocation(this.googleApiClient);
            if (LocationUtils.isBetterLocation(lastLocation, this.lastLocation)) {
                this.lastLocation = lastLocation;
            }
        }
    }

    public class LocationListenerWrapper {
        protected LocationListener locationListener = createLocationListener();
        protected LocationRequest locationRequest;

        public LocationListenerWrapper(long j, long j2, int i, float f, Integer num) {
            this.locationRequest = createLocationRequest(j, j2, i, num, f);
        }

        public LocationListener getLocationListener() {
            return this.locationListener;
        }

        public LocationRequest getLocationRequest() {
            return this.locationRequest;
        }

        protected LocationListener createLocationListener() {
            return new LocationListener() { // from class: com.disney.wdpro.commons.monitor.LocationServicesMonitor$LocationListenerWrapper$$ExternalSyntheticLambda0
                public final void onLocationChanged(Location location) {
                    this.f$0.m458x5e10e2f1(location);
                }
            };
        }

        /* JADX INFO: renamed from: lambda$createLocationListener$0$com-disney-wdpro-commons-monitor-LocationServicesMonitor$LocationListenerWrapper, reason: not valid java name */
        /* synthetic */ void m458x5e10e2f1(Location location) {
            if (LocationUtils.isBetterLocation(location, LocationServicesMonitor.this.lastLocation)) {
                LocationServicesMonitor.this.lastLocation = location;
                LocationServicesMonitor.this.listener.onLocationUpdate(LocationServicesMonitor.this.lastLocation);
            } else {
                LocationServicesMonitor.this.listener.onLocationUnchanged(LocationServicesMonitor.this.lastLocation);
            }
        }

        protected LocationRequest createLocationRequest(long j, long j2, int i, Integer num, float f) {
            LocationRequest locationRequest = new LocationRequest();
            locationRequest.setInterval(j);
            locationRequest.setFastestInterval(j2);
            locationRequest.setPriority(i);
            locationRequest.setSmallestDisplacement(f);
            if (num != null) {
                locationRequest.setExpirationDuration(15000L);
                locationRequest.setNumUpdates(num.intValue());
            }
            return locationRequest;
        }
    }
}
