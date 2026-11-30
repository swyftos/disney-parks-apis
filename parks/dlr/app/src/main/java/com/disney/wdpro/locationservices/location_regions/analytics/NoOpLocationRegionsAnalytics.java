package com.disney.wdpro.locationservices.location_regions.analytics;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/NoOpLocationRegionsAnalytics;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "<init>", "()V", "trackLocationServicesStarted", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "permissionStatus", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NoOpLocationRegionsAnalytics implements LocationRegionsAnalytics {
    @Override // com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics
    public void trackLocationServicesStarted(@NotNull LocationRegionAnalyticConstants.Values.PermissionStatus permissionStatus) {
        Intrinsics.checkNotNullParameter(permissionStatus, "permissionStatus");
    }
}
