package com.disney.wdpro.locationservices.location_regions.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.Polygon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¨\u0006\u0005"}, d2 = {"latitudes", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Polygon;", "longitudes", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPolygonExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/PolygonExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,7:1\n1563#2:8\n1634#2,3:9\n1563#2:12\n1634#2,3:13\n*S KotlinDebug\n*F\n+ 1 PolygonExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/PolygonExtensionsKt\n*L\n5#1:8\n5#1:9,3\n7#1:12\n7#1:13,3\n*E\n"})
public final class PolygonExtensionsKt {
    public static final List<Double> latitudes(Polygon polygon) {
        Intrinsics.checkNotNullParameter(polygon, "<this>");
        List<Coordinates> exteriorPoints = polygon.getExteriorPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exteriorPoints, 10));
        Iterator<T> it = exteriorPoints.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Coordinates) it.next()).getLatitude()));
        }
        return arrayList;
    }

    public static final List<Double> longitudes(Polygon polygon) {
        Intrinsics.checkNotNullParameter(polygon, "<this>");
        List<Coordinates> exteriorPoints = polygon.getExteriorPoints();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exteriorPoints, 10));
        Iterator<T> it = exteriorPoints.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Coordinates) it.next()).getLongitude()));
        }
        return arrayList;
    }
}
