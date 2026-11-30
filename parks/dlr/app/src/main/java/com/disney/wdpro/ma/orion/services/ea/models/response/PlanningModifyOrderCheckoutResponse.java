package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "paymentSession", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PaymentSession;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyOrderCheckoutResponse {

    @Nullable
    private final PlanningOrder order;

    @Nullable
    private final PaymentSession paymentSession;

    public PlanningModifyOrderCheckoutResponse(@Nullable PlanningOrder planningOrder, @Nullable PaymentSession paymentSession) {
        this.order = planningOrder;
        this.paymentSession = paymentSession;
    }

    public static /* synthetic */ PlanningModifyOrderCheckoutResponse copy$default(PlanningModifyOrderCheckoutResponse planningModifyOrderCheckoutResponse, PlanningOrder planningOrder, PaymentSession paymentSession, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrder = planningModifyOrderCheckoutResponse.order;
        }
        if ((i & 2) != 0) {
            paymentSession = planningModifyOrderCheckoutResponse.paymentSession;
        }
        return planningModifyOrderCheckoutResponse.copy(planningOrder, paymentSession);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final PlanningModifyOrderCheckoutResponse copy(@Nullable PlanningOrder order, @Nullable PaymentSession paymentSession) {
        return new PlanningModifyOrderCheckoutResponse(order, paymentSession);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyOrderCheckoutResponse)) {
            return false;
        }
        PlanningModifyOrderCheckoutResponse planningModifyOrderCheckoutResponse = (PlanningModifyOrderCheckoutResponse) other;
        return Intrinsics.areEqual(this.order, planningModifyOrderCheckoutResponse.order) && Intrinsics.areEqual(this.paymentSession, planningModifyOrderCheckoutResponse.paymentSession);
    }

    @Nullable
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public int hashCode() {
        PlanningOrder planningOrder = this.order;
        int iHashCode = (planningOrder == null ? 0 : planningOrder.hashCode()) * 31;
        PaymentSession paymentSession = this.paymentSession;
        return iHashCode + (paymentSession != null ? paymentSession.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyOrderCheckoutResponse(order=" + this.order + ", paymentSession=" + this.paymentSession + ")";
    }
}
