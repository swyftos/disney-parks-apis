package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation.MobileOrderRecommendArrivalWindowNavigator;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class NavigateToMenuUseCase_Factory implements e<NavigateToMenuUseCase> {
    private final j<MobileOrderRecommendArrivalWindowNavigator> navigatorProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<MobileOrderArrivalWindowErrorRepository> repositoryProvider;

    private NavigateToMenuUseCase_Factory(j<MobileOrderRecommendArrivalWindowNavigator> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2, j<OppTimeFormatter> jVar3) {
        this.navigatorProvider = jVar;
        this.repositoryProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
    }

    public static NavigateToMenuUseCase_Factory create(j<MobileOrderRecommendArrivalWindowNavigator> jVar, j<MobileOrderArrivalWindowErrorRepository> jVar2, j<OppTimeFormatter> jVar3) {
        return new NavigateToMenuUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static NavigateToMenuUseCase newInstance(MobileOrderRecommendArrivalWindowNavigator mobileOrderRecommendArrivalWindowNavigator, MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository, OppTimeFormatter oppTimeFormatter) {
        return new NavigateToMenuUseCase(mobileOrderRecommendArrivalWindowNavigator, mobileOrderArrivalWindowErrorRepository, oppTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigateToMenuUseCase m19get() {
        return newInstance((MobileOrderRecommendArrivalWindowNavigator) this.navigatorProvider.get(), (MobileOrderArrivalWindowErrorRepository) this.repositoryProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get());
    }
}
