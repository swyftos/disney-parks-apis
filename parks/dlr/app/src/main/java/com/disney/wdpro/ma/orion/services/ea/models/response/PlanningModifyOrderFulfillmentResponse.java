package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrder;", "paymentsUsed", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentResponse;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrder;Ljava/util/List;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningFulfilledOrder;", "getPaymentsUsed", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyOrderFulfillmentResponse {

    @Nullable
    private final PlanningFulfilledOrder order;

    @Nullable
    private final List<PaymentResponse> paymentsUsed;

    public PlanningModifyOrderFulfillmentResponse(@Nullable PlanningFulfilledOrder planningFulfilledOrder, @Nullable List<PaymentResponse> list) {
        this.order = planningFulfilledOrder;
        this.paymentsUsed = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyOrderFulfillmentResponse copy$default(PlanningModifyOrderFulfillmentResponse planningModifyOrderFulfillmentResponse, PlanningFulfilledOrder planningFulfilledOrder, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            planningFulfilledOrder = planningModifyOrderFulfillmentResponse.order;
        }
        if ((i & 2) != 0) {
            list = planningModifyOrderFulfillmentResponse.paymentsUsed;
        }
        return planningModifyOrderFulfillmentResponse.copy(planningFulfilledOrder, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningFulfilledOrder getOrder() {
        return this.order;
    }

    @Nullable
    public final List<PaymentResponse> component2() {
        return this.paymentsUsed;
    }

    @NotNull
    public final PlanningModifyOrderFulfillmentResponse copy(@Nullable PlanningFulfilledOrder order, @Nullable List<PaymentResponse> paymentsUsed) {
        return new PlanningModifyOrderFulfillmentResponse(order, paymentsUsed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyOrderFulfillmentResponse)) {
            return false;
        }
        PlanningModifyOrderFulfillmentResponse planningModifyOrderFulfillmentResponse = (PlanningModifyOrderFulfillmentResponse) other;
        return Intrinsics.areEqual(this.order, planningModifyOrderFulfillmentResponse.order) && Intrinsics.areEqual(this.paymentsUsed, planningModifyOrderFulfillmentResponse.paymentsUsed);
    }

    @Nullable
    public final PlanningFulfilledOrder getOrder() {
        return this.order;
    }

    @Nullable
    public final List<PaymentResponse> getPaymentsUsed() {
        return this.paymentsUsed;
    }

    public int hashCode() {
        PlanningFulfilledOrder planningFulfilledOrder = this.order;
        int iHashCode = (planningFulfilledOrder == null ? 0 : planningFulfilledOrder.hashCode()) * 31;
        List<PaymentResponse> list = this.paymentsUsed;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyOrderFulfillmentResponse(order=" + this.order + ", paymentsUsed=" + this.paymentsUsed + ")";
    }
}
