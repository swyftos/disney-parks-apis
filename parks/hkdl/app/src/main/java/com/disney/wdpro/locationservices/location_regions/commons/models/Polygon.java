package com.disney.wdpro.locationservices.location_regions.commons.models;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/models/Polygon;", C4Constants.LogDomain.DEFAULT, "exteriorPoints", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "<init>", "(Ljava/util/List;)V", "getExteriorPoints", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Polygon {
    private final List<Coordinates> exteriorPoints;

    public Polygon(List<Coordinates> list) {
        Intrinsics.checkNotNullParameter(list, "exteriorPoints");
        this.exteriorPoints = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Polygon copy$default(Polygon polygon, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = polygon.exteriorPoints;
        }
        return polygon.copy(list);
    }

    public final List<Coordinates> component1() {
        return this.exteriorPoints;
    }

    public final Polygon copy(List<Coordinates> exteriorPoints) {
        Intrinsics.checkNotNullParameter(exteriorPoints, "exteriorPoints");
        return new Polygon(exteriorPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Polygon) && Intrinsics.areEqual(this.exteriorPoints, ((Polygon) other).exteriorPoints);
    }

    public final List<Coordinates> getExteriorPoints() {
        return this.exteriorPoints;
    }

    public int hashCode() {
        return this.exteriorPoints.hashCode();
    }

    public String toString() {
        return "Polygon(exteriorPoints=" + this.exteriorPoints + ")";
    }
}
