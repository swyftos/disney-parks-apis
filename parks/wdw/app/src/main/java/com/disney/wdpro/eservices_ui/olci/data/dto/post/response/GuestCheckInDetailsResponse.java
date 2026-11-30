package com.disney.wdpro.eservices_ui.olci.data.dto.post.response;

import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003Ju\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u00063"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/GuestCheckInDetailsResponse;", "", "commitStatus", "", "preArrivalInfoStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/PreArrivalInfoStatus;", "travelPlanAddressStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/TravelPlanAddressStatus;", "mdxProfileAddressStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/MdxProfileAddressStatus;", "settlementMethodStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/SettlementMethodStatus;", "chargeAccountDetailsStatus", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/ChargeAccountDetailsStatus;", "profileInfosStatus", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/ProfileInfoStatus;", "travelPlanSegmentBands", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/TravelPlanSegmentBandStatus;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/PreArrivalInfoStatus;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/TravelPlanAddressStatus;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/MdxProfileAddressStatus;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/SettlementMethodStatus;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/ChargeAccountDetailsStatus;Ljava/util/List;Ljava/util/List;)V", "getCommitStatus", "()Ljava/lang/String;", "getPreArrivalInfoStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/PreArrivalInfoStatus;", "getTravelPlanAddressStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/TravelPlanAddressStatus;", "getMdxProfileAddressStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/MdxProfileAddressStatus;", "getSettlementMethodStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/SettlementMethodStatus;", "getChargeAccountDetailsStatus", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/ChargeAccountDetailsStatus;", "getProfileInfosStatus", "()Ljava/util/List;", "getTravelPlanSegmentBands", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestCheckInDetailsResponse {
    public static final int $stable = 8;

    @Nullable
    private final ChargeAccountDetailsStatus chargeAccountDetailsStatus;

    @Nullable
    private final String commitStatus;

    @Nullable
    private final MdxProfileAddressStatus mdxProfileAddressStatus;

    @SerializedName("prearrivalInfoStatus")
    @Nullable
    private final PreArrivalInfoStatus preArrivalInfoStatus;

    @Nullable
    private final List<ProfileInfoStatus> profileInfosStatus;

    @SerializedName("settlementMethodstatus")
    @Nullable
    private final SettlementMethodStatus settlementMethodStatus;

    @SerializedName("travePlanAddressStatus")
    @Nullable
    private final TravelPlanAddressStatus travelPlanAddressStatus;

    @Nullable
    private final List<TravelPlanSegmentBandStatus> travelPlanSegmentBands;

    public GuestCheckInDetailsResponse(@Nullable String str, @Nullable PreArrivalInfoStatus preArrivalInfoStatus, @Nullable TravelPlanAddressStatus travelPlanAddressStatus, @Nullable MdxProfileAddressStatus mdxProfileAddressStatus, @Nullable SettlementMethodStatus settlementMethodStatus, @Nullable ChargeAccountDetailsStatus chargeAccountDetailsStatus, @Nullable List<ProfileInfoStatus> list, @Nullable List<TravelPlanSegmentBandStatus> list2) {
        this.commitStatus = str;
        this.preArrivalInfoStatus = preArrivalInfoStatus;
        this.travelPlanAddressStatus = travelPlanAddressStatus;
        this.mdxProfileAddressStatus = mdxProfileAddressStatus;
        this.settlementMethodStatus = settlementMethodStatus;
        this.chargeAccountDetailsStatus = chargeAccountDetailsStatus;
        this.profileInfosStatus = list;
        this.travelPlanSegmentBands = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestCheckInDetailsResponse copy$default(GuestCheckInDetailsResponse guestCheckInDetailsResponse, String str, PreArrivalInfoStatus preArrivalInfoStatus, TravelPlanAddressStatus travelPlanAddressStatus, MdxProfileAddressStatus mdxProfileAddressStatus, SettlementMethodStatus settlementMethodStatus, ChargeAccountDetailsStatus chargeAccountDetailsStatus, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestCheckInDetailsResponse.commitStatus;
        }
        if ((i & 2) != 0) {
            preArrivalInfoStatus = guestCheckInDetailsResponse.preArrivalInfoStatus;
        }
        if ((i & 4) != 0) {
            travelPlanAddressStatus = guestCheckInDetailsResponse.travelPlanAddressStatus;
        }
        if ((i & 8) != 0) {
            mdxProfileAddressStatus = guestCheckInDetailsResponse.mdxProfileAddressStatus;
        }
        if ((i & 16) != 0) {
            settlementMethodStatus = guestCheckInDetailsResponse.settlementMethodStatus;
        }
        if ((i & 32) != 0) {
            chargeAccountDetailsStatus = guestCheckInDetailsResponse.chargeAccountDetailsStatus;
        }
        if ((i & 64) != 0) {
            list = guestCheckInDetailsResponse.profileInfosStatus;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            list2 = guestCheckInDetailsResponse.travelPlanSegmentBands;
        }
        List list3 = list;
        List list4 = list2;
        SettlementMethodStatus settlementMethodStatus2 = settlementMethodStatus;
        ChargeAccountDetailsStatus chargeAccountDetailsStatus2 = chargeAccountDetailsStatus;
        return guestCheckInDetailsResponse.copy(str, preArrivalInfoStatus, travelPlanAddressStatus, mdxProfileAddressStatus, settlementMethodStatus2, chargeAccountDetailsStatus2, list3, list4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommitStatus() {
        return this.commitStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PreArrivalInfoStatus getPreArrivalInfoStatus() {
        return this.preArrivalInfoStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TravelPlanAddressStatus getTravelPlanAddressStatus() {
        return this.travelPlanAddressStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MdxProfileAddressStatus getMdxProfileAddressStatus() {
        return this.mdxProfileAddressStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SettlementMethodStatus getSettlementMethodStatus() {
        return this.settlementMethodStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ChargeAccountDetailsStatus getChargeAccountDetailsStatus() {
        return this.chargeAccountDetailsStatus;
    }

    @Nullable
    public final List<ProfileInfoStatus> component7() {
        return this.profileInfosStatus;
    }

    @Nullable
    public final List<TravelPlanSegmentBandStatus> component8() {
        return this.travelPlanSegmentBands;
    }

    @NotNull
    public final GuestCheckInDetailsResponse copy(@Nullable String commitStatus, @Nullable PreArrivalInfoStatus preArrivalInfoStatus, @Nullable TravelPlanAddressStatus travelPlanAddressStatus, @Nullable MdxProfileAddressStatus mdxProfileAddressStatus, @Nullable SettlementMethodStatus settlementMethodStatus, @Nullable ChargeAccountDetailsStatus chargeAccountDetailsStatus, @Nullable List<ProfileInfoStatus> profileInfosStatus, @Nullable List<TravelPlanSegmentBandStatus> travelPlanSegmentBands) {
        return new GuestCheckInDetailsResponse(commitStatus, preArrivalInfoStatus, travelPlanAddressStatus, mdxProfileAddressStatus, settlementMethodStatus, chargeAccountDetailsStatus, profileInfosStatus, travelPlanSegmentBands);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestCheckInDetailsResponse)) {
            return false;
        }
        GuestCheckInDetailsResponse guestCheckInDetailsResponse = (GuestCheckInDetailsResponse) other;
        return Intrinsics.areEqual(this.commitStatus, guestCheckInDetailsResponse.commitStatus) && Intrinsics.areEqual(this.preArrivalInfoStatus, guestCheckInDetailsResponse.preArrivalInfoStatus) && Intrinsics.areEqual(this.travelPlanAddressStatus, guestCheckInDetailsResponse.travelPlanAddressStatus) && Intrinsics.areEqual(this.mdxProfileAddressStatus, guestCheckInDetailsResponse.mdxProfileAddressStatus) && Intrinsics.areEqual(this.settlementMethodStatus, guestCheckInDetailsResponse.settlementMethodStatus) && Intrinsics.areEqual(this.chargeAccountDetailsStatus, guestCheckInDetailsResponse.chargeAccountDetailsStatus) && Intrinsics.areEqual(this.profileInfosStatus, guestCheckInDetailsResponse.profileInfosStatus) && Intrinsics.areEqual(this.travelPlanSegmentBands, guestCheckInDetailsResponse.travelPlanSegmentBands);
    }

    @Nullable
    public final ChargeAccountDetailsStatus getChargeAccountDetailsStatus() {
        return this.chargeAccountDetailsStatus;
    }

    @Nullable
    public final String getCommitStatus() {
        return this.commitStatus;
    }

    @Nullable
    public final MdxProfileAddressStatus getMdxProfileAddressStatus() {
        return this.mdxProfileAddressStatus;
    }

    @Nullable
    public final PreArrivalInfoStatus getPreArrivalInfoStatus() {
        return this.preArrivalInfoStatus;
    }

    @Nullable
    public final List<ProfileInfoStatus> getProfileInfosStatus() {
        return this.profileInfosStatus;
    }

    @Nullable
    public final SettlementMethodStatus getSettlementMethodStatus() {
        return this.settlementMethodStatus;
    }

    @Nullable
    public final TravelPlanAddressStatus getTravelPlanAddressStatus() {
        return this.travelPlanAddressStatus;
    }

    @Nullable
    public final List<TravelPlanSegmentBandStatus> getTravelPlanSegmentBands() {
        return this.travelPlanSegmentBands;
    }

    public int hashCode() {
        String str = this.commitStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PreArrivalInfoStatus preArrivalInfoStatus = this.preArrivalInfoStatus;
        int iHashCode2 = (iHashCode + (preArrivalInfoStatus == null ? 0 : preArrivalInfoStatus.hashCode())) * 31;
        TravelPlanAddressStatus travelPlanAddressStatus = this.travelPlanAddressStatus;
        int iHashCode3 = (iHashCode2 + (travelPlanAddressStatus == null ? 0 : travelPlanAddressStatus.hashCode())) * 31;
        MdxProfileAddressStatus mdxProfileAddressStatus = this.mdxProfileAddressStatus;
        int iHashCode4 = (iHashCode3 + (mdxProfileAddressStatus == null ? 0 : mdxProfileAddressStatus.hashCode())) * 31;
        SettlementMethodStatus settlementMethodStatus = this.settlementMethodStatus;
        int iHashCode5 = (iHashCode4 + (settlementMethodStatus == null ? 0 : settlementMethodStatus.hashCode())) * 31;
        ChargeAccountDetailsStatus chargeAccountDetailsStatus = this.chargeAccountDetailsStatus;
        int iHashCode6 = (iHashCode5 + (chargeAccountDetailsStatus == null ? 0 : chargeAccountDetailsStatus.hashCode())) * 31;
        List<ProfileInfoStatus> list = this.profileInfosStatus;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<TravelPlanSegmentBandStatus> list2 = this.travelPlanSegmentBands;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestCheckInDetailsResponse(commitStatus=" + this.commitStatus + ", preArrivalInfoStatus=" + this.preArrivalInfoStatus + ", travelPlanAddressStatus=" + this.travelPlanAddressStatus + ", mdxProfileAddressStatus=" + this.mdxProfileAddressStatus + ", settlementMethodStatus=" + this.settlementMethodStatus + ", chargeAccountDetailsStatus=" + this.chargeAccountDetailsStatus + ", profileInfosStatus=" + this.profileInfosStatus + ", travelPlanSegmentBands=" + this.travelPlanSegmentBands + ")";
    }
}
