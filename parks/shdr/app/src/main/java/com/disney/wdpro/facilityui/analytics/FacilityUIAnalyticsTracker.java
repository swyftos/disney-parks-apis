package com.disney.wdpro.facilityui.analytics;

import android.location.Location;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityUIAnalyticsTracker {
    private static final String LAT = "lat";
    private static final String LON = "long";
    private final AnalyticsHelper analyticsHelper;
    private final LocationMonitor locationMonitor;

    @Inject
    public FacilityUIAnalyticsTracker(AnalyticsHelper analyticsHelper, LocationMonitor locationMonitor) {
        this.analyticsHelper = analyticsHelper;
        this.locationMonitor = locationMonitor;
    }

    private Location getLocation() {
        Location lastKnownLocation = this.locationMonitor.getLastKnownLocation(true);
        if (lastKnownLocation != null) {
            return lastKnownLocation;
        }
        this.locationMonitor.scheduleSingleLocationUpdate(true);
        return this.locationMonitor.getLastKnownLocation(true);
    }

    public void trackAction(String str, FinderItemTrackable finderItemTrackable) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.putAll(finderItemTrackable.getTrackableAttributes());
        this.analyticsHelper.trackAction(str, defaultContext);
    }

    public void trackActionWithLocation(String str, FinderItemTrackable finderItemTrackable) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.putAll(finderItemTrackable.getTrackableAttributes());
        Location location = getLocation();
        if (location != null) {
            defaultContext.put(LAT, String.valueOf(location.getLatitude()));
            defaultContext.put(LON, String.valueOf(location.getLongitude()));
        }
        this.analyticsHelper.trackAction(str, defaultContext);
    }

    public void trackState(String str, String str2, FinderItemTrackable finderItemTrackable) {
        HashMap map = new HashMap();
        map.putAll(finderItemTrackable.getTrackableAttributes());
        this.analyticsHelper.trackStateWithSTEM(str, str2, map);
    }
}
