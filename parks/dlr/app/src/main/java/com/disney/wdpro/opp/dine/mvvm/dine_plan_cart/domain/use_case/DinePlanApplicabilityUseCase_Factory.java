package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class DinePlanApplicabilityUseCase_Factory implements e<DinePlanApplicabilityUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private DinePlanApplicabilityUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static DinePlanApplicabilityUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new DinePlanApplicabilityUseCase_Factory(jVar, jVar2);
    }

    public static DinePlanApplicabilityUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new DinePlanApplicabilityUseCase(mobileOrderDinePlanCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlanApplicabilityUseCase m103get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
