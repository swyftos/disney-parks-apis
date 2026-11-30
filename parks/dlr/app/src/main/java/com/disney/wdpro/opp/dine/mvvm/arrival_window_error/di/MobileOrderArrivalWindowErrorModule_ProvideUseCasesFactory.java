package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.AnalyticsDataProviderUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.BuildArrivalWindowErrorHeaderUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.BuildArrivalWindowErrorModelsUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.InitComponentsUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.MobileOrderArrivalWindowErrorUseCases;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.NavigateToMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ThawRecommendedOfferUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowErrorModule_ProvideUseCasesFactory implements e<MobileOrderArrivalWindowErrorUseCases> {
    private final j<AnalyticsDataProviderUseCase> analyticsDataProviderUseCaseProvider;
    private final j<BuildArrivalWindowErrorModelsUseCase> buildArrivalWindowErrorModelsUseCaseProvider;
    private final j<BuildArrivalWindowErrorHeaderUseCaseImpl> buildFacilityHeaderUseCaseProvider;
    private final j<InitComponentsUseCase> initComponentsUseCaseProvider;
    private final MobileOrderArrivalWindowErrorModule module;
    private final j<NavigateToMenuUseCase> navigateToMenuUseCaseProvider;
    private final j<ThawRecommendedOfferUseCase> thawRecommendedOfferUseCaseProvider;

    private MobileOrderArrivalWindowErrorModule_ProvideUseCasesFactory(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, j<InitComponentsUseCase> jVar, j<BuildArrivalWindowErrorHeaderUseCaseImpl> jVar2, j<BuildArrivalWindowErrorModelsUseCase> jVar3, j<NavigateToMenuUseCase> jVar4, j<ThawRecommendedOfferUseCase> jVar5, j<AnalyticsDataProviderUseCase> jVar6) {
        this.module = mobileOrderArrivalWindowErrorModule;
        this.initComponentsUseCaseProvider = jVar;
        this.buildFacilityHeaderUseCaseProvider = jVar2;
        this.buildArrivalWindowErrorModelsUseCaseProvider = jVar3;
        this.navigateToMenuUseCaseProvider = jVar4;
        this.thawRecommendedOfferUseCaseProvider = jVar5;
        this.analyticsDataProviderUseCaseProvider = jVar6;
    }

    public static MobileOrderArrivalWindowErrorModule_ProvideUseCasesFactory create(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, j<InitComponentsUseCase> jVar, j<BuildArrivalWindowErrorHeaderUseCaseImpl> jVar2, j<BuildArrivalWindowErrorModelsUseCase> jVar3, j<NavigateToMenuUseCase> jVar4, j<ThawRecommendedOfferUseCase> jVar5, j<AnalyticsDataProviderUseCase> jVar6) {
        return new MobileOrderArrivalWindowErrorModule_ProvideUseCasesFactory(mobileOrderArrivalWindowErrorModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MobileOrderArrivalWindowErrorUseCases provideUseCases(MobileOrderArrivalWindowErrorModule mobileOrderArrivalWindowErrorModule, InitComponentsUseCase initComponentsUseCase, BuildArrivalWindowErrorHeaderUseCaseImpl buildArrivalWindowErrorHeaderUseCaseImpl, BuildArrivalWindowErrorModelsUseCase buildArrivalWindowErrorModelsUseCase, NavigateToMenuUseCase navigateToMenuUseCase, ThawRecommendedOfferUseCase thawRecommendedOfferUseCase, AnalyticsDataProviderUseCase analyticsDataProviderUseCase) {
        return (MobileOrderArrivalWindowErrorUseCases) i.e(mobileOrderArrivalWindowErrorModule.provideUseCases(initComponentsUseCase, buildArrivalWindowErrorHeaderUseCaseImpl, buildArrivalWindowErrorModelsUseCase, navigateToMenuUseCase, thawRecommendedOfferUseCase, analyticsDataProviderUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderArrivalWindowErrorUseCases m14get() {
        return provideUseCases(this.module, (InitComponentsUseCase) this.initComponentsUseCaseProvider.get(), (BuildArrivalWindowErrorHeaderUseCaseImpl) this.buildFacilityHeaderUseCaseProvider.get(), (BuildArrivalWindowErrorModelsUseCase) this.buildArrivalWindowErrorModelsUseCaseProvider.get(), (NavigateToMenuUseCase) this.navigateToMenuUseCaseProvider.get(), (ThawRecommendedOfferUseCase) this.thawRecommendedOfferUseCaseProvider.get(), (AnalyticsDataProviderUseCase) this.analyticsDataProviderUseCaseProvider.get());
    }
}
