package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAnalyticsModule_ProvideAnalyticEventHandlerFactory implements e<DisneyLocationEventHandler> {
    private final j<LocationRegionsAnalyticsEventHandler> disneyAnalyticsEventHandlerProvider;
    private final LocationRegionsAnalyticsModule module;

    private LocationRegionsAnalyticsModule_ProvideAnalyticEventHandlerFactory(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<LocationRegionsAnalyticsEventHandler> jVar) {
        this.module = locationRegionsAnalyticsModule;
        this.disneyAnalyticsEventHandlerProvider = jVar;
    }

    public static LocationRegionsAnalyticsModule_ProvideAnalyticEventHandlerFactory create(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, j<LocationRegionsAnalyticsEventHandler> jVar) {
        return new LocationRegionsAnalyticsModule_ProvideAnalyticEventHandlerFactory(locationRegionsAnalyticsModule, jVar);
    }

    public static DisneyLocationEventHandler provideAnalyticEventHandler(LocationRegionsAnalyticsModule locationRegionsAnalyticsModule, LocationRegionsAnalyticsEventHandler locationRegionsAnalyticsEventHandler) {
        return (DisneyLocationEventHandler) i.e(locationRegionsAnalyticsModule.provideAnalyticEventHandler(locationRegionsAnalyticsEventHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventHandler m123get() {
        return provideAnalyticEventHandler(this.module, (LocationRegionsAnalyticsEventHandler) this.disneyAnalyticsEventHandlerProvider.get());
    }
}
