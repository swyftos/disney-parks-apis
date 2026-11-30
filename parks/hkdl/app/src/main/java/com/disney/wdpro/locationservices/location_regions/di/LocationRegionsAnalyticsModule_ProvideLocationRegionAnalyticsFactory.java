package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import com.google.common.base.m;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory implements e<LocationRegionsAnalytics> {
    private final j<m<LocationRegionsAnalyticsProvider>> locationRegionsAnalyticsProvider;
    private final LocationRegionsAnalyticsModule module;

    private LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<m<LocationRegionsAnalyticsProvider>> jVar) {
        this.module = locationRegionsAnalyticsModule;
        this.locationRegionsAnalyticsProvider = jVar;
    }

    public static LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory create(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<m<LocationRegionsAnalyticsProvider>> jVar) {
        return new LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory(locationRegionsAnalyticsModule, jVar);
    }

    public static LocationRegionsAnalytics provideLocationRegionAnalytics(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, m<LocationRegionsAnalyticsProvider> mVar) {
        return (LocationRegionsAnalytics) i.e(locationRegionsAnalyticsModule.provideLocationRegionAnalytics(mVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsAnalytics m386get() {
        return provideLocationRegionAnalytics(this.module, (m) this.locationRegionsAnalyticsProvider.get());
    }
}
