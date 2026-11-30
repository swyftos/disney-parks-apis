package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation;

import com.disney.wdpro.opp.dine.analytics.ArrivalWindowErrorAnalyticsManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.MobileOrderArrivalWindowErrorUseCases;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation.MobileOrderRecommendArrivalWindowNavigator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowErrorViewModel_Factory implements tk0.e<MobileOrderArrivalWindowErrorViewModel> {
    private final j<ArrivalWindowErrorAnalyticsManager> analyticsManagerProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<MobileOrderRecommendArrivalWindowNavigator> navigatorProvider;
    private final j<MobileOrderArrivalWindowErrorUseCases> useCasesProvider;

    private MobileOrderArrivalWindowErrorViewModel_Factory(j<yp.b> jVar, j<MobileOrderArrivalWindowErrorUseCases> jVar2, j<MobileOrderLiveConfigurations> jVar3, j<ArrivalWindowErrorAnalyticsManager> jVar4, j<MobileOrderRecommendArrivalWindowNavigator> jVar5, j<MobileOrderCopyProvider> jVar6) {
        this.dispatcherProvider = jVar;
        this.useCasesProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.analyticsManagerProvider = jVar4;
        this.navigatorProvider = jVar5;
        this.copyProvider = jVar6;
    }

    public static MobileOrderArrivalWindowErrorViewModel_Factory create(j<yp.b> jVar, j<MobileOrderArrivalWindowErrorUseCases> jVar2, j<MobileOrderLiveConfigurations> jVar3, j<ArrivalWindowErrorAnalyticsManager> jVar4, j<MobileOrderRecommendArrivalWindowNavigator> jVar5, j<MobileOrderCopyProvider> jVar6) {
        return new MobileOrderArrivalWindowErrorViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MobileOrderArrivalWindowErrorViewModel newInstance(yp.b bVar, MobileOrderArrivalWindowErrorUseCases mobileOrderArrivalWindowErrorUseCases, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager, MobileOrderRecommendArrivalWindowNavigator mobileOrderRecommendArrivalWindowNavigator, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderArrivalWindowErrorViewModel(bVar, mobileOrderArrivalWindowErrorUseCases, mobileOrderLiveConfigurations, arrivalWindowErrorAnalyticsManager, mobileOrderRecommendArrivalWindowNavigator, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderArrivalWindowErrorViewModel m22get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (MobileOrderArrivalWindowErrorUseCases) this.useCasesProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get(), (ArrivalWindowErrorAnalyticsManager) this.analyticsManagerProvider.get(), (MobileOrderRecommendArrivalWindowNavigator) this.navigatorProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
