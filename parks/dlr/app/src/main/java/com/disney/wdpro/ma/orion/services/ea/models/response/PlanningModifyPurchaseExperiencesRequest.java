package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseExperiencesRequest;", "", "date", "Ljava/time/LocalDate;", "facilityId", "", "parkId", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getFacilityId", "()Ljava/lang/String;", "getParkId", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseExperiencesRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String facilityId;

    @Nullable
    private final OrderGuestDetails orderGuestDetails;

    @Nullable
    private final String parkId;

    public PlanningModifyPurchaseExperiencesRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable String str2, @Nullable OrderGuestDetails orderGuestDetails) {
        this.date = localDate;
        this.facilityId = str;
        this.parkId = str2;
        this.orderGuestDetails = orderGuestDetails;
    }

    public static /* synthetic */ PlanningModifyPurchaseExperiencesRequest copy$default(PlanningModifyPurchaseExperiencesRequest planningModifyPurchaseExperiencesRequest, LocalDate localDate, String str, String str2, OrderGuestDetails orderGuestDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyPurchaseExperiencesRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyPurchaseExperiencesRequest.facilityId;
        }
        if ((i & 4) != 0) {
            str2 = planningModifyPurchaseExperiencesRequest.parkId;
        }
        if ((i & 8) != 0) {
            orderGuestDetails = planningModifyPurchaseExperiencesRequest.orderGuestDetails;
        }
        return planningModifyPurchaseExperiencesRequest.copy(localDate, str, str2, orderGuestDetails);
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
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyPurchaseExperiencesRequest copy(@Nullable LocalDate date, @Nullable String facilityId, @Nullable String parkId, @Nullable OrderGuestDetails orderGuestDetails) {
        return new PlanningModifyPurchaseExperiencesRequest(date, facilityId, parkId, orderGuestDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseExperiencesRequest)) {
            return false;
        }
        PlanningModifyPurchaseExperiencesRequest planningModifyPurchaseExperiencesRequest = (PlanningModifyPurchaseExperiencesRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyPurchaseExperiencesRequest.date) && Intrinsics.areEqual(this.facilityId, planningModifyPurchaseExperiencesRequest.facilityId) && Intrinsics.areEqual(this.parkId, planningModifyPurchaseExperiencesRequest.parkId) && Intrinsics.areEqual(this.orderGuestDetails, planningModifyPurchaseExperiencesRequest.orderGuestDetails);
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
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.facilityId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parkId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrderGuestDetails orderGuestDetails = this.orderGuestDetails;
        return iHashCode3 + (orderGuestDetails != null ? orderGuestDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseExperiencesRequest(date=" + this.date + ", facilityId=" + this.facilityId + ", parkId=" + this.parkId + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
