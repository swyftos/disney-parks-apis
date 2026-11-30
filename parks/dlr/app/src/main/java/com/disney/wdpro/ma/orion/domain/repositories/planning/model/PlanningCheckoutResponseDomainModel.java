package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "", "order", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentSessionDomainModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentSessionDomainModel;)V", "getOrder", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentSessionDomainModel;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningCheckoutResponseDomainModel {

    @NotNull
    private final PlanningOrderDomainModel order;

    @NotNull
    private final PaymentSessionDomainModel paymentSession;

    public PlanningCheckoutResponseDomainModel(@NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull PaymentSessionDomainModel paymentSessionDomainModel) {
        Intrinsics.checkNotNullParameter(planningOrderDomainModel, "order");
        Intrinsics.checkNotNullParameter(paymentSessionDomainModel, "paymentSession");
        this.order = planningOrderDomainModel;
        this.paymentSession = paymentSessionDomainModel;
    }

    @NotNull
    public final PlanningOrderDomainModel getOrder() {
        return this.order;
    }

    @NotNull
    public final PaymentSessionDomainModel getPaymentSession() {
        return this.paymentSession;
    }
}
