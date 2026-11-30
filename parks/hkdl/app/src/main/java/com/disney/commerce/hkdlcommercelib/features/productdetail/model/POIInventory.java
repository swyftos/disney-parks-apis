package com.disney.commerce.hkdlcommercelib.features.productdetail.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.ui.POIType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/model/POIInventory;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "type", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;", "timeslots", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/model/POIShowtime;", "<init>", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;Ljava/util/List;)V", "getPoiCode", "()Ljava/lang/String;", "getType", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;", "getTimeslots", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class POIInventory {
    public static final int $stable = 8;
    private final String poiCode;
    private final List<POIShowtime> timeslots;
    private final POIType type;

    public POIInventory(String str, POIType pOIType, List<POIShowtime> list) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(list, "timeslots");
        this.poiCode = str;
        this.type = pOIType;
        this.timeslots = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ POIInventory copy$default(POIInventory pOIInventory, String str, POIType pOIType, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pOIInventory.poiCode;
        }
        if ((i & 2) != 0) {
            pOIType = pOIInventory.type;
        }
        if ((i & 4) != 0) {
            list = pOIInventory.timeslots;
        }
        return pOIInventory.copy(str, pOIType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final POIType getType() {
        return this.type;
    }

    public final List<POIShowtime> component3() {
        return this.timeslots;
    }

    public final POIInventory copy(String poiCode, POIType type, List<POIShowtime> timeslots) {
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(timeslots, "timeslots");
        return new POIInventory(poiCode, type, timeslots);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POIInventory)) {
            return false;
        }
        POIInventory pOIInventory = (POIInventory) other;
        return Intrinsics.areEqual(this.poiCode, pOIInventory.poiCode) && this.type == pOIInventory.type && Intrinsics.areEqual(this.timeslots, pOIInventory.timeslots);
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<POIShowtime> getTimeslots() {
        return this.timeslots;
    }

    public final POIType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.poiCode.hashCode() * 31;
        POIType pOIType = this.type;
        return ((iHashCode + (pOIType == null ? 0 : pOIType.hashCode())) * 31) + this.timeslots.hashCode();
    }

    public String toString() {
        return "POIInventory(poiCode=" + this.poiCode + ", type=" + this.type + ", timeslots=" + this.timeslots + ")";
    }

    public /* synthetic */ POIInventory(String str, POIType pOIType, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : pOIType, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
