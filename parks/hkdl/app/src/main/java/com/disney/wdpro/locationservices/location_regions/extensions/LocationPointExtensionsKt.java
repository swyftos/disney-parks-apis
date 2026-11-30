package com.disney.wdpro.locationservices.location_regions.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"distance", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "otherPoint", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationPointExtensionsKt {
    public static final double distance(Coordinates coordinates, Coordinates coordinates2) {
        Intrinsics.checkNotNullParameter(coordinates, "<this>");
        Intrinsics.checkNotNullParameter(coordinates2, "otherPoint");
        return Math.hypot(coordinates.getLongitude() - coordinates2.getLongitude(), coordinates.getLatitude() - coordinates2.getLatitude());
    }
}
