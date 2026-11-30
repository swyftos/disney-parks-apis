package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowErrorModule_ProvideAnalyticsDataProviderUseCaseFactory implements e<AnalyticsDataProviderUseCase> {
    private final j<AnalyticsDataProviderUseCaseImpl> implProvider;
    private final MobileOrderArrivalWindowErrorModule module;

    private MobileOrderArrivalWindowErrorModule_ProvideAnalyticsDataProviderUseCaseFactory(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, j<AnalyticsDataProviderUseCaseImpl> jVar) {
        this.module = mobileOrderArrivalWindowErrorModule;
        this.implProvider = jVar;
    }

    public static MobileOrderArrivalWindowErrorModule_ProvideAnalyticsDataProviderUseCaseFactory create(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, j<AnalyticsDataProviderUseCaseImpl> jVar) {
        return new MobileOrderArrivalWindowErrorModule_ProvideAnalyticsDataProviderUseCaseFactory(mobileOrderArrivalWindowErrorModule, jVar);
    }

    public static AnalyticsDataProviderUseCase provideAnalyticsDataProviderUseCase(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, AnalyticsDataProviderUseCaseImpl analyticsDataProviderUseCaseImpl) {
        return (AnalyticsDataProviderUseCase) i.e(mobileOrderArrivalWindowErrorModule.provideAnalyticsDataProviderUseCase(analyticsDataProviderUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataProviderUseCase m12get() {
        return provideAnalyticsDataProviderUseCase(this.module, (AnalyticsDataProviderUseCaseImpl) this.implProvider.get());
    }
}
