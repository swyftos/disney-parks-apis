package com.disney.wdpro.locationservices.location_regions.commons.models;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toLocation", "Landroid/location/Location;", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "provider", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CoordinatesKt {
    @NotNull
    public static final Location toLocation(@NotNull Coordinates coordinates, @Nullable String str) {
        Intrinsics.checkNotNullParameter(coordinates, "<this>");
        Location location = new Location(str);
        location.setLatitude(coordinates.getLatitude());
        location.setLongitude(coordinates.getLongitude());
        return location;
    }
}
