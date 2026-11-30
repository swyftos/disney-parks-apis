package com.go.disney.disneycruise.location;

import android.location.LocationManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class GpsConnectionHelper {
    private final LocationManager locationManager;

    @Inject
    public GpsConnectionHelper(LocationManager locationManager) {
        this.locationManager = locationManager;
    }

    public boolean isGpsEnable() {
        LocationManager locationManager = this.locationManager;
        return locationManager != null && locationManager.isProviderEnabled("gps");
    }
}
