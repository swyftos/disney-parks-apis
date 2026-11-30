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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003Je\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseOfferAlternateTimesFulfillRequest;", "", "date", "Ljava/time/LocalDate;", "targetSlot", "Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;", "offerSetIds", "", "", "offerId", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "parkId", "guestIds", "orderDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseOfferAlternateTimesFulfillRequest$OfferType;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getTargetSlot", "()Lcom/disney/wdpro/ma/orion/services/ea/models/TargetSlot;", "getOfferSetIds", "()Ljava/util/List;", "getOfferId", "()Ljava/lang/String;", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "getParkId", "getGuestIds", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningPurchaseOfferAlternateTimesFulfillRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String offerId;

    @NotNull
    private final List<String> offerSetIds;

    @NotNull
    private final OfferType offerType;

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final String parkId;

    @NotNull
    private final TargetSlot targetSlot;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningPurchaseOfferAlternateTimesFulfillRequest$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningPurchaseOfferAlternateTimesFulfillRequest(@NotNull LocalDate localDate, @NotNull TargetSlot targetSlot, @NotNull List<String> list, @NotNull String str, @NotNull OfferType offerType, @NotNull String str2, @NotNull List<String> list2, @NotNull OrderDetails orderDetails) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(targetSlot, "targetSlot");
        Intrinsics.checkNotNullParameter(list, "offerSetIds");
        Intrinsics.checkNotNullParameter(str, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(str2, "parkId");
        Intrinsics.checkNotNullParameter(list2, "guestIds");
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        this.date = localDate;
        this.targetSlot = targetSlot;
        this.offerSetIds = list;
        this.offerId = str;
        this.offerType = offerType;
        this.parkId = str2;
        this.guestIds = list2;
        this.orderDetails = orderDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningPurchaseOfferAlternateTimesFulfillRequest copy$default(PlanningPurchaseOfferAlternateTimesFulfillRequest planningPurchaseOfferAlternateTimesFulfillRequest, LocalDate localDate, TargetSlot targetSlot, List list, String str, OfferType offerType, String str2, List list2, OrderDetails orderDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningPurchaseOfferAlternateTimesFulfillRequest.date;
        }
        if ((i & 2) != 0) {
            targetSlot = planningPurchaseOfferAlternateTimesFulfillRequest.targetSlot;
        }
        if ((i & 4) != 0) {
            list = planningPurchaseOfferAlternateTimesFulfillRequest.offerSetIds;
        }
        if ((i & 8) != 0) {
            str = planningPurchaseOfferAlternateTimesFulfillRequest.offerId;
        }
        if ((i & 16) != 0) {
            offerType = planningPurchaseOfferAlternateTimesFulfillRequest.offerType;
        }
        if ((i & 32) != 0) {
            str2 = planningPurchaseOfferAlternateTimesFulfillRequest.parkId;
        }
        if ((i & 64) != 0) {
            list2 = planningPurchaseOfferAlternateTimesFulfillRequest.guestIds;
        }
        if ((i & 128) != 0) {
            orderDetails = planningPurchaseOfferAlternateTimesFulfillRequest.orderDetails;
        }
        List list3 = list2;
        OrderDetails orderDetails2 = orderDetails;
        OfferType offerType2 = offerType;
        String str3 = str2;
        return planningPurchaseOfferAlternateTimesFulfillRequest.copy(localDate, targetSlot, list, str, offerType2, str3, list3, orderDetails2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TargetSlot getTargetSlot() {
        return this.targetSlot;
    }

    @NotNull
    public final List<String> component3() {
        return this.offerSetIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final List<String> component7() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final PlanningPurchaseOfferAlternateTimesFulfillRequest copy(@NotNull LocalDate date, @NotNull TargetSlot targetSlot, @NotNull List<String> offerSetIds, @NotNull String offerId, @NotNull OfferType offerType, @NotNull String parkId, @NotNull List<String> guestIds, @NotNull OrderDetails orderDetails) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(targetSlot, "targetSlot");
        Intrinsics.checkNotNullParameter(offerSetIds, "offerSetIds");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        return new PlanningPurchaseOfferAlternateTimesFulfillRequest(date, targetSlot, offerSetIds, offerId, offerType, parkId, guestIds, orderDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningPurchaseOfferAlternateTimesFulfillRequest)) {
            return false;
        }
        PlanningPurchaseOfferAlternateTimesFulfillRequest planningPurchaseOfferAlternateTimesFulfillRequest = (PlanningPurchaseOfferAlternateTimesFulfillRequest) other;
        return Intrinsics.areEqual(this.date, planningPurchaseOfferAlternateTimesFulfillRequest.date) && Intrinsics.areEqual(this.targetSlot, planningPurchaseOfferAlternateTimesFulfillRequest.targetSlot) && Intrinsics.areEqual(this.offerSetIds, planningPurchaseOfferAlternateTimesFulfillRequest.offerSetIds) && Intrinsics.areEqual(this.offerId, planningPurchaseOfferAlternateTimesFulfillRequest.offerId) && this.offerType == planningPurchaseOfferAlternateTimesFulfillRequest.offerType && Intrinsics.areEqual(this.parkId, planningPurchaseOfferAlternateTimesFulfillRequest.parkId) && Intrinsics.areEqual(this.guestIds, planningPurchaseOfferAlternateTimesFulfillRequest.guestIds) && Intrinsics.areEqual(this.orderDetails, planningPurchaseOfferAlternateTimesFulfillRequest.orderDetails);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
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
    public final List<String> getOfferSetIds() {
        return this.offerSetIds;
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
        return (((((((((((((this.date.hashCode() * 31) + this.targetSlot.hashCode()) * 31) + this.offerSetIds.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.offerType.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.orderDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningPurchaseOfferAlternateTimesFulfillRequest(date=" + this.date + ", targetSlot=" + this.targetSlot + ", offerSetIds=" + this.offerSetIds + ", offerId=" + this.offerId + ", offerType=" + this.offerType + ", parkId=" + this.parkId + ", guestIds=" + this.guestIds + ", orderDetails=" + this.orderDetails + ")";
    }
}
