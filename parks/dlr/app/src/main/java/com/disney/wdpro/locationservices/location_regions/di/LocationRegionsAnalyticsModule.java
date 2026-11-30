package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsEventHandler;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import com.disney.wdpro.locationservices.location_regions.analytics.NoOpLocationRegionsAnalytics;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import com.google.common.base.p;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsAnalyticsModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsProvider;", "locationRegionsAnalyticsProvider", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "provideLocationRegionAnalytics", "(Lcom/google/common/base/p;)Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsEventHandler;", "disneyAnalyticsEventHandler", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "provideAnalyticEventHandler", "(Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsEventHandler;)Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsAnalyticsModule {

    @NotNull
    public static final String LOCATION_REGIONS_ANALYTICS = "LOCATION_REGIONS_ANALYTICS";

    @NotNull
    public final DisneyLocationEventHandler provideAnalyticEventHandler(@NotNull LocationRegionsAnalyticsEventHandler disneyAnalyticsEventHandler) {
        Intrinsics.checkNotNullParameter(disneyAnalyticsEventHandler, "disneyAnalyticsEventHandler");
        return disneyAnalyticsEventHandler;
    }

    @NotNull
    public final LocationRegionsAnalytics provideLocationRegionAnalytics(@Named(LOCATION_REGIONS_ANALYTICS) @NotNull p<LocationRegionsAnalyticsProvider> locationRegionsAnalyticsProvider) {
        Intrinsics.checkNotNullParameter(locationRegionsAnalyticsProvider, "locationRegionsAnalyticsProvider");
        return locationRegionsAnalyticsProvider.d() ? ((LocationRegionsAnalyticsProvider) locationRegionsAnalyticsProvider.c()).getAnalytics() : new NoOpLocationRegionsAnalytics();
    }
}
