package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyGLLAvailableProductsRequest;", "", "date", "Ljava/time/LocalDate;", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyGLLAvailableProductsRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final OrderGuestDetails orderGuestDetails;

    public PlanningModifyGLLAvailableProductsRequest(@Nullable LocalDate localDate, @Nullable OrderGuestDetails orderGuestDetails) {
        this.date = localDate;
        this.orderGuestDetails = orderGuestDetails;
    }

    public static /* synthetic */ PlanningModifyGLLAvailableProductsRequest copy$default(PlanningModifyGLLAvailableProductsRequest planningModifyGLLAvailableProductsRequest, LocalDate localDate, OrderGuestDetails orderGuestDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyGLLAvailableProductsRequest.date;
        }
        if ((i & 2) != 0) {
            orderGuestDetails = planningModifyGLLAvailableProductsRequest.orderGuestDetails;
        }
        return planningModifyGLLAvailableProductsRequest.copy(localDate, orderGuestDetails);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyGLLAvailableProductsRequest copy(@Nullable LocalDate date, @Nullable OrderGuestDetails orderGuestDetails) {
        return new PlanningModifyGLLAvailableProductsRequest(date, orderGuestDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyGLLAvailableProductsRequest)) {
            return false;
        }
        PlanningModifyGLLAvailableProductsRequest planningModifyGLLAvailableProductsRequest = (PlanningModifyGLLAvailableProductsRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyGLLAvailableProductsRequest.date) && Intrinsics.areEqual(this.orderGuestDetails, planningModifyGLLAvailableProductsRequest.orderGuestDetails);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        OrderGuestDetails orderGuestDetails = this.orderGuestDetails;
        return iHashCode + (orderGuestDetails != null ? orderGuestDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyGLLAvailableProductsRequest(date=" + this.date + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
