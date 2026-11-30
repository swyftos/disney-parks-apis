package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideFreezeArrivalWindowUseCaseFactory implements e<FreezeArrivalWindowUseCase> {
    private final j<FreezeArrivalWindowUseCaseImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideFreezeArrivalWindowUseCaseFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FreezeArrivalWindowUseCaseImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideFreezeArrivalWindowUseCaseFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FreezeArrivalWindowUseCaseImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideFreezeArrivalWindowUseCaseFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static FreezeArrivalWindowUseCase provideFreezeArrivalWindowUseCase(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, FreezeArrivalWindowUseCaseImpl freezeArrivalWindowUseCaseImpl) {
        return (FreezeArrivalWindowUseCase) i.e(mobileOrderFinderDetailsActivityModule.provideFreezeArrivalWindowUseCase(freezeArrivalWindowUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FreezeArrivalWindowUseCase m295get() {
        return provideFreezeArrivalWindowUseCase(this.module, (FreezeArrivalWindowUseCaseImpl) this.implProvider.get());
    }
}
