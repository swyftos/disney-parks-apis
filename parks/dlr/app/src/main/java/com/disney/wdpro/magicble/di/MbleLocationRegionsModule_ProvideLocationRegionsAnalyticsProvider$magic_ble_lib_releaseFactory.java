package com.disney.wdpro.magicble.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import com.disney.wdpro.magicble.locationservices.DisneyLocationRegionParkAppAnalytics;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleLocationRegionsModule_ProvideLocationRegionsAnalyticsProvider$magic_ble_lib_releaseFactory implements e<LocationRegionsAnalyticsProvider> {
    private final j<DisneyLocationRegionParkAppAnalytics> analyticsProvider;
    private final MbleLocationRegionsModule module;

    private MbleLocationRegionsModule_ProvideLocationRegionsAnalyticsProvider$magic_ble_lib_releaseFactory(MbleLocationRegionsModule mbleLocationRegionsModule, j<DisneyLocationRegionParkAppAnalytics> jVar) {
        this.module = mbleLocationRegionsModule;
        this.analyticsProvider = jVar;
    }

    public static MbleLocationRegionsModule_ProvideLocationRegionsAnalyticsProvider$magic_ble_lib_releaseFactory create(MbleLocationRegionsModule mbleLocationRegionsModule, j<DisneyLocationRegionParkAppAnalytics> jVar) {
        return new MbleLocationRegionsModule_ProvideLocationRegionsAnalyticsProvider$magic_ble_lib_releaseFactory(mbleLocationRegionsModule, jVar);
    }

    public static LocationRegionsAnalyticsProvider provideLocationRegionsAnalyticsProvider$magic_ble_lib_release(MbleLocationRegionsModule mbleLocationRegionsModule, DisneyLocationRegionParkAppAnalytics disneyLocationRegionParkAppAnalytics) {
        return (LocationRegionsAnalyticsProvider) i.e(mbleLocationRegionsModule.provideLocationRegionsAnalyticsProvider$magic_ble_lib_release(disneyLocationRegionParkAppAnalytics));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsAnalyticsProvider m18get() {
        return provideLocationRegionsAnalyticsProvider$magic_ble_lib_release(this.module, (DisneyLocationRegionParkAppAnalytics) this.analyticsProvider.get());
    }
}
