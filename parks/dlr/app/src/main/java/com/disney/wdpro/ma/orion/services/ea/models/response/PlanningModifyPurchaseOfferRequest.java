package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferRequest;", "", "date", "Ljava/time/LocalDate;", "facilityId", "", "selectedProductId", "targetDateTime", "Ljava/time/LocalDateTime;", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getFacilityId", "()Ljava/lang/String;", "getSelectedProductId", "getTargetDateTime", "()Ljava/time/LocalDateTime;", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String facilityId;

    @Nullable
    private final OrderGuestDetails orderGuestDetails;

    @Nullable
    private final String selectedProductId;

    @Nullable
    private final LocalDateTime targetDateTime;

    public PlanningModifyPurchaseOfferRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable String str2, @Nullable LocalDateTime localDateTime, @Nullable OrderGuestDetails orderGuestDetails) {
        this.date = localDate;
        this.facilityId = str;
        this.selectedProductId = str2;
        this.targetDateTime = localDateTime;
        this.orderGuestDetails = orderGuestDetails;
    }

    public static /* synthetic */ PlanningModifyPurchaseOfferRequest copy$default(PlanningModifyPurchaseOfferRequest planningModifyPurchaseOfferRequest, LocalDate localDate, String str, String str2, LocalDateTime localDateTime, OrderGuestDetails orderGuestDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseOfferRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyPurchaseOfferRequest.facilityId;
        }
        if ((i & 4) != 0) {
            str2 = planningModifyPurchaseOfferRequest.selectedProductId;
        }
        if ((i & 8) != 0) {
            localDateTime = planningModifyPurchaseOfferRequest.targetDateTime;
        }
        if ((i & 16) != 0) {
            orderGuestDetails = planningModifyPurchaseOfferRequest.orderGuestDetails;
        }
        OrderGuestDetails orderGuestDetails2 = orderGuestDetails;
        String str3 = str2;
        return planningModifyPurchaseOfferRequest.copy(localDate, str, str3, localDateTime, orderGuestDetails2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelectedProductId() {
        return this.selectedProductId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getTargetDateTime() {
        return this.targetDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferRequest copy(@Nullable LocalDate date, @Nullable String facilityId, @Nullable String selectedProductId, @Nullable LocalDateTime targetDateTime, @Nullable OrderGuestDetails orderGuestDetails) {
        return new PlanningModifyPurchaseOfferRequest(date, facilityId, selectedProductId, targetDateTime, orderGuestDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferRequest)) {
            return false;
        }
        PlanningModifyPurchaseOfferRequest planningModifyPurchaseOfferRequest = (PlanningModifyPurchaseOfferRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseOfferRequest.date) && Intrinsics.areEqual(this.facilityId, planningModifyPurchaseOfferRequest.facilityId) && Intrinsics.areEqual(this.selectedProductId, planningModifyPurchaseOfferRequest.selectedProductId) && Intrinsics.areEqual(this.targetDateTime, planningModifyPurchaseOfferRequest.targetDateTime) && Intrinsics.areEqual(this.orderGuestDetails, planningModifyPurchaseOfferRequest.orderGuestDetails);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @Nullable
    public final String getSelectedProductId() {
        return this.selectedProductId;
    }

    @Nullable
    public final LocalDateTime getTargetDateTime() {
        return this.targetDateTime;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.facilityId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.selectedProductId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDateTime localDateTime = this.targetDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        OrderGuestDetails orderGuestDetails = this.orderGuestDetails;
        return iHashCode4 + (orderGuestDetails != null ? orderGuestDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferRequest(date=" + this.date + ", facilityId=" + this.facilityId + ", selectedProductId=" + this.selectedProductId + ", targetDateTime=" + this.targetDateTime + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
