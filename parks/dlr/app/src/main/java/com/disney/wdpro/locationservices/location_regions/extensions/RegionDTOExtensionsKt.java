package com.disney.wdpro.locationservices.location_regions.extensions;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.CoordinatesKt;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.LatLongRect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"getBoundingRect", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/LatLongRect;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getClosestDistanceToLocation", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location", "Landroid/location/Location;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegionDTOExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionDTOExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/RegionDTOExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n1563#2:21\n1634#2,3:22\n2783#2,7:25\n1563#2:32\n1634#2,3:33\n*S KotlinDebug\n*F\n+ 1 RegionDTOExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/RegionDTOExtensionsKt\n*L\n9#1:21\n9#1:22,3\n10#1:25,7\n15#1:32\n15#1:33,3\n*E\n"})
public final class RegionDTOExtensionsKt {
    @Nullable
    public static final LatLongRect getBoundingRect(@NotNull Collection<RegionDTO> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<RegionDTO> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(GeoPolygonExtensionsKt.getEnclosingRect(((RegionDTO) it.next()).getGeoPolygon()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = ((LatLongRect) next).union((LatLongRect) it2.next());
        }
        return (LatLongRect) next;
    }

    public static final double getClosestDistanceToLocation(@NotNull Collection<RegionDTO> collection, @NotNull Location location) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(location, "location");
        Collection<RegionDTO> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            Circle boundingCircle = GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location.getProvider());
            arrayList.add(Double.valueOf(((double) location.distanceTo(CoordinatesKt.toLocation(boundingCircle.getCenterPoint(), location.getProvider()))) - boundingCircle.getRadius()));
        }
        Double dMinOrNull = CollectionsKt.minOrNull(arrayList);
        if (dMinOrNull != null) {
            return dMinOrNull.doubleValue();
        }
        return 0.0d;
    }
}
