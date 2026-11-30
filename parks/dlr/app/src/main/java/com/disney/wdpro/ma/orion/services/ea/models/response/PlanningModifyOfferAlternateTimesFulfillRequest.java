package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00012Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0003J\u0081\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001e¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOfferAlternateTimesFulfillRequest;", "", "date", "Ljava/time/LocalDate;", "targetSlot", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;", "offerSetId", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOfferAlternateTimesFulfillRequest$OfferType;", "parkId", "guestIds", "", "orderDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderDetails;", "experienceIdsToIgnore", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOfferAlternateTimesFulfillRequest$OfferType;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderDetails;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getTargetSlot", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/TargetSlot;", "getOfferSetId", "()Ljava/lang/String;", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOfferAlternateTimesFulfillRequest$OfferType;", "getParkId", "getGuestIds", "()Ljava/util/List;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderDetails;", "getExperienceIdsToIgnore", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyOfferAlternateTimesFulfillRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> experienceIdsToIgnore;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String offerId;

    @Nullable
    private final String offerSetId;

    @Nullable
    private final OfferType offerType;

    @Nullable
    private final OrderDetails orderDetails;

    @Nullable
    private final String parkId;

    @Nullable
    private final TargetSlot targetSlot;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOfferAlternateTimesFulfillRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyOfferAlternateTimesFulfillRequest(@Nullable LocalDate localDate, @Nullable TargetSlot targetSlot, @Nullable String str, @Nullable String str2, @Nullable OfferType offerType, @Nullable String str3, @Nullable List<String> list, @Nullable OrderDetails orderDetails, @Nullable List<String> list2) {
        this.date = localDate;
        this.targetSlot = targetSlot;
        this.offerSetId = str;
        this.offerId = str2;
        this.offerType = offerType;
        this.parkId = str3;
        this.guestIds = list;
        this.orderDetails = orderDetails;
        this.experienceIdsToIgnore = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyOfferAlternateTimesFulfillRequest copy$default(PlanningModifyOfferAlternateTimesFulfillRequest planningModifyOfferAlternateTimesFulfillRequest, LocalDate localDate, TargetSlot targetSlot, String str, String str2, OfferType offerType, String str3, List list, OrderDetails orderDetails, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyOfferAlternateTimesFulfillRequest.date;
        }
        if ((i & 2) != 0) {
            targetSlot = planningModifyOfferAlternateTimesFulfillRequest.targetSlot;
        }
        if ((i & 4) != 0) {
            str = planningModifyOfferAlternateTimesFulfillRequest.offerSetId;
        }
        if ((i & 8) != 0) {
            str2 = planningModifyOfferAlternateTimesFulfillRequest.offerId;
        }
        if ((i & 16) != 0) {
            offerType = planningModifyOfferAlternateTimesFulfillRequest.offerType;
        }
        if ((i & 32) != 0) {
            str3 = planningModifyOfferAlternateTimesFulfillRequest.parkId;
        }
        if ((i & 64) != 0) {
            list = planningModifyOfferAlternateTimesFulfillRequest.guestIds;
        }
        if ((i & 128) != 0) {
            orderDetails = planningModifyOfferAlternateTimesFulfillRequest.orderDetails;
        }
        if ((i & 256) != 0) {
            list2 = planningModifyOfferAlternateTimesFulfillRequest.experienceIdsToIgnore;
        }
        OrderDetails orderDetails2 = orderDetails;
        List list3 = list2;
        String str4 = str3;
        List list4 = list;
        OfferType offerType2 = offerType;
        String str5 = str;
        return planningModifyOfferAlternateTimesFulfillRequest.copy(localDate, targetSlot, str5, str2, offerType2, str4, list4, orderDetails2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final List<String> component7() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    public final List<String> component9() {
        return this.experienceIdsToIgnore;
    }

    @NotNull
    public final PlanningModifyOfferAlternateTimesFulfillRequest copy(@Nullable LocalDate date, @Nullable TargetSlot targetSlot, @Nullable String offerSetId, @Nullable String offerId, @Nullable OfferType offerType, @Nullable String parkId, @Nullable List<String> guestIds, @Nullable OrderDetails orderDetails, @Nullable List<String> experienceIdsToIgnore) {
        return new PlanningModifyOfferAlternateTimesFulfillRequest(date, targetSlot, offerSetId, offerId, offerType, parkId, guestIds, orderDetails, experienceIdsToIgnore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyOfferAlternateTimesFulfillRequest)) {
            return false;
        }
        PlanningModifyOfferAlternateTimesFulfillRequest planningModifyOfferAlternateTimesFulfillRequest = (PlanningModifyOfferAlternateTimesFulfillRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyOfferAlternateTimesFulfillRequest.date) && Intrinsics.areEqual(this.targetSlot, planningModifyOfferAlternateTimesFulfillRequest.targetSlot) && Intrinsics.areEqual(this.offerSetId, planningModifyOfferAlternateTimesFulfillRequest.offerSetId) && Intrinsics.areEqual(this.offerId, planningModifyOfferAlternateTimesFulfillRequest.offerId) && this.offerType == planningModifyOfferAlternateTimesFulfillRequest.offerType && Intrinsics.areEqual(this.parkId, planningModifyOfferAlternateTimesFulfillRequest.parkId) && Intrinsics.areEqual(this.guestIds, planningModifyOfferAlternateTimesFulfillRequest.guestIds) && Intrinsics.areEqual(this.orderDetails, planningModifyOfferAlternateTimesFulfillRequest.orderDetails) && Intrinsics.areEqual(this.experienceIdsToIgnore, planningModifyOfferAlternateTimesFulfillRequest.experienceIdsToIgnore);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getExperienceIdsToIgnore() {
        return this.experienceIdsToIgnore;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @Nullable
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        TargetSlot targetSlot = this.targetSlot;
        int iHashCode2 = (iHashCode + (targetSlot == null ? 0 : targetSlot.hashCode())) * 31;
        String str = this.offerSetId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfferType offerType = this.offerType;
        int iHashCode5 = (iHashCode4 + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str3 = this.parkId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        OrderDetails orderDetails = this.orderDetails;
        int iHashCode8 = (iHashCode7 + (orderDetails == null ? 0 : orderDetails.hashCode())) * 31;
        List<String> list2 = this.experienceIdsToIgnore;
        return iHashCode8 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyOfferAlternateTimesFulfillRequest(date=" + this.date + ", targetSlot=" + this.targetSlot + ", offerSetId=" + this.offerSetId + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", parkId=" + this.parkId + ", guestIds=" + this.guestIds + ", orderDetails=" + this.orderDetails + ", experienceIdsToIgnore=" + this.experienceIdsToIgnore + ")";
    }
}
