package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideVnManagerUseCaseFactory implements e<VnManagerUseCase> {
    private final j<VnManagerUseCaseImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;

    private MobileOrderMyOrdersFragmentModule_ProvideVnManagerUseCaseFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<VnManagerUseCaseImpl> jVar) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideVnManagerUseCaseFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<VnManagerUseCaseImpl> jVar) {
        return new MobileOrderMyOrdersFragmentModule_ProvideVnManagerUseCaseFactory(mobileOrderMyOrdersFragmentModule, jVar);
    }

    public static VnManagerUseCase provideVnManagerUseCase(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, VnManagerUseCaseImpl vnManagerUseCaseImpl) {
        return (VnManagerUseCase) i.e(mobileOrderMyOrdersFragmentModule.provideVnManagerUseCase(vnManagerUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManagerUseCase m239get() {
        return provideVnManagerUseCase(this.module, (VnManagerUseCaseImpl) this.implProvider.get());
    }
}
