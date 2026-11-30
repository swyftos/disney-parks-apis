package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartOrderTotalUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideOrderTotalUseCaseFactory implements e<MobileOrderCartOrderTotalUseCase> {
    private final j<MobileOrderCartOrderTotalUseCase> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideOrderTotalUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartOrderTotalUseCase> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideOrderTotalUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<MobileOrderCartOrderTotalUseCase> jVar) {
        return new MobileOrderCartFragmentModule_ProvideOrderTotalUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static MobileOrderCartOrderTotalUseCase provideOrderTotalUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, MobileOrderCartOrderTotalUseCase mobileOrderCartOrderTotalUseCase) {
        return (MobileOrderCartOrderTotalUseCase) i.e(mobileOrderCartFragmentModule.provideOrderTotalUseCase(mobileOrderCartOrderTotalUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartOrderTotalUseCase m64get() {
        return provideOrderTotalUseCase(this.module, (MobileOrderCartOrderTotalUseCase) this.implProvider.get());
    }
}
