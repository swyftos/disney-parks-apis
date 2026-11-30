package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.GetJwtUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.ProcessMyOrdersUseCase;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideMyOrdersUsesCasesFactory implements e<MyOrdersUsesCases> {
    private final j<GetJwtUseCase> jwtUseCaseProvider;
    private final MobileOrderMyOrdersFragmentModule module;
    private final j<ProcessMyOrdersUseCase> processMyOrdersUseCaseProvider;
    private final j<VnManagerUseCase> vnManagerUseCaseProvider;

    private MobileOrderMyOrdersFragmentModule_ProvideMyOrdersUsesCasesFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<GetJwtUseCase> jVar, j<VnManagerUseCase> jVar2, j<ProcessMyOrdersUseCase> jVar3) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.jwtUseCaseProvider = jVar;
        this.vnManagerUseCaseProvider = jVar2;
        this.processMyOrdersUseCaseProvider = jVar3;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideMyOrdersUsesCasesFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<GetJwtUseCase> jVar, j<VnManagerUseCase> jVar2, j<ProcessMyOrdersUseCase> jVar3) {
        return new MobileOrderMyOrdersFragmentModule_ProvideMyOrdersUsesCasesFactory(mobileOrderMyOrdersFragmentModule, jVar, jVar2, jVar3);
    }

    public static MyOrdersUsesCases provideMyOrdersUsesCases(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, GetJwtUseCase getJwtUseCase, VnManagerUseCase vnManagerUseCase, ProcessMyOrdersUseCase processMyOrdersUseCase) {
        return (MyOrdersUsesCases) i.e(mobileOrderMyOrdersFragmentModule.provideMyOrdersUsesCases(getJwtUseCase, vnManagerUseCase, processMyOrdersUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyOrdersUsesCases m235get() {
        return provideMyOrdersUsesCases(this.module, (GetJwtUseCase) this.jwtUseCaseProvider.get(), (VnManagerUseCase) this.vnManagerUseCaseProvider.get(), (ProcessMyOrdersUseCase) this.processMyOrdersUseCaseProvider.get());
    }
}
