package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyGLLAvailableProductsRequest;", "", "date", "Ljava/time/LocalDate;", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyGLLAvailableProductsRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final OrderGuestDetails orderGuestDetails;

    public PlanningModifyGLLAvailableProductsRequest(@NotNull LocalDate localDate, @NotNull OrderGuestDetails orderGuestDetails) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(orderGuestDetails, "orderGuestDetails");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyGLLAvailableProductsRequest copy(@NotNull LocalDate date, @NotNull OrderGuestDetails orderGuestDetails) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(orderGuestDetails, "orderGuestDetails");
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

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    public int hashCode() {
        return (this.date.hashCode() * 31) + this.orderGuestDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyGLLAvailableProductsRequest(date=" + this.date + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
