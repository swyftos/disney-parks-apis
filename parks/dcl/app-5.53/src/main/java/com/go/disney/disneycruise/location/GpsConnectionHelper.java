package com.go.disney.disneycruise.location;

import android.location.LocationManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
