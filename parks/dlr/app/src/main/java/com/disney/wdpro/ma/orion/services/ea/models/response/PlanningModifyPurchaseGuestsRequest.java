package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseGuestsRequest;", "", "orderId", "", "orderItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseGuestsRequest {

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    public PlanningModifyPurchaseGuestsRequest(@Nullable String str, @Nullable String str2) {
        this.orderId = str;
        this.orderItemId = str2;
    }

    public static /* synthetic */ PlanningModifyPurchaseGuestsRequest copy$default(PlanningModifyPurchaseGuestsRequest planningModifyPurchaseGuestsRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningModifyPurchaseGuestsRequest.orderId;
        }
        if ((i & 2) != 0) {
            str2 = planningModifyPurchaseGuestsRequest.orderItemId;
        }
        return planningModifyPurchaseGuestsRequest.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final PlanningModifyPurchaseGuestsRequest copy(@Nullable String orderId, @Nullable String orderItemId) {
        return new PlanningModifyPurchaseGuestsRequest(orderId, orderItemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseGuestsRequest)) {
            return false;
        }
        PlanningModifyPurchaseGuestsRequest planningModifyPurchaseGuestsRequest = (PlanningModifyPurchaseGuestsRequest) other;
        return Intrinsics.areEqual(this.orderId, planningModifyPurchaseGuestsRequest.orderId) && Intrinsics.areEqual(this.orderItemId, planningModifyPurchaseGuestsRequest.orderItemId);
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderItemId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseGuestsRequest(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ")";
    }
}
