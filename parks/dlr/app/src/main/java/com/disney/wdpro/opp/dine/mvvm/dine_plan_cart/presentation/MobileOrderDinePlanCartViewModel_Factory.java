package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanUseCases;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartViewModel_Factory implements tk0.e<MobileOrderDinePlanCartViewModel> {
    private final j<MobileOrderDinePlanCartAnalytics> analyticsProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderDinePlanCartEvents> eventRecorderProvider;
    private final j<MobileOrderDinePlanUseCases> useCasesProvider;

    private MobileOrderDinePlanCartViewModel_Factory(j<yp.b> jVar, j<MobileOrderCopyProvider> jVar2, j<MobileOrderDinePlanUseCases> jVar3, j<MobileOrderDinePlanCartEvents> jVar4, j<MobileOrderDinePlanCartAnalytics> jVar5) {
        this.dispatcherProvider = jVar;
        this.copyProvider = jVar2;
        this.useCasesProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.analyticsProvider = jVar5;
    }

    public static MobileOrderDinePlanCartViewModel_Factory create(j<yp.b> jVar, j<MobileOrderCopyProvider> jVar2, j<MobileOrderDinePlanUseCases> jVar3, j<MobileOrderDinePlanCartEvents> jVar4, j<MobileOrderDinePlanCartAnalytics> jVar5) {
        return new MobileOrderDinePlanCartViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderDinePlanCartViewModel newInstance(yp.b bVar, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderDinePlanUseCases mobileOrderDinePlanUseCases, MobileOrderDinePlanCartEvents mobileOrderDinePlanCartEvents, MobileOrderDinePlanCartAnalytics mobileOrderDinePlanCartAnalytics) {
        return new MobileOrderDinePlanCartViewModel(bVar, mobileOrderCopyProvider, mobileOrderDinePlanUseCases, mobileOrderDinePlanCartEvents, mobileOrderDinePlanCartAnalytics);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartViewModel m113get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderDinePlanUseCases) this.useCasesProvider.get(), (MobileOrderDinePlanCartEvents) this.eventRecorderProvider.get(), (MobileOrderDinePlanCartAnalytics) this.analyticsProvider.get());
    }
}
