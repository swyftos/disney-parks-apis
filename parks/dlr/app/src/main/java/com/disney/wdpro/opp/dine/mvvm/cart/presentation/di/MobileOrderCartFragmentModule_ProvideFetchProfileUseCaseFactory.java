package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartFetchProfileUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideFetchProfileUseCaseFactory implements e<MobileOrderCartFetchProfileUseCase> {
    private final j<MobileOrderCartFetchProfileUseCase> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideFetchProfileUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartFetchProfileUseCase> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideFetchProfileUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartFetchProfileUseCase> jVar) {
        return new MobileOrderCartFragmentModule_ProvideFetchProfileUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static MobileOrderCartFetchProfileUseCase provideFetchProfileUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, MobileOrderCartFetchProfileUseCase mobileOrderCartFetchProfileUseCase) {
        return (MobileOrderCartFetchProfileUseCase) i.e(mobileOrderCartFragmentModule.provideFetchProfileUseCase(mobileOrderCartFetchProfileUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartFetchProfileUseCase m59get() {
        return provideFetchProfileUseCase(this.module, (MobileOrderCartFetchProfileUseCase) this.implProvider.get());
    }
}
