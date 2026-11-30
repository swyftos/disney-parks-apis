package com.disney.wdpro.locationservices.location_regions.extensions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.CoordinatesKt;
import com.disney.wdpro.locationservices.location_regions.commons.models.InteriorRing;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPolygonDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.LatLongRect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0003\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\u00032\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u000b\u001a\u00020\f*\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a\f\u0010\u000f\u001a\u00020\n*\u00020\u0003H\u0002\u001a$\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0002\u001a$\u0010\u0013\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0002\u001a\u0016\u0010\u0014\u001a\u00020\u0002*\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u0015"}, d2 = {"lats", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeoPolygonDTO;", "longs", "getEnclosingRect", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/LatLongRect;", "contains", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "point", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getBoundingCircle", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Circle;", "locationProvider", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "centerPoint", "getAdditionalExceptionInfo", "latitudes", "longitudes", "hasMultiplePoints", "getRadius", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeoPolygonExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoPolygonExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/GeoPolygonExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1563#2:89\n1634#2,3:90\n1563#2:93\n1634#2,3:94\n*S KotlinDebug\n*F\n+ 1 GeoPolygonExtensions.kt\ncom/disney/wdpro/locationservices/location_regions/extensions/GeoPolygonExtensionsKt\n*L\n9#1:89\n9#1:90,3\n10#1:93\n10#1:94,3\n*E\n"})
public final class GeoPolygonExtensionsKt {
    private static final Coordinates centerPoint(GeoPolygonDTO geoPolygonDTO) {
        List<Double> listLats = lats(geoPolygonDTO);
        List<Double> listLongs = longs(geoPolygonDTO);
        if (!hasMultiplePoints(listLats, listLongs)) {
            throw new IllegalStateException("When finding the midPoint, polygon exterior points: " + getAdditionalExceptionInfo(listLats, listLongs));
        }
        List<Double> list = listLats;
        Double dMaxOrNull = CollectionsKt.maxOrNull(list);
        if (dMaxOrNull == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        double dDoubleValue = dMaxOrNull.doubleValue();
        Double dMinOrNull = CollectionsKt.minOrNull(list);
        if (dMinOrNull == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        double dDoubleValue2 = dMinOrNull.doubleValue();
        List<Double> list2 = listLongs;
        Double dMaxOrNull2 = CollectionsKt.maxOrNull(list2);
        if (dMaxOrNull2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        double dDoubleValue3 = dMaxOrNull2.doubleValue();
        Double dMinOrNull2 = CollectionsKt.minOrNull(list2);
        if (dMinOrNull2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        double dDoubleValue4 = dMinOrNull2.doubleValue();
        return new Coordinates(((dDoubleValue - dDoubleValue2) / 2.0d) + dDoubleValue2, ((dDoubleValue3 - dDoubleValue4) / 2.0d) + dDoubleValue4);
    }

    public static final boolean contains(@NotNull GeoPolygonDTO geoPolygonDTO, @NotNull Coordinates coordinates) {
        InteriorRing interiorRing;
        List<Coordinates> coordinates2;
        Coordinates coordinates3;
        Intrinsics.checkNotNullParameter(geoPolygonDTO, "<this>");
        Intrinsics.checkNotNullParameter(coordinates, "point");
        if (!getEnclosingRect(geoPolygonDTO).contains(coordinates) || (interiorRing = (InteriorRing) CollectionsKt.firstOrNull(geoPolygonDTO.getExteriorRing().getInteriorRings())) == null || (coordinates2 = interiorRing.getCoordinates()) == null || (coordinates3 = (Coordinates) CollectionsKt.lastOrNull(coordinates2)) == null) {
            return false;
        }
        boolean z = false;
        for (Coordinates coordinates4 : coordinates2) {
            boolean z2 = ((coordinates4.getLatitude() > coordinates.getLatitude() ? 1 : (coordinates4.getLatitude() == coordinates.getLatitude() ? 0 : -1)) > 0) != ((coordinates3.getLatitude() > coordinates.getLatitude() ? 1 : (coordinates3.getLatitude() == coordinates.getLatitude() ? 0 : -1)) > 0);
            boolean z3 = coordinates.getLongitude() < (((coordinates3.getLongitude() - coordinates4.getLongitude()) * (coordinates.getLatitude() - coordinates4.getLatitude())) / (coordinates3.getLatitude() - coordinates4.getLatitude())) + coordinates4.getLongitude();
            if (z2 && z3) {
                z = true;
            }
            coordinates3 = coordinates4;
        }
        return z;
    }

    private static final String getAdditionalExceptionInfo(List<Double> list, List<Double> list2) {
        if (list.isEmpty() && !list2.isEmpty()) {
            return "LATITUDES cannot be empty";
        }
        if (list2.isEmpty() && !list.isEmpty()) {
            return "LONGITUDES cannot be empty";
        }
        if (list2.isEmpty() && list.isEmpty()) {
            return "LATITUDES and LONGITUDES cannot be empty";
        }
        return "LATITUDES SIZE: " + list.size() + " and LONGITUDES SIZE: " + list2.size() + " both must me greater than 1!";
    }

    @NotNull
    public static final Circle getBoundingCircle(@NotNull GeoPolygonDTO geoPolygonDTO, @Nullable String str) {
        Intrinsics.checkNotNullParameter(geoPolygonDTO, "<this>");
        return new Circle(centerPoint(geoPolygonDTO), getRadius(geoPolygonDTO, str));
    }

    @NotNull
    public static final LatLongRect getEnclosingRect(@NotNull GeoPolygonDTO geoPolygonDTO) {
        Intrinsics.checkNotNullParameter(geoPolygonDTO, "<this>");
        List<Double> listLats = lats(geoPolygonDTO);
        List<Double> listLongs = longs(geoPolygonDTO);
        List<Double> list = listLats;
        Double dMinOrNull = CollectionsKt.minOrNull(list);
        double dDoubleValue = dMinOrNull != null ? dMinOrNull.doubleValue() : 0.0d;
        Double dMaxOrNull = CollectionsKt.maxOrNull(list);
        double dDoubleValue2 = dMaxOrNull != null ? dMaxOrNull.doubleValue() : 0.0d;
        List<Double> list2 = listLongs;
        Double dMinOrNull2 = CollectionsKt.minOrNull(list2);
        double dDoubleValue3 = dMinOrNull2 != null ? dMinOrNull2.doubleValue() : 0.0d;
        Double dMaxOrNull2 = CollectionsKt.maxOrNull(list2);
        return new LatLongRect(new Coordinates(dDoubleValue, dDoubleValue3), (dMaxOrNull2 != null ? dMaxOrNull2.doubleValue() : 0.0d) - dDoubleValue3, dDoubleValue2 - dDoubleValue);
    }

    private static final double getRadius(GeoPolygonDTO geoPolygonDTO, String str) {
        List<Coordinates> coordinates;
        Double dValueOf;
        InteriorRing interiorRing = (InteriorRing) CollectionsKt.firstOrNull(geoPolygonDTO.getExteriorRing().getInteriorRings());
        if (interiorRing == null || (coordinates = interiorRing.getCoordinates()) == null) {
            return 0.0d;
        }
        Iterator<T> it = coordinates.iterator();
        if (it.hasNext()) {
            double dDistanceTo = CoordinatesKt.toLocation((Coordinates) it.next(), str).distanceTo(CoordinatesKt.toLocation(centerPoint(geoPolygonDTO), str));
            while (it.hasNext()) {
                dDistanceTo = Math.max(dDistanceTo, CoordinatesKt.toLocation((Coordinates) it.next(), str).distanceTo(CoordinatesKt.toLocation(centerPoint(geoPolygonDTO), str)));
            }
            dValueOf = Double.valueOf(dDistanceTo);
        } else {
            dValueOf = null;
        }
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        return 0.0d;
    }

    private static final boolean hasMultiplePoints(List<Double> list, List<Double> list2) {
        return !list.isEmpty() && list.size() > 1 && !list2.isEmpty() && list2.size() > 1;
    }

    private static final List<Double> lats(GeoPolygonDTO geoPolygonDTO) {
        List<Coordinates> coordinates;
        InteriorRing interiorRing = (InteriorRing) CollectionsKt.firstOrNull(geoPolygonDTO.getExteriorRing().getInteriorRings());
        if (interiorRing == null || (coordinates = interiorRing.getCoordinates()) == null) {
            return CollectionsKt.emptyList();
        }
        List<Coordinates> list = coordinates;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Coordinates) it.next()).getLatitude()));
        }
        return arrayList;
    }

    private static final List<Double> longs(GeoPolygonDTO geoPolygonDTO) {
        List<Coordinates> coordinates;
        InteriorRing interiorRing = (InteriorRing) CollectionsKt.firstOrNull(geoPolygonDTO.getExteriorRing().getInteriorRings());
        if (interiorRing == null || (coordinates = interiorRing.getCoordinates()) == null) {
            return CollectionsKt.emptyList();
        }
        List<Coordinates> list = coordinates;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Coordinates) it.next()).getLongitude()));
        }
        return arrayList;
    }
}
