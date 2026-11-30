package com.disney.wdpro.opp.dine.mvvm.balance.di;

import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanBalanceModule_ProvideShowDinePlanBalanceUseCaseFactory implements e<BuildListDinePlanBalanceUseCase> {
    private final j<BuildListDinePlanBalanceUseCaseImpl> implProvider;
    private final MobileOrderDinePlanBalanceModule module;

    private MobileOrderDinePlanBalanceModule_ProvideShowDinePlanBalanceUseCaseFactory(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<BuildListDinePlanBalanceUseCaseImpl> jVar) {
        this.module = mobileOrderDinePlanBalanceModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanBalanceModule_ProvideShowDinePlanBalanceUseCaseFactory create(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<BuildListDinePlanBalanceUseCaseImpl> jVar) {
        return new MobileOrderDinePlanBalanceModule_ProvideShowDinePlanBalanceUseCaseFactory(mobileOrderDinePlanBalanceModule, jVar);
    }

    public static BuildListDinePlanBalanceUseCase provideShowDinePlanBalanceUseCase(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, BuildListDinePlanBalanceUseCaseImpl buildListDinePlanBalanceUseCaseImpl) {
        return (BuildListDinePlanBalanceUseCase) i.e(mobileOrderDinePlanBalanceModule.provideShowDinePlanBalanceUseCase(buildListDinePlanBalanceUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuildListDinePlanBalanceUseCase m26get() {
        return provideShowDinePlanBalanceUseCase(this.module, (BuildListDinePlanBalanceUseCaseImpl) this.implProvider.get());
    }
}
