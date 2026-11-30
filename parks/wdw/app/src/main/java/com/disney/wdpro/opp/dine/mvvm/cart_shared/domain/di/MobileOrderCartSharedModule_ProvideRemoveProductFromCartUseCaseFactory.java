package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderCartSharedModule_ProvideRemoveProductFromCartUseCaseFactory implements e<RemoveProductFromCartUseCase> {
    private final j<RemoveProductFromCartUseCaseImpl> implProvider;
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProvideRemoveProductFromCartUseCaseFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<RemoveProductFromCartUseCaseImpl> jVar) {
        this.module = mobileOrderCartSharedModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartSharedModule_ProvideRemoveProductFromCartUseCaseFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<RemoveProductFromCartUseCaseImpl> jVar) {
        return new MobileOrderCartSharedModule_ProvideRemoveProductFromCartUseCaseFactory(mobileOrderCartSharedModule, jVar);
    }

    public static RemoveProductFromCartUseCase provideRemoveProductFromCartUseCase(MobileOrderCartSharedModule mobileOrderCartSharedModule, RemoveProductFromCartUseCaseImpl removeProductFromCartUseCaseImpl) {
        return (RemoveProductFromCartUseCase) i.e(mobileOrderCartSharedModule.provideRemoveProductFromCartUseCase(removeProductFromCartUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoveProductFromCartUseCase m73get() {
        return provideRemoveProductFromCartUseCase(this.module, (RemoveProductFromCartUseCaseImpl) this.implProvider.get());
    }
}
