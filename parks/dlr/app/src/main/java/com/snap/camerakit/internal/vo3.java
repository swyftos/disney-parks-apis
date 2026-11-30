package com.snap.camerakit.internal;

import android.location.Location;
import com.looksery.sdk.DeviceLocationTracker;
import com.looksery.sdk.domain.LocationTrackingParameters;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vo3 implements DeviceLocationTracker {
    public final /* synthetic */ zl4 a;

    public vo3(zl4 zl4Var) {
        this.a = zl4Var;
    }

    public final Location getLocation() {
        return (Location) this.a.b.get();
    }

    public final void start(LocationTrackingParameters locationTrackingParameters) {
        vc0.j(locationTrackingParameters, "locationTrackingParameters");
        fu0.a.a("DefaultGeoDataProcessor", "try get location with locationTrackingParameters = " + locationTrackingParameters, new Object[0]);
        this.a.a.a(new pg2(locationTrackingParameters.getLocationUpdateIntervalMillis(), locationTrackingParameters.getDistanceFilterMeters()));
    }

    public final void stop() {
        fu0.a.a("DefaultGeoDataProcessor", "try to stop location updating", new Object[0]);
        this.a.a.a(cr2.a);
    }
}
