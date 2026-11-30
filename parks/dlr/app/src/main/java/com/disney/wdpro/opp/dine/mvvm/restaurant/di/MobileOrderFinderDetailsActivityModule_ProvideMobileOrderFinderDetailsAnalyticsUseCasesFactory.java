package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsAnalyticsUseCasesFactory implements e<MobileOrderFinderDetailsAnalyticsUseCase> {
    private final j<MobileOrderFinderDetailsAnalyticsUseCaseImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsAnalyticsUseCasesFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailsAnalyticsUseCaseImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsAnalyticsUseCasesFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailsAnalyticsUseCaseImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsAnalyticsUseCasesFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static MobileOrderFinderDetailsAnalyticsUseCase provideMobileOrderFinderDetailsAnalyticsUseCases(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, MobileOrderFinderDetailsAnalyticsUseCaseImpl mobileOrderFinderDetailsAnalyticsUseCaseImpl) {
        return (MobileOrderFinderDetailsAnalyticsUseCase) i.e(mobileOrderFinderDetailsActivityModule.provideMobileOrderFinderDetailsAnalyticsUseCases(mobileOrderFinderDetailsAnalyticsUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsAnalyticsUseCase m297get() {
        return provideMobileOrderFinderDetailsAnalyticsUseCases(this.module, (MobileOrderFinderDetailsAnalyticsUseCaseImpl) this.implProvider.get());
    }
}
