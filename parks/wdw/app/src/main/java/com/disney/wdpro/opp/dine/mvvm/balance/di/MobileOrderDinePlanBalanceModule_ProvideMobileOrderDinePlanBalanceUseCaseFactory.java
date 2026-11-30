package com.disney.wdpro.opp.dine.mvvm.balance.di;

import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.AnalyticsDataDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.BuildListDinePlanBalanceUseCase;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.MobileOrderDinePlanBalanceUseCases;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderDinePlanBalanceModule_ProvideMobileOrderDinePlanBalanceUseCaseFactory implements e<MobileOrderDinePlanBalanceUseCases> {
    private final j<AnalyticsDataDinePlanBalanceUseCase> analyticsDataDinePlanBalanceUseCaseProvider;
    private final j<BuildListDinePlanBalanceUseCase> buildListDinePlanBalanceUseCaseProvider;
    private final MobileOrderDinePlanBalanceModule module;

    private MobileOrderDinePlanBalanceModule_ProvideMobileOrderDinePlanBalanceUseCaseFactory(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<BuildListDinePlanBalanceUseCase> jVar, j<AnalyticsDataDinePlanBalanceUseCase> jVar2) {
        this.module = mobileOrderDinePlanBalanceModule;
        this.buildListDinePlanBalanceUseCaseProvider = jVar;
        this.analyticsDataDinePlanBalanceUseCaseProvider = jVar2;
    }

    public static MobileOrderDinePlanBalanceModule_ProvideMobileOrderDinePlanBalanceUseCaseFactory create(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, j<BuildListDinePlanBalanceUseCase> jVar, j<AnalyticsDataDinePlanBalanceUseCase> jVar2) {
        return new MobileOrderDinePlanBalanceModule_ProvideMobileOrderDinePlanBalanceUseCaseFactory(mobileOrderDinePlanBalanceModule, jVar, jVar2);
    }

    public static MobileOrderDinePlanBalanceUseCases provideMobileOrderDinePlanBalanceUseCase(MobileOrderDinePlanBalanceModule mobileOrderDinePlanBalanceModule, BuildListDinePlanBalanceUseCase buildListDinePlanBalanceUseCase, AnalyticsDataDinePlanBalanceUseCase analyticsDataDinePlanBalanceUseCase) {
        return (MobileOrderDinePlanBalanceUseCases) i.e(mobileOrderDinePlanBalanceModule.provideMobileOrderDinePlanBalanceUseCase(buildListDinePlanBalanceUseCase, analyticsDataDinePlanBalanceUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanBalanceUseCases m25get() {
        return provideMobileOrderDinePlanBalanceUseCase(this.module, (BuildListDinePlanBalanceUseCase) this.buildListDinePlanBalanceUseCaseProvider.get(), (AnalyticsDataDinePlanBalanceUseCase) this.analyticsDataDinePlanBalanceUseCaseProvider.get());
    }
}
