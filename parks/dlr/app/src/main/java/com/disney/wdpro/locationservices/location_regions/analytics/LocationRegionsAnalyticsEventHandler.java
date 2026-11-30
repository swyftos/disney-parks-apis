package com.disney.wdpro.locationservices.location_regions.analytics;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsEventHandler;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "locationRegionsAnalytics", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "permissionStatusMapper", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsPermissionStatusMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsPermissionStatusMapper;)V", "logEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "event", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsAnalyticsEventHandler implements DisneyLocationEventHandler {

    @NotNull
    private final LocationRegionsAnalytics locationRegionsAnalytics;

    @NotNull
    private final LocationRegionsAnalyticsPermissionStatusMapper permissionStatusMapper;

    @Inject
    public LocationRegionsAnalyticsEventHandler(@NotNull LocationRegionsAnalytics locationRegionsAnalytics, @NotNull LocationRegionsAnalyticsPermissionStatusMapper locationRegionsAnalyticsPermissionStatusMapper) {
        Intrinsics.checkNotNullParameter(locationRegionsAnalytics, "locationRegionsAnalytics");
        Intrinsics.checkNotNullParameter(locationRegionsAnalyticsPermissionStatusMapper, "permissionStatusMapper");
        this.locationRegionsAnalytics = locationRegionsAnalytics;
        this.permissionStatusMapper = locationRegionsAnalyticsPermissionStatusMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler
    public void logEvent(@NotNull DisneyLocationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof DisneyLocationEvent.TrackingStarted) {
            this.locationRegionsAnalytics.trackLocationServicesStarted(this.permissionStatusMapper.map2(((DisneyLocationEvent.TrackingStarted) event).getPermissions()));
        }
    }
}
