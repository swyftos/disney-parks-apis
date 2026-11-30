package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation;

import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRecommendArrivalWindowNavigator_Factory implements e<MobileOrderRecommendArrivalWindowNavigator> {
    private final j<NavigationProvider> navigationProvider;

    private MobileOrderRecommendArrivalWindowNavigator_Factory(j<NavigationProvider> jVar) {
        this.navigationProvider = jVar;
    }

    public static MobileOrderRecommendArrivalWindowNavigator_Factory create(j<NavigationProvider> jVar) {
        return new MobileOrderRecommendArrivalWindowNavigator_Factory(jVar);
    }

    public static MobileOrderRecommendArrivalWindowNavigator newInstance(NavigationProvider navigationProvider) {
        return new MobileOrderRecommendArrivalWindowNavigator(navigationProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderRecommendArrivalWindowNavigator m23get() {
        return newInstance((NavigationProvider) this.navigationProvider.get());
    }
}
