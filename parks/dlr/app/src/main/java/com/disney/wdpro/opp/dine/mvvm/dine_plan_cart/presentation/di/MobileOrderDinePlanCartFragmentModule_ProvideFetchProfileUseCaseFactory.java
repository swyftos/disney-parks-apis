package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartFetchProfileUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideFetchProfileUseCaseFactory implements e<MobileOrderDinePlanCartFetchProfileUseCase> {
    private final j<MobileOrderDinePlanCartFetchProfileUseCase> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideFetchProfileUseCaseFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartFetchProfileUseCase> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideFetchProfileUseCaseFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartFetchProfileUseCase> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideFetchProfileUseCaseFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderDinePlanCartFetchProfileUseCase provideFetchProfileUseCase(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartFetchProfileUseCase mobileOrderDinePlanCartFetchProfileUseCase) {
        return (MobileOrderDinePlanCartFetchProfileUseCase) i.e(mobileOrderDinePlanCartFragmentModule.provideFetchProfileUseCase(mobileOrderDinePlanCartFetchProfileUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartFetchProfileUseCase m131get() {
        return provideFetchProfileUseCase(this.module, (MobileOrderDinePlanCartFetchProfileUseCase) this.implProvider.get());
    }
}
