package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideFetchArrivalWindowsUseCaseFactory implements e<FetchArrivalWindowsUseCase> {
    private final j<FetchArrivalWindowsUseCaseImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideFetchArrivalWindowsUseCaseFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FetchArrivalWindowsUseCaseImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideFetchArrivalWindowsUseCaseFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<FetchArrivalWindowsUseCaseImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideFetchArrivalWindowsUseCaseFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static FetchArrivalWindowsUseCase provideFetchArrivalWindowsUseCase(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, FetchArrivalWindowsUseCaseImpl fetchArrivalWindowsUseCaseImpl) {
        return (FetchArrivalWindowsUseCase) i.e(mobileOrderFinderDetailsActivityModule.provideFetchArrivalWindowsUseCase(fetchArrivalWindowsUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchArrivalWindowsUseCase m294get() {
        return provideFetchArrivalWindowsUseCase(this.module, (FetchArrivalWindowsUseCaseImpl) this.implProvider.get());
    }
}
