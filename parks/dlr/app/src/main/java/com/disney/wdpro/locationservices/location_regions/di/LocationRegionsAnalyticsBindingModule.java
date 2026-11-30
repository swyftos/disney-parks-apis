package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import javax.inject.Named;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsAnalyticsBindingModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "optionalAnalytics", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsProvider;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LocationRegionsAnalyticsBindingModule {
    @Named(LocationRegionsAnalyticsModule.LOCATION_REGIONS_ANALYTICS)
    @NotNull
    public abstract LocationRegionsAnalyticsProvider optionalAnalytics();
}
