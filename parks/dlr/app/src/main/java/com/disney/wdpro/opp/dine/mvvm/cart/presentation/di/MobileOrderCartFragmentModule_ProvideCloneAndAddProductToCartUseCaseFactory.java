package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideCloneAndAddProductToCartUseCaseFactory implements e<CloneAndAddProductToCartUseCase> {
    private final j<CloneAndAddProductToCartUseCaseImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideCloneAndAddProductToCartUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<CloneAndAddProductToCartUseCaseImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideCloneAndAddProductToCartUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<CloneAndAddProductToCartUseCaseImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideCloneAndAddProductToCartUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static CloneAndAddProductToCartUseCase provideCloneAndAddProductToCartUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, CloneAndAddProductToCartUseCaseImpl cloneAndAddProductToCartUseCaseImpl) {
        return (CloneAndAddProductToCartUseCase) i.e(mobileOrderCartFragmentModule.provideCloneAndAddProductToCartUseCase(cloneAndAddProductToCartUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CloneAndAddProductToCartUseCase m57get() {
        return provideCloneAndAddProductToCartUseCase(this.module, (CloneAndAddProductToCartUseCaseImpl) this.implProvider.get());
    }
}
