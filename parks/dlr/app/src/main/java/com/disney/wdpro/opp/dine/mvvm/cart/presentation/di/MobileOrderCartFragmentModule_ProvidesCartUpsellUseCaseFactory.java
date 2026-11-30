package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvidesCartUpsellUseCaseFactory implements e<GetCartUpsellUseCase> {
    private final j<GetCartUpsellUseCaseImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvidesCartUpsellUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<GetCartUpsellUseCaseImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvidesCartUpsellUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<GetCartUpsellUseCaseImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvidesCartUpsellUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static GetCartUpsellUseCase providesCartUpsellUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, GetCartUpsellUseCaseImpl getCartUpsellUseCaseImpl) {
        return (GetCartUpsellUseCase) i.e(mobileOrderCartFragmentModule.providesCartUpsellUseCase(getCartUpsellUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCartUpsellUseCase m67get() {
        return providesCartUpsellUseCase(this.module, (GetCartUpsellUseCaseImpl) this.implProvider.get());
    }
}
