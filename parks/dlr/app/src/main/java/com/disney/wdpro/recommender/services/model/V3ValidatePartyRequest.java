package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JJ\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\b\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyRequest;", "", RecommenderServiceConstants.GUEST_IDS, "", "", RecommenderServiceConstants.DATE, RecommenderServiceConstants.PARK_ID, RecommenderServiceConstants.PRIMARY_GUEST_ID, RecommenderServiceConstants.IS_PARK_HOPPING, "", "<init>", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getDate", "()Ljava/lang/String;", "getParkId", "getPrimaryGuestId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyRequest;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3ValidatePartyRequest {

    @NotNull
    private final String date;

    @NotNull
    private final String[] guestIds;

    @Nullable
    private final Boolean isParkHopping;

    @NotNull
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    public V3ValidatePartyRequest(@NotNull String[] strArr, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.PARK_ID);
        this.guestIds = strArr;
        this.date = str;
        this.parkId = str2;
        this.primaryGuestId = str3;
        this.isParkHopping = bool;
    }

    public static /* synthetic */ V3ValidatePartyRequest copy$default(V3ValidatePartyRequest v3ValidatePartyRequest, String[] strArr, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = v3ValidatePartyRequest.guestIds;
        }
        if ((i & 2) != 0) {
            str = v3ValidatePartyRequest.date;
        }
        if ((i & 4) != 0) {
            str2 = v3ValidatePartyRequest.parkId;
        }
        if ((i & 8) != 0) {
            str3 = v3ValidatePartyRequest.primaryGuestId;
        }
        if ((i & 16) != 0) {
            bool = v3ValidatePartyRequest.isParkHopping;
        }
        Boolean bool2 = bool;
        String str4 = str2;
        return v3ValidatePartyRequest.copy(strArr, str, str4, str3, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsParkHopping() {
        return this.isParkHopping;
    }

    @NotNull
    public final V3ValidatePartyRequest copy(@NotNull String[] guestIds, @NotNull String date, @NotNull String parkId, @Nullable String primaryGuestId, @Nullable Boolean isParkHopping) {
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        return new V3ValidatePartyRequest(guestIds, date, parkId, primaryGuestId, isParkHopping);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3ValidatePartyRequest)) {
            return false;
        }
        V3ValidatePartyRequest v3ValidatePartyRequest = (V3ValidatePartyRequest) other;
        return Intrinsics.areEqual(this.guestIds, v3ValidatePartyRequest.guestIds) && Intrinsics.areEqual(this.date, v3ValidatePartyRequest.date) && Intrinsics.areEqual(this.parkId, v3ValidatePartyRequest.parkId) && Intrinsics.areEqual(this.primaryGuestId, v3ValidatePartyRequest.primaryGuestId) && Intrinsics.areEqual(this.isParkHopping, v3ValidatePartyRequest.isParkHopping);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    public int hashCode() {
        int iHashCode = ((((Arrays.hashCode(this.guestIds) * 31) + this.date.hashCode()) * 31) + this.parkId.hashCode()) * 31;
        String str = this.primaryGuestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isParkHopping;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isParkHopping() {
        return this.isParkHopping;
    }

    @NotNull
    public String toString() {
        return "V3ValidatePartyRequest(guestIds=" + Arrays.toString(this.guestIds) + ", date=" + this.date + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", isParkHopping=" + this.isParkHopping + ")";
    }

    public /* synthetic */ V3ValidatePartyRequest(String[] strArr, String str, String str2, String str3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool);
    }
}
