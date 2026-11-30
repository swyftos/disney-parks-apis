package com.disney.wdpro.facilityui.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIAnalyticsTracker_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;

    public FacilityUIAnalyticsTracker_Factory(Provider<AnalyticsHelper> provider, Provider<LocationMonitor> provider2) {
        this.analyticsHelperProvider = provider;
        this.locationMonitorProvider = provider2;
    }

    public static FacilityUIAnalyticsTracker_Factory create(Provider<AnalyticsHelper> provider, Provider<LocationMonitor> provider2) {
        return new FacilityUIAnalyticsTracker_Factory(provider, provider2);
    }

    public static FacilityUIAnalyticsTracker newFacilityUIAnalyticsTracker(AnalyticsHelper analyticsHelper, LocationMonitor locationMonitor) {
        return new FacilityUIAnalyticsTracker(analyticsHelper, locationMonitor);
    }

    public static FacilityUIAnalyticsTracker provideInstance(Provider<AnalyticsHelper> provider, Provider<LocationMonitor> provider2) {
        return new FacilityUIAnalyticsTracker(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityUIAnalyticsTracker get() {
        return provideInstance(this.analyticsHelperProvider, this.locationMonitorProvider);
    }
}
