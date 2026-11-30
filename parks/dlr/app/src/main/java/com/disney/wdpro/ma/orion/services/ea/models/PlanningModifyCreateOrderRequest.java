package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyCreateOrderRequest;", "", "date", "Ljava/time/LocalDate;", "productId", "", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getProductId", "()Ljava/lang/String;", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyCreateOrderRequest {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final OrderGuestDetails orderGuestDetails;

    @NotNull
    private final String productId;

    public PlanningModifyCreateOrderRequest(@NotNull LocalDate localDate, @NotNull String str, @NotNull OrderGuestDetails orderGuestDetails) {
        Intrinsics.checkNotNullParameter(localDate, "date");
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(orderGuestDetails, "orderGuestDetails");
        this.date = localDate;
        this.productId = str;
        this.orderGuestDetails = orderGuestDetails;
    }

    public static /* synthetic */ PlanningModifyCreateOrderRequest copy$default(PlanningModifyCreateOrderRequest planningModifyCreateOrderRequest, LocalDate localDate, String str, OrderGuestDetails orderGuestDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = planningModifyCreateOrderRequest.date;
        }
        if ((i & 2) != 0) {
            str = planningModifyCreateOrderRequest.productId;
        }
        if ((i & 4) != 0) {
            orderGuestDetails = planningModifyCreateOrderRequest.orderGuestDetails;
        }
        return planningModifyCreateOrderRequest.copy(localDate, str, orderGuestDetails);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyCreateOrderRequest copy(@NotNull LocalDate date, @NotNull String productId, @NotNull OrderGuestDetails orderGuestDetails) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orderGuestDetails, "orderGuestDetails");
        return new PlanningModifyCreateOrderRequest(date, productId, orderGuestDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyCreateOrderRequest)) {
            return false;
        }
        PlanningModifyCreateOrderRequest planningModifyCreateOrderRequest = (PlanningModifyCreateOrderRequest) other;
        return Intrinsics.areEqual(this.date, planningModifyCreateOrderRequest.date) && Intrinsics.areEqual(this.productId, planningModifyCreateOrderRequest.productId) && Intrinsics.areEqual(this.orderGuestDetails, planningModifyCreateOrderRequest.orderGuestDetails);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.productId.hashCode()) * 31) + this.orderGuestDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyCreateOrderRequest(date=" + this.date + ", productId=" + this.productId + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
