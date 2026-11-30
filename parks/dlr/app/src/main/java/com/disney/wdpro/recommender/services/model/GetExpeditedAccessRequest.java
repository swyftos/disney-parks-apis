package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetExpeditedAccessRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.FACILITY_IDS, "<init>", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFacilityIds", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "component3", "copy", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/GetExpeditedAccessRequest;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetExpeditedAccessRequest {

    @NotNull
    private final String[] facilityIds;

    @NotNull
    private final String[] guestIds;

    @NotNull
    private final String parkId;

    public GetExpeditedAccessRequest(@NotNull String str, @NotNull String[] strArr, @NotNull String[] strArr2) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(strArr2, RecommenderServiceConstants.FACILITY_IDS);
        this.parkId = str;
        this.guestIds = strArr;
        this.facilityIds = strArr2;
    }

    public static /* synthetic */ GetExpeditedAccessRequest copy$default(GetExpeditedAccessRequest getExpeditedAccessRequest, String str, String[] strArr, String[] strArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getExpeditedAccessRequest.parkId;
        }
        if ((i & 2) != 0) {
            strArr = getExpeditedAccessRequest.guestIds;
        }
        if ((i & 4) != 0) {
            strArr2 = getExpeditedAccessRequest.facilityIds;
        }
        return getExpeditedAccessRequest.copy(str, strArr, strArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @NotNull
    public final GetExpeditedAccessRequest copy(@NotNull String parkId, @NotNull String[] guestIds, @NotNull String[] facilityIds) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(facilityIds, RecommenderServiceConstants.FACILITY_IDS);
        return new GetExpeditedAccessRequest(parkId, guestIds, facilityIds);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetExpeditedAccessRequest))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetExpeditedAccessRequest");
            GetExpeditedAccessRequest getExpeditedAccessRequest = (GetExpeditedAccessRequest) other;
            if (Intrinsics.areEqual(this.parkId, getExpeditedAccessRequest.parkId) && Arrays.equals(this.guestIds, getExpeditedAccessRequest.guestIds) && Arrays.equals(this.facilityIds, getExpeditedAccessRequest.facilityIds)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @NotNull
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return o.b(new Object[]{this.parkId, this.guestIds, this.facilityIds});
    }

    @NotNull
    public String toString() {
        return "{parkId: " + this.parkId + ", guestIds: " + this.guestIds + ", facilityIds: " + this.facilityIds + "}";
    }
}
