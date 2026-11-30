package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModifyOrderCheckoutResponse;", "", "order", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "paymentSession", "Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentSession;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentSession;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrder;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PaymentSession;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyOrderCheckoutResponse {

    @NotNull
    private final PlanningOrder order;

    @NotNull
    private final PaymentSession paymentSession;

    public PlanningModifyOrderCheckoutResponse(@NotNull PlanningOrder planningOrder, @NotNull PaymentSession paymentSession) {
        Intrinsics.checkNotNullParameter(planningOrder, "order");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final PlanningModifyOrderCheckoutResponse copy(@NotNull PlanningOrder order, @NotNull PaymentSession paymentSession) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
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

    @NotNull
    public final PlanningOrder getOrder() {
        return this.order;
    }

    @NotNull
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public int hashCode() {
        return (this.order.hashCode() * 31) + this.paymentSession.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningModifyOrderCheckoutResponse(order=" + this.order + ", paymentSession=" + this.paymentSession + ")";
    }
}
