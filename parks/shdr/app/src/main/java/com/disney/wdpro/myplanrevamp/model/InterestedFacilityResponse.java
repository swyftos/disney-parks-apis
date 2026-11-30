package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityResponse;", "Ljava/io/Serializable;", "code", "", "success", "", "data", "Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;)V", "getCode", "()Ljava/lang/String;", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getData", "()Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/InterestedFacility;)Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityResponse;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InterestedFacilityResponse implements Serializable {
    private final String code;
    private final InterestedFacility data;
    private final Boolean success;

    public InterestedFacilityResponse(String str, Boolean bool, InterestedFacility interestedFacility) {
        this.code = str;
        this.success = bool;
        this.data = interestedFacility;
    }

    public static /* synthetic */ InterestedFacilityResponse copy$default(InterestedFacilityResponse interestedFacilityResponse, String str, Boolean bool, InterestedFacility interestedFacility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interestedFacilityResponse.code;
        }
        if ((i & 2) != 0) {
            bool = interestedFacilityResponse.success;
        }
        if ((i & 4) != 0) {
            interestedFacility = interestedFacilityResponse.data;
        }
        return interestedFacilityResponse.copy(str, bool, interestedFacility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InterestedFacility getData() {
        return this.data;
    }

    public final InterestedFacilityResponse copy(String code, Boolean success, InterestedFacility data) {
        return new InterestedFacilityResponse(code, success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterestedFacilityResponse)) {
            return false;
        }
        InterestedFacilityResponse interestedFacilityResponse = (InterestedFacilityResponse) other;
        return Intrinsics.areEqual(this.code, interestedFacilityResponse.code) && Intrinsics.areEqual(this.success, interestedFacilityResponse.success) && Intrinsics.areEqual(this.data, interestedFacilityResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final InterestedFacility getData() {
        return this.data;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        InterestedFacility interestedFacility = this.data;
        return iHashCode2 + (interestedFacility != null ? interestedFacility.hashCode() : 0);
    }

    public String toString() {
        return "InterestedFacilityResponse(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ")";
    }
}
