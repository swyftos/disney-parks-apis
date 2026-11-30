package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideProductListUseCaseFactory implements e<BuildProductListUseCase> {
    private final j<BuildProductListUseCaseImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideProductListUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<BuildProductListUseCaseImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideProductListUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<BuildProductListUseCaseImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideProductListUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static BuildProductListUseCase provideProductListUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, BuildProductListUseCaseImpl buildProductListUseCaseImpl) {
        return (BuildProductListUseCase) i.e(mobileOrderCartFragmentModule.provideProductListUseCase(buildProductListUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildProductListUseCase m66get() {
        return provideProductListUseCase(this.module, (BuildProductListUseCaseImpl) this.implProvider.get());
    }
}
