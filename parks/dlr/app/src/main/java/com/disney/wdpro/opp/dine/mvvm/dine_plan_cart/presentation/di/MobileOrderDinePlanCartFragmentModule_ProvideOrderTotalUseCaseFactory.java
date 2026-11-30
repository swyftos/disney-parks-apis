package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartOrderTotalUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideOrderTotalUseCaseFactory implements e<MobileOrderDinePlanCartOrderTotalUseCase> {
    private final j<MobileOrderDinePlanCartOrderTotalUseCase> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideOrderTotalUseCaseFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartOrderTotalUseCase> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideOrderTotalUseCaseFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartOrderTotalUseCase> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideOrderTotalUseCaseFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderDinePlanCartOrderTotalUseCase provideOrderTotalUseCase(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartOrderTotalUseCase mobileOrderDinePlanCartOrderTotalUseCase) {
        return (MobileOrderDinePlanCartOrderTotalUseCase) i.e(mobileOrderDinePlanCartFragmentModule.provideOrderTotalUseCase(mobileOrderDinePlanCartOrderTotalUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartOrderTotalUseCase m136get() {
        return provideOrderTotalUseCase(this.module, (MobileOrderDinePlanCartOrderTotalUseCase) this.implProvider.get());
    }
}
