package com.disney.wdpro.locationservices.location_regions.commons.models;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/models/ExteriorRing;", C4Constants.LogDomain.DEFAULT, "interiorRings", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/InteriorRing;", "<init>", "(Ljava/util/List;)V", "getInteriorRings", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ExteriorRing {
    private final List<InteriorRing> interiorRings;

    public ExteriorRing(List<InteriorRing> list) {
        Intrinsics.checkNotNullParameter(list, "interiorRings");
        this.interiorRings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExteriorRing copy$default(ExteriorRing exteriorRing, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = exteriorRing.interiorRings;
        }
        return exteriorRing.copy(list);
    }

    public final List<InteriorRing> component1() {
        return this.interiorRings;
    }

    public final ExteriorRing copy(List<InteriorRing> interiorRings) {
        Intrinsics.checkNotNullParameter(interiorRings, "interiorRings");
        return new ExteriorRing(interiorRings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExteriorRing) && Intrinsics.areEqual(this.interiorRings, ((ExteriorRing) other).interiorRings);
    }

    public final List<InteriorRing> getInteriorRings() {
        return this.interiorRings;
    }

    public int hashCode() {
        return this.interiorRings.hashCode();
    }

    public String toString() {
        return "ExteriorRing(interiorRings=" + this.interiorRings + ")";
    }
}
