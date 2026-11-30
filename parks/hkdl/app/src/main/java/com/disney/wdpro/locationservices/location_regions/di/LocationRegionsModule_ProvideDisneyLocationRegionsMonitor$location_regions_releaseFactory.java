package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideDisneyLocationRegionsMonitor$location_regions_releaseFactory implements e<DisneyLocationRegionsMonitor> {
    private final j<DisneyLocationRegionsMonitorImpl> disneyLocationRegionsMonitorImplProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideDisneyLocationRegionsMonitor$location_regions_releaseFactory(LocationRegionsModule locationRegionsModule, j<DisneyLocationRegionsMonitorImpl> jVar) {
        this.module = locationRegionsModule;
        this.disneyLocationRegionsMonitorImplProvider = jVar;
    }

    public static LocationRegionsModule_ProvideDisneyLocationRegionsMonitor$location_regions_releaseFactory create(LocationRegionsModule locationRegionsModule, j<DisneyLocationRegionsMonitorImpl> jVar) {
        return new LocationRegionsModule_ProvideDisneyLocationRegionsMonitor$location_regions_releaseFactory(locationRegionsModule, jVar);
    }

    public static DisneyLocationRegionsMonitor provideDisneyLocationRegionsMonitor$location_regions_release(LocationRegionsModule locationRegionsModule, DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl) {
        return (DisneyLocationRegionsMonitor) i.e(locationRegionsModule.provideDisneyLocationRegionsMonitor$location_regions_release(disneyLocationRegionsMonitorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationRegionsMonitor m399get() {
        return provideDisneyLocationRegionsMonitor$location_regions_release(this.module, (DisneyLocationRegionsMonitorImpl) this.disneyLocationRegionsMonitorImplProvider.get());
    }
}
