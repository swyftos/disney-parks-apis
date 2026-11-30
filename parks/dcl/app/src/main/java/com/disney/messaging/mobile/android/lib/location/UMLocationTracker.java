package com.disney.messaging.mobile.android.lib.location;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.disney.messaging.mobile.android.lib.config.ContextProvider;
import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.util.LocationErrorInjector;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class UMLocationTracker implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private List<Callback<Location>> callbacks;
    private ContextProvider contextProvider;
    private LocationErrorInjector errorInjector;
    protected Location mCurrentLocation;
    protected FusedLocationProviderClient mFusedLocationClient;
    private GoogleApiClient mGoogleApiClient;
    private LocationCallback mLocationCallback;
    protected LocationRequest mLocationRequest;
    protected boolean mRequestingLocationUpdates;
    private SettingsProvider settingsProvider;

    public UMLocationTracker(ContextProvider contextProvider, SettingsProvider settingsProvider, LocationErrorInjector locationErrorInjector) {
        this.contextProvider = contextProvider;
        this.settingsProvider = settingsProvider;
        this.errorInjector = locationErrorInjector;
        Context applicationContext = contextProvider.getApplicationContext();
        this.mGoogleApiClient = new GoogleApiClient.Builder(applicationContext).addConnectionCallbacks(this).addOnConnectionFailedListener(this).addApi(LocationServices.API).build();
        this.mFusedLocationClient = LocationServices.getFusedLocationProviderClient(applicationContext);
        createLocationRequest();
        this.mLocationCallback = new LocationCallback() { // from class: com.disney.messaging.mobile.android.lib.location.UMLocationTracker.1
            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(LocationResult locationResult) {
                super.onLocationResult(locationResult);
                if (locationResult != null) {
                    UMLocationTracker uMLocationTracker = UMLocationTracker.this;
                    uMLocationTracker.mCurrentLocation = uMLocationTracker.getLocationObfuscatedIfNeeded(locationResult.getLastLocation());
                    UmLog.status("onLocationResult -> New Location: " + UMLocationTracker.this.mCurrentLocation.toString(), new Object[0]);
                }
            }

            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationAvailability(LocationAvailability locationAvailability) {
                super.onLocationAvailability(locationAvailability);
                if (locationAvailability.isLocationAvailable()) {
                    UmLog.status("onLocationAvailability->Location is available", new Object[0]);
                } else {
                    UmLog.status("onLocationAvailability->Location is not available", new Object[0]);
                }
            }
        };
        this.mRequestingLocationUpdates = false;
        this.callbacks = new ArrayList();
    }

    public synchronized Location getCurrentLocation() {
        return this.mCurrentLocation;
    }

    public synchronized void startFetchingLocation() {
        refreshLocationFetch();
    }

    private void refreshLocationFetch() {
        if (this.settingsProvider.isLocationServiceEnabled()) {
            UmLog.status("Location services enabled", new Object[0]);
            if (this.mGoogleApiClient.isConnected()) {
                UmLog.status("Location Client already connected", new Object[0]);
                performLocationFetchingTask();
                return;
            } else {
                if (this.mGoogleApiClient.isConnecting()) {
                    return;
                }
                UmLog.status("Connecting Location Client", new Object[0]);
                this.mGoogleApiClient.connect();
                return;
            }
        }
        UmLog.status("Location services disabled", new Object[0]);
    }

    private void performLocationFetchingTask() {
        if (this.mCurrentLocation == null) {
            this.mCurrentLocation = getLastLocation();
        }
        if (this.mRequestingLocationUpdates) {
            return;
        }
        startLocationUpdates();
    }

    private Location getLastLocation() {
        return getLocationObfuscatedIfNeeded(LocationServices.FusedLocationApi.getLastLocation(this.mGoogleApiClient));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Location getLocationObfuscatedIfNeeded(Location location) {
        int locationObfuscationMeters;
        return (!this.settingsProvider.isLocationServiceFuzzEnabled() || (locationObfuscationMeters = this.settingsProvider.getLocationObfuscationMeters()) <= 0 || location == null) ? location : this.errorInjector.injectError(location, locationObfuscationMeters);
    }

    public synchronized void stopFetchingLocation() {
        stopLocationUpdates();
    }

    private void stopLocationUpdates() {
        UmLog.status("Disconnect Location Client", new Object[0]);
        this.mGoogleApiClient.disconnect();
        this.mFusedLocationClient.removeLocationUpdates(this.mLocationCallback);
    }

    private void startLocationUpdates() {
        if (ContextCompat.checkSelfPermission(this.contextProvider.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(this.contextProvider.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            UmLog.status("requestLocationUpdates", new Object[0]);
            this.mFusedLocationClient.requestLocationUpdates(this.mLocationRequest, this.mLocationCallback, Looper.myLooper());
            this.mRequestingLocationUpdates = true;
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public void onConnected(Bundle bundle) {
        UmLog.status("Location client connected", new Object[0]);
        performLocationFetchingTask();
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        UmLog.status("Location client suspended, cause: %d", Integer.valueOf(i));
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult) {
        UmLog.warning("Location client connection failed", new Object[0]);
    }

    protected void createLocationRequest() {
        LocationRequest locationRequest = new LocationRequest();
        this.mLocationRequest = locationRequest;
        locationRequest.setInterval(60000L);
        this.mLocationRequest.setFastestInterval(30000L);
        this.mLocationRequest.setPriority(102);
    }
}
