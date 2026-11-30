package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideProcessOrdersUseCaseFactory implements e<ProcessMyOrdersUseCase> {
    private final j<ProcessMyOrdersUseCaseImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;

    private MobileOrderMyOrdersFragmentModule_ProvideProcessOrdersUseCaseFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ProcessMyOrdersUseCaseImpl> jVar) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideProcessOrdersUseCaseFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ProcessMyOrdersUseCaseImpl> jVar) {
        return new MobileOrderMyOrdersFragmentModule_ProvideProcessOrdersUseCaseFactory(mobileOrderMyOrdersFragmentModule, jVar);
    }

    public static ProcessMyOrdersUseCase provideProcessOrdersUseCase(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, ProcessMyOrdersUseCaseImpl processMyOrdersUseCaseImpl) {
        return (ProcessMyOrdersUseCase) i.e(mobileOrderMyOrdersFragmentModule.provideProcessOrdersUseCase(processMyOrdersUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProcessMyOrdersUseCase m237get() {
        return provideProcessOrdersUseCase(this.module, (ProcessMyOrdersUseCaseImpl) this.implProvider.get());
    }
}
