package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJF\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.DATE, RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.FACILITY_IDS, "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getDate", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFacilityIds", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityRequest;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GeniePlusEligibilityRequest {

    @NotNull
    private final String date;

    @Nullable
    private final String[] facilityIds;

    @Nullable
    private final String[] guestIds;

    @NotNull
    private final String parkId;

    public GeniePlusEligibilityRequest(@NotNull String str, @NotNull String str2, @Nullable String[] strArr, @Nullable String[] strArr2) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.DATE);
        this.parkId = str;
        this.date = str2;
        this.guestIds = strArr;
        this.facilityIds = strArr2;
    }

    public static /* synthetic */ GeniePlusEligibilityRequest copy$default(GeniePlusEligibilityRequest geniePlusEligibilityRequest, String str, String str2, String[] strArr, String[] strArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geniePlusEligibilityRequest.parkId;
        }
        if ((i & 2) != 0) {
            str2 = geniePlusEligibilityRequest.date;
        }
        if ((i & 4) != 0) {
            strArr = geniePlusEligibilityRequest.guestIds;
        }
        if ((i & 8) != 0) {
            strArr2 = geniePlusEligibilityRequest.facilityIds;
        }
        return geniePlusEligibilityRequest.copy(str, str2, strArr, strArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @NotNull
    public final GeniePlusEligibilityRequest copy(@NotNull String parkId, @NotNull String date, @Nullable String[] guestIds, @Nullable String[] facilityIds) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        return new GeniePlusEligibilityRequest(parkId, date, guestIds, facilityIds);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GeniePlusEligibilityRequest))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GeniePlusEligibilityRequest");
            GeniePlusEligibilityRequest geniePlusEligibilityRequest = (GeniePlusEligibilityRequest) other;
            if (Intrinsics.areEqual(this.parkId, geniePlusEligibilityRequest.parkId) && Intrinsics.areEqual(this.date, geniePlusEligibilityRequest.date) && Arrays.equals(this.guestIds, geniePlusEligibilityRequest.guestIds) && Arrays.equals(this.facilityIds, geniePlusEligibilityRequest.facilityIds)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @Nullable
    public final String[] getFacilityIds() {
        return this.facilityIds;
    }

    @Nullable
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        return o.b(new Object[]{this.parkId, this.date, this.guestIds, this.facilityIds});
    }

    @NotNull
    public String toString() {
        return "{parkId: " + this.parkId + ", date: " + this.date + ", guestIds: " + this.guestIds + ", facilityIds: " + this.facilityIds + "}";
    }

    public /* synthetic */ GeniePlusEligibilityRequest(String str, String str2, String[] strArr, String[] strArr2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : strArr, (i & 8) != 0 ? null : strArr2);
    }
}
