package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideEditCartProductUseCaseFactory implements e<GetCartEntryUseCase> {
    private final j<GetCartEntryUseCaseImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideEditCartProductUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<GetCartEntryUseCaseImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideEditCartProductUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<GetCartEntryUseCaseImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideEditCartProductUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static GetCartEntryUseCase provideEditCartProductUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, GetCartEntryUseCaseImpl getCartEntryUseCaseImpl) {
        return (GetCartEntryUseCase) i.e(mobileOrderCartFragmentModule.provideEditCartProductUseCase(getCartEntryUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCartEntryUseCase m58get() {
        return provideEditCartProductUseCase(this.module, (GetCartEntryUseCaseImpl) this.implProvider.get());
    }
}
