package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideAnalyticsDataUseCaseFactory implements e<AnalyticsDataUseCase> {
    private final j<AnalyticsDataUseCaseImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideAnalyticsDataUseCaseFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<AnalyticsDataUseCaseImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideAnalyticsDataUseCaseFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<AnalyticsDataUseCaseImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideAnalyticsDataUseCaseFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static AnalyticsDataUseCase provideAnalyticsDataUseCase(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, AnalyticsDataUseCaseImpl analyticsDataUseCaseImpl) {
        return (AnalyticsDataUseCase) i.e(mobileOrderCartFragmentModule.provideAnalyticsDataUseCase(analyticsDataUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataUseCase m53get() {
        return provideAnalyticsDataUseCase(this.module, (AnalyticsDataUseCaseImpl) this.implProvider.get());
    }
}
