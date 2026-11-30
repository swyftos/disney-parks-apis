package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopularDetailConfig_Factory implements Factory {
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<FacilityDetailsProvider> providerProvider;

    public PopularDetailConfig_Factory(Provider<FacilityDetailsProvider> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3, Provider<GeoLocationUtil> provider4) {
        this.providerProvider = provider;
        this.facilityUIManagerProvider = provider2;
        this.locationMonitorProvider = provider3;
        this.geoLocationUtilProvider = provider4;
    }

    public static PopularDetailConfig_Factory create(Provider<FacilityDetailsProvider> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3, Provider<GeoLocationUtil> provider4) {
        return new PopularDetailConfig_Factory(provider, provider2, provider3, provider4);
    }

    public static PopularDetailConfig newPopularDetailConfig(FacilityDetailsProvider facilityDetailsProvider, FacilityUIManager facilityUIManager, LocationMonitor locationMonitor, GeoLocationUtil geoLocationUtil) {
        return new PopularDetailConfig(facilityDetailsProvider, facilityUIManager, locationMonitor, geoLocationUtil);
    }

    public static PopularDetailConfig provideInstance(Provider<FacilityDetailsProvider> provider, Provider<FacilityUIManager> provider2, Provider<LocationMonitor> provider3, Provider<GeoLocationUtil> provider4) {
        return new PopularDetailConfig(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public PopularDetailConfig get() {
        return provideInstance(this.providerProvider, this.facilityUIManagerProvider, this.locationMonitorProvider, this.geoLocationUtilProvider);
    }
}
