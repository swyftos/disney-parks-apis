package com.disney.wdpro.opp.dine.mvvm.balance.di;

import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanBalanceModule_ProvideAnalyticsDataDinePlanBalanceUseCaseFactory implements e<AnalyticsDataDinePlanBalanceUseCase> {
    private final j<AnalyticsDataDinePlanBalanceUseCaseImpl> implProvider;
    private final MobileOrderDinePlanBalanceModule module;

    private MobileOrderDinePlanBalanceModule_ProvideAnalyticsDataDinePlanBalanceUseCaseFactory(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<AnalyticsDataDinePlanBalanceUseCaseImpl> jVar) {
        this.module = mobileOrderDinePlanBalanceModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanBalanceModule_ProvideAnalyticsDataDinePlanBalanceUseCaseFactory create(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<AnalyticsDataDinePlanBalanceUseCaseImpl> jVar) {
        return new MobileOrderDinePlanBalanceModule_ProvideAnalyticsDataDinePlanBalanceUseCaseFactory(mobileOrderDinePlanBalanceModule, jVar);
    }

    public static AnalyticsDataDinePlanBalanceUseCase provideAnalyticsDataDinePlanBalanceUseCase(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, AnalyticsDataDinePlanBalanceUseCaseImpl analyticsDataDinePlanBalanceUseCaseImpl) {
        return (AnalyticsDataDinePlanBalanceUseCase) i.e(mobileOrderDinePlanBalanceModule.provideAnalyticsDataDinePlanBalanceUseCase(analyticsDataDinePlanBalanceUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataDinePlanBalanceUseCase m24get() {
        return provideAnalyticsDataDinePlanBalanceUseCase(this.module, (AnalyticsDataDinePlanBalanceUseCaseImpl) this.implProvider.get());
    }
}
