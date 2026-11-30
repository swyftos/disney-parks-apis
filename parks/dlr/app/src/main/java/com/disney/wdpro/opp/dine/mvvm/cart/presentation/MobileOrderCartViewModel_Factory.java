package com.disney.wdpro.opp.dine.mvvm.cart.presentation;

import com.disney.wdpro.opp.dine.analytics.CartScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartUseCases;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartViewModel_Factory implements tk0.e<MobileOrderCartViewModel> {
    private final tk0.j<CartScreenAnalyticsManager> cartScreenAnalyticsManagerProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileOrderCartEventRecorder> eventRecorderProvider;
    private final tk0.j<MobileOrderCartUseCases> useCasesProvider;

    private MobileOrderCartViewModel_Factory(tk0.j<yp.b> jVar, tk0.j<MobileOrderCartUseCases> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<MobileOrderCartEventRecorder> jVar4, tk0.j<CartScreenAnalyticsManager> jVar5) {
        this.dispatcherProvider = jVar;
        this.useCasesProvider = jVar2;
        this.copyProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.cartScreenAnalyticsManagerProvider = jVar5;
    }

    public static MobileOrderCartViewModel_Factory create(tk0.j<yp.b> jVar, tk0.j<MobileOrderCartUseCases> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<MobileOrderCartEventRecorder> jVar4, tk0.j<CartScreenAnalyticsManager> jVar5) {
        return new MobileOrderCartViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderCartViewModel newInstance(yp.b bVar, MobileOrderCartUseCases mobileOrderCartUseCases, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderCartEventRecorder mobileOrderCartEventRecorder, CartScreenAnalyticsManager cartScreenAnalyticsManager) {
        return new MobileOrderCartViewModel(bVar, mobileOrderCartUseCases, mobileOrderCopyProvider, mobileOrderCartEventRecorder, cartScreenAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartViewModel m50get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (MobileOrderCartUseCases) this.useCasesProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderCartEventRecorder) this.eventRecorderProvider.get(), (CartScreenAnalyticsManager) this.cartScreenAnalyticsManagerProvider.get());
    }
}
