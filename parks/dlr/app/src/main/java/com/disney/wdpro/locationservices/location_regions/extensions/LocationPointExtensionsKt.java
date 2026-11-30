package com.disney.wdpro.locationservices.location_regions.extensions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"distance", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "otherPoint", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LocationPointExtensionsKt {
    public static final double distance(@NotNull Coordinates coordinates, @NotNull Coordinates coordinates2) {
        Intrinsics.checkNotNullParameter(coordinates, "<this>");
        Intrinsics.checkNotNullParameter(coordinates2, "otherPoint");
        return Math.hypot(coordinates.getLongitude() - coordinates2.getLongitude(), coordinates.getLatitude() - coordinates2.getLatitude());
    }
}
