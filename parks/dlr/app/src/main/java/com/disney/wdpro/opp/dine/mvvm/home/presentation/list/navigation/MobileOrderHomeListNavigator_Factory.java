package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.navigation;

import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListNavigator_Factory implements e<MobileOrderHomeListNavigator> {
    private final j<y0> facilityConfigProvider;
    private final j<NavigationProvider> navigationProvider;

    private MobileOrderHomeListNavigator_Factory(j<NavigationProvider> jVar, j<y0> jVar2) {
        this.navigationProvider = jVar;
        this.facilityConfigProvider = jVar2;
    }

    public static MobileOrderHomeListNavigator_Factory create(j<NavigationProvider> jVar, j<y0> jVar2) {
        return new MobileOrderHomeListNavigator_Factory(jVar, jVar2);
    }

    public static MobileOrderHomeListNavigator newInstance(NavigationProvider navigationProvider, y0 y0Var) {
        return new MobileOrderHomeListNavigator(navigationProvider, y0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListNavigator m179get() {
        return newInstance((NavigationProvider) this.navigationProvider.get(), (y0) this.facilityConfigProvider.get());
    }
}
