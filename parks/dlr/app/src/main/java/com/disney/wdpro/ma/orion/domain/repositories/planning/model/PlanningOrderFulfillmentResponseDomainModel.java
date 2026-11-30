package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "", "order", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "paymentsUsed", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentResponseDomainModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Ljava/util/List;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getPaymentsUsed", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderFulfillmentResponseDomainModel {

    @Nullable
    private final PlanningOrderDomainModel order;

    @Nullable
    private final List<PaymentResponseDomainModel> paymentsUsed;

    public PlanningOrderFulfillmentResponseDomainModel(@Nullable PlanningOrderDomainModel planningOrderDomainModel, @Nullable List<PaymentResponseDomainModel> list) {
        this.order = planningOrderDomainModel;
        this.paymentsUsed = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOrderFulfillmentResponseDomainModel copy$default(PlanningOrderFulfillmentResponseDomainModel planningOrderFulfillmentResponseDomainModel, PlanningOrderDomainModel planningOrderDomainModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            planningOrderDomainModel = planningOrderFulfillmentResponseDomainModel.order;
        }
        if ((i & 2) != 0) {
            list = planningOrderFulfillmentResponseDomainModel.paymentsUsed;
        }
        return planningOrderFulfillmentResponseDomainModel.copy(planningOrderDomainModel, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlanningOrderDomainModel getOrder() {
        return this.order;
    }

    @Nullable
    public final List<PaymentResponseDomainModel> component2() {
        return this.paymentsUsed;
    }

    @NotNull
    public final PlanningOrderFulfillmentResponseDomainModel copy(@Nullable PlanningOrderDomainModel order, @Nullable List<PaymentResponseDomainModel> paymentsUsed) {
        return new PlanningOrderFulfillmentResponseDomainModel(order, paymentsUsed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderFulfillmentResponseDomainModel)) {
            return false;
        }
        PlanningOrderFulfillmentResponseDomainModel planningOrderFulfillmentResponseDomainModel = (PlanningOrderFulfillmentResponseDomainModel) other;
        return Intrinsics.areEqual(this.order, planningOrderFulfillmentResponseDomainModel.order) && Intrinsics.areEqual(this.paymentsUsed, planningOrderFulfillmentResponseDomainModel.paymentsUsed);
    }

    @Nullable
    public final PlanningOrderDomainModel getOrder() {
        return this.order;
    }

    @Nullable
    public final List<PaymentResponseDomainModel> getPaymentsUsed() {
        return this.paymentsUsed;
    }

    public int hashCode() {
        PlanningOrderDomainModel planningOrderDomainModel = this.order;
        int iHashCode = (planningOrderDomainModel == null ? 0 : planningOrderDomainModel.hashCode()) * 31;
        List<PaymentResponseDomainModel> list = this.paymentsUsed;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderFulfillmentResponseDomainModel(order=" + this.order + ", paymentsUsed=" + this.paymentsUsed + ")";
    }
}
