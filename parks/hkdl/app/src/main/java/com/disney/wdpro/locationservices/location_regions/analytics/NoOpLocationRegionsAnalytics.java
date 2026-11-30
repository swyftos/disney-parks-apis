package com.disney.wdpro.locationservices.location_regions.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/NoOpLocationRegionsAnalytics;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "<init>", "()V", "trackLocationServicesStarted", C4Constants.LogDomain.DEFAULT, "permissionStatus", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NoOpLocationRegionsAnalytics implements LocationRegionsAnalytics {
    @Override // com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics
    public void trackLocationServicesStarted(LocationRegionAnalyticConstants.Values.PermissionStatus permissionStatus) {
        Intrinsics.checkNotNullParameter(permissionStatus, "permissionStatus");
    }
}
