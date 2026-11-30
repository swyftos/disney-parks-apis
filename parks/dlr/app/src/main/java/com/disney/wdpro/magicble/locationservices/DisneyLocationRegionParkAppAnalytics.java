package com.disney.wdpro.magicble.locationservices;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionAnalyticConstants;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/magicble/locationservices/DisneyLocationRegionParkAppAnalytics;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalytics;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;", "permissionStatus", "", "trackLocationServicesStarted", "(Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;)V", "Lcom/disney/wdpro/analytics/o;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationRegionParkAppAnalytics implements LocationRegionsAnalytics {

    @NotNull
    private final o crashHelper;

    @Inject
    public DisneyLocationRegionParkAppAnalytics(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    public void trackLocationServicesStarted(@NotNull LocationRegionAnalyticConstants.Values.PermissionStatus permissionStatus) {
        Intrinsics.checkNotNullParameter(permissionStatus, "permissionStatus");
        this.crashHelper.recordCustomEvent(LocationRegionAnalyticConstants.INSTANCE.getEVENT_TYPE(), LocationRegionAnalyticConstants.Events.INSTANCE.getLOCATION_SERVICES_STARTED(), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(LocationRegionAnalyticConstants.Attributes.INSTANCE.getLOCATION_PERMISSION_STATUS(), permissionStatus)}));
    }
}
