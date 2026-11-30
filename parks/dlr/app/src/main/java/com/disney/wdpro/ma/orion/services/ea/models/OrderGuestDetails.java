package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/OrderGuestDetails;", "", "orderId", "", "orderItemId", "guestDetails", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getGuestDetails", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderGuestDetails {

    @NotNull
    private final List<PlanningGuestDetails> guestDetails;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderItemId;

    public OrderGuestDetails(@NotNull String str, @NotNull String str2, @NotNull List<PlanningGuestDetails> list) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(str2, "orderItemId");
        Intrinsics.checkNotNullParameter(list, "guestDetails");
        this.orderId = str;
        this.orderItemId = str2;
        this.guestDetails = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderGuestDetails copy$default(OrderGuestDetails orderGuestDetails, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderGuestDetails.orderId;
        }
        if ((i & 2) != 0) {
            str2 = orderGuestDetails.orderItemId;
        }
        if ((i & 4) != 0) {
            list = orderGuestDetails.guestDetails;
        }
        return orderGuestDetails.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final List<PlanningGuestDetails> component3() {
        return this.guestDetails;
    }

    @NotNull
    public final OrderGuestDetails copy(@NotNull String orderId, @NotNull String orderItemId, @NotNull List<PlanningGuestDetails> guestDetails) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(orderItemId, "orderItemId");
        Intrinsics.checkNotNullParameter(guestDetails, "guestDetails");
        return new OrderGuestDetails(orderId, orderItemId, guestDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderGuestDetails)) {
            return false;
        }
        OrderGuestDetails orderGuestDetails = (OrderGuestDetails) other;
        return Intrinsics.areEqual(this.orderId, orderGuestDetails.orderId) && Intrinsics.areEqual(this.orderItemId, orderGuestDetails.orderItemId) && Intrinsics.areEqual(this.guestDetails, orderGuestDetails.guestDetails);
    }

    @NotNull
    public final List<PlanningGuestDetails> getGuestDetails() {
        return this.guestDetails;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        return (((this.orderId.hashCode() * 31) + this.orderItemId.hashCode()) * 31) + this.guestDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderGuestDetails(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", guestDetails=" + this.guestDetails + ")";
    }
}
