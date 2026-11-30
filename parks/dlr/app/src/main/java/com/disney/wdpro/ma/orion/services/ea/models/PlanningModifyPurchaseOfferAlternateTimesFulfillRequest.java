package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00012B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003Jo\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillRequest;", "", "date", "Ljava/time/LocalDate;", "parkId", "", "guestIds", "", "targetSlot", "Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;", "offerSetId", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "orderDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;", "experienceIdsToIgnore", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillRequest$OfferType;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;Ljava/util/List;)V", "getDate", "()Ljava/time/LocalDate;", "getParkId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getTargetSlot", "()Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;", "getOfferSetId", "getOfferId", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;", "getExperienceIdsToIgnore", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesFulfillRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> experienceIdsToIgnore;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String offerId;

    @NotNull
    private final String offerSetId;

    @NotNull
    private final OfferType offerType;

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final String parkId;

    @NotNull
    private final TargetSlot targetSlot;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesFulfillRequest(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, @NotNull TargetSlot targetSlot, @NotNull String str2, @NotNull String str3, @NotNull OfferType offerType, @NotNull OrderDetails orderDetails, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(targetSlot, "targetSlot");
        Intrinsics.checkNotNullParameter(str2, "offerSetId");
        Intrinsics.checkNotNullParameter(str3, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(list2, "experienceIdsToIgnore");
        this.date = localDate;
        this.parkId = str;
        this.guestIds = list;
        this.targetSlot = targetSlot;
        this.offerSetId = str2;
        this.offerId = str3;
        this.offerType = offerType;
        this.orderDetails = orderDetails;
        this.experienceIdsToIgnore = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseOfferAlternateTimesFulfillRequest copy$default(PlanningModifyPurchaseOfferAlternateTimesFulfillRequest planningModifyPurchaseOfferAlternateTimesFulfillRequest, LocalDate localDate, String str, List list, TargetSlot targetSlot, String str2, String str3, OfferType offerType, OrderDetails orderDetails, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseOfferAlternateTimesFulfillRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyPurchaseOfferAlternateTimesFulfillRequest.parkId;
        }
        if ((i & 4) != 0) {
            list = planningModifyPurchaseOfferAlternateTimesFulfillRequest.guestIds;
        }
        if ((i & 8) != 0) {
            targetSlot = planningModifyPurchaseOfferAlternateTimesFulfillRequest.targetSlot;
        }
        if ((i & 16) != 0) {
            str2 = planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerSetId;
        }
        if ((i & 32) != 0) {
            str3 = planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerId;
        }
        if ((i & 64) != 0) {
            offerType = planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerType;
        }
        if ((i & 128) != 0) {
            orderDetails = planningModifyPurchaseOfferAlternateTimesFulfillRequest.orderDetails;
        }
        if ((i & 256) != 0) {
            list2 = planningModifyPurchaseOfferAlternateTimesFulfillRequest.experienceIdsToIgnore;
        }
        OrderDetails orderDetails2 = orderDetails;
        List list3 = list2;
        String str4 = str3;
        OfferType offerType2 = offerType;
        String str5 = str2;
        List list4 = list;
        return planningModifyPurchaseOfferAlternateTimesFulfillRequest.copy(localDate, str, list4, targetSlot, str5, str4, offerType2, orderDetails2, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final List<String> component9() {
        return this.experienceIdsToIgnore;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferAlternateTimesFulfillRequest copy(@NotNull LocalDate date, @NotNull String parkId, @NotNull List<String> guestIds, @NotNull TargetSlot targetSlot, @NotNull String offerSetId, @NotNull String offerId, @NotNull OfferType offerType, @NotNull OrderDetails orderDetails, @NotNull List<String> experienceIdsToIgnore) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(targetSlot, "targetSlot");
        Intrinsics.checkNotNullParameter(offerSetId, "offerSetId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(experienceIdsToIgnore, "experienceIdsToIgnore");
        return new PlanningModifyPurchaseOfferAlternateTimesFulfillRequest(date, parkId, guestIds, targetSlot, offerSetId, offerId, offerType, orderDetails, experienceIdsToIgnore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferAlternateTimesFulfillRequest)) {
            return false;
        }
        PlanningModifyPurchaseOfferAlternateTimesFulfillRequest planningModifyPurchaseOfferAlternateTimesFulfillRequest = (PlanningModifyPurchaseOfferAlternateTimesFulfillRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseOfferAlternateTimesFulfillRequest.date) && Intrinsics.areEqual(this.parkId, planningModifyPurchaseOfferAlternateTimesFulfillRequest.parkId) && Intrinsics.areEqual(this.guestIds, planningModifyPurchaseOfferAlternateTimesFulfillRequest.guestIds) && Intrinsics.areEqual(this.targetSlot, planningModifyPurchaseOfferAlternateTimesFulfillRequest.targetSlot) && Intrinsics.areEqual(this.offerSetId, planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerSetId) && Intrinsics.areEqual(this.offerId, planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerId) && this.offerType == planningModifyPurchaseOfferAlternateTimesFulfillRequest.offerType && Intrinsics.areEqual(this.orderDetails, planningModifyPurchaseOfferAlternateTimesFulfillRequest.orderDetails) && Intrinsics.areEqual(this.experienceIdsToIgnore, planningModifyPurchaseOfferAlternateTimesFulfillRequest.experienceIdsToIgnore);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> getExperienceIdsToIgnore() {
        return this.experienceIdsToIgnore;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final String getOfferSetId() {
        return this.offerSetId;
    }

    @NotNull
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    public int hashCode() {
        return (((((((((((((((this.date.hashCode() * 31) + this.parkId.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.targetSlot.hashCode()) * 31) + this.offerSetId.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.offerType.hashCode()) * 31) + this.orderDetails.hashCode()) * 31) + this.experienceIdsToIgnore.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesFulfillRequest(date=" + this.date + ", parkId=" + this.parkId + ", guestIds=" + this.guestIds + ", targetSlot=" + this.targetSlot + ", offerSetId=" + this.offerSetId + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", orderDetails=" + this.orderDetails + ", experienceIdsToIgnore=" + this.experienceIdsToIgnore + ")";
    }
}
