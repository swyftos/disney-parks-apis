package com.disney.hkdlcore.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/models/responses/Facility;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.FACILITY_ID, C4Constants.LogDomain.DEFAULT, "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getProductId", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Facility {
    public static final int $stable = 0;
    private final String facilityId;
    private final String productId;

    public Facility(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.FACILITY_ID);
        Intrinsics.checkNotNullParameter(str2, "productId");
        this.facilityId = str;
        this.productId = str2;
    }

    public static /* synthetic */ Facility copy$default(Facility facility, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facility.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = facility.productId;
        }
        return facility.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final Facility copy(String facilityId, String productId) {
        Intrinsics.checkNotNullParameter(facilityId, MethodChannelParams.FACILITY_ID);
        Intrinsics.checkNotNullParameter(productId, "productId");
        return new Facility(facilityId, productId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Facility)) {
            return false;
        }
        Facility facility = (Facility) other;
        return Intrinsics.areEqual(this.facilityId, facility.facilityId) && Intrinsics.areEqual(this.productId, facility.productId);
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (this.facilityId.hashCode() * 31) + this.productId.hashCode();
    }

    public String toString() {
        return "Facility(facilityId=" + this.facilityId + ", productId=" + this.productId + ")";
    }
}
