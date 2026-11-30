package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.ActiveOrdersUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterViewModel_Factory implements e<MobileOrderRouterViewModel> {
    private final j<ActiveOrdersUseCase> activeOrdersUseCaseProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;

    private MobileOrderRouterViewModel_Factory(j<yp.b> jVar, j<MobileOrderLiveConfigurations> jVar2, j<ActiveOrdersUseCase> jVar3) {
        this.dispatcherProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.activeOrdersUseCaseProvider = jVar3;
    }

    public static MobileOrderRouterViewModel_Factory create(j<yp.b> jVar, j<MobileOrderLiveConfigurations> jVar2, j<ActiveOrdersUseCase> jVar3) {
        return new MobileOrderRouterViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderRouterViewModel newInstance(yp.b bVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, ActiveOrdersUseCase activeOrdersUseCase) {
        return new MobileOrderRouterViewModel(bVar, mobileOrderLiveConfigurations, activeOrdersUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderRouterViewModel m318get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get(), (ActiveOrdersUseCase) this.activeOrdersUseCaseProvider.get());
    }
}
