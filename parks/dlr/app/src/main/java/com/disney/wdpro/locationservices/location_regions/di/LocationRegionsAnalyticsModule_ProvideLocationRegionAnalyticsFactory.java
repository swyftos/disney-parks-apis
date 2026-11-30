package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import com.google.common.base.p;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory implements e<LocationRegionsAnalytics> {
    private final j<p<LocationRegionsAnalyticsProvider>> locationRegionsAnalyticsProvider;
    private final LocationRegionsAnalyticsModule module;

    private LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<p<LocationRegionsAnalyticsProvider>> jVar) {
        this.module = locationRegionsAnalyticsModule;
        this.locationRegionsAnalyticsProvider = jVar;
    }

    public static LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory create(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<p<LocationRegionsAnalyticsProvider>> jVar) {
        return new LocationRegionsAnalyticsModule_ProvideLocationRegionAnalyticsFactory(locationRegionsAnalyticsModule, jVar);
    }

    public static LocationRegionsAnalytics provideLocationRegionAnalytics(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, p<LocationRegionsAnalyticsProvider> pVar) {
        return (LocationRegionsAnalytics) i.e(locationRegionsAnalyticsModule.provideLocationRegionAnalytics(pVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsAnalytics m124get() {
        return provideLocationRegionAnalytics(this.module, (p) this.locationRegionsAnalyticsProvider.get());
    }
}
