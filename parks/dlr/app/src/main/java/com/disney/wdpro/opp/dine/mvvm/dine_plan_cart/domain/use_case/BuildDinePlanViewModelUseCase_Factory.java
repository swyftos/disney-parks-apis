package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class BuildDinePlanViewModelUseCase_Factory implements e<BuildDinePlanViewModelUseCase> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private BuildDinePlanViewModelUseCase_Factory(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.repositoryProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static BuildDinePlanViewModelUseCase_Factory create(j<MobileOrderDinePlanCartRepository> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new BuildDinePlanViewModelUseCase_Factory(jVar, jVar2);
    }

    public static BuildDinePlanViewModelUseCase newInstance(MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new BuildDinePlanViewModelUseCase(mobileOrderDinePlanCartRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildDinePlanViewModelUseCase m97get() {
        return newInstance((MobileOrderDinePlanCartRepository) this.repositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
