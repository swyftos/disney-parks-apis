package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyCreateOrderRequest;", "", "date", "Ljava/time/LocalDate;", "productId", "", "orderGuestDetails", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;)V", "getDate", "()Ljava/time/LocalDate;", "getProductId", "()Ljava/lang/String;", "getOrderGuestDetails", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderGuestDetails;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyCreateOrderRequest {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final OrderGuestDetails orderGuestDetails;

    @Nullable
    private final String productId;

    public PlanningModifyCreateOrderRequest(@Nullable LocalDate localDate, @Nullable String str, @Nullable OrderGuestDetails orderGuestDetails) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @NotNull
    public final PlanningModifyCreateOrderRequest copy(@Nullable LocalDate date, @Nullable String productId, @Nullable OrderGuestDetails orderGuestDetails) {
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

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final OrderGuestDetails getOrderGuestDetails() {
        return this.orderGuestDetails;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        LocalDate localDate = this.date;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OrderGuestDetails orderGuestDetails = this.orderGuestDetails;
        return iHashCode2 + (orderGuestDetails != null ? orderGuestDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyCreateOrderRequest(date=" + this.date + ", productId=" + this.productId + ", orderGuestDetails=" + this.orderGuestDetails + ")";
    }
}
