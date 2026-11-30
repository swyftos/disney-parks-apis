package com.disney.wdpro.locationservices.location_regions.services.models;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R%\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;", C4Constants.LogDomain.DEFAULT, "coordinates", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "type", C4Constants.LogDomain.DEFAULT, "<init>", "([[[Ljava/lang/Double;Ljava/lang/String;)V", "getCoordinates", "()[[[Ljava/lang/Double;", "[[[Ljava/lang/Double;", "getType", "()Ljava/lang/String;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "component1", "component2", "copy", "([[[Ljava/lang/Double;Ljava/lang/String;)Lcom/disney/wdpro/locationservices/location_regions/services/models/GeoPolygon;", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GeoPolygon {
    private final Double[][][] coordinates;
    private final String type;

    public GeoPolygon(Double[][][] dArr, String str) {
        Intrinsics.checkNotNullParameter(dArr, "coordinates");
        Intrinsics.checkNotNullParameter(str, "type");
        this.coordinates = dArr;
        this.type = str;
    }

    public static /* synthetic */ GeoPolygon copy$default(GeoPolygon geoPolygon, Double[][][] dArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            dArr = geoPolygon.coordinates;
        }
        if ((i & 2) != 0) {
            str = geoPolygon.type;
        }
        return geoPolygon.copy(dArr, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double[][][] getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final GeoPolygon copy(Double[][][] coordinates, String type) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GeoPolygon(coordinates, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(GeoPolygon.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.locationservices.location_regions.services.models.GeoPolygon");
        GeoPolygon geoPolygon = (GeoPolygon) other;
        return ArraysKt.contentDeepEquals(this.coordinates, geoPolygon.coordinates) && Intrinsics.areEqual(this.type, geoPolygon.type);
    }

    public final Double[][][] getCoordinates() {
        return this.coordinates;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (ArraysKt.contentDeepHashCode(this.coordinates) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "GeoPolygon(coordinates=" + Arrays.toString(this.coordinates) + ", type=" + this.type + ")";
    }
}
