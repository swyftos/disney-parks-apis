package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation;

import com.disney.wdpro.opp.dine.analytics.MyOrdersScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.MyOrdersUsesCases;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersViewModel_Factory implements e<MobileOrderMyOrdersViewModel> {
    private final j<OppAnalyticsHelper> analyticsHelperProvider;
    private final j<MyOrdersScreenAnalyticsManager> analyticsManagerProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MyOrdersUsesCases> usesCasesProvider;
    private final j<MobileOrderVnEventRecorder> vnEventRecorderProvider;

    private MobileOrderMyOrdersViewModel_Factory(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<MyOrdersScreenAnalyticsManager> jVar3, j<MyOrdersUsesCases> jVar4, j<MobileOrderVnEventRecorder> jVar5, j<MobileOrderCopyProvider> jVar6) {
        this.dispatcherProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.analyticsManagerProvider = jVar3;
        this.usesCasesProvider = jVar4;
        this.vnEventRecorderProvider = jVar5;
        this.copyProvider = jVar6;
    }

    public static MobileOrderMyOrdersViewModel_Factory create(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<MyOrdersScreenAnalyticsManager> jVar3, j<MyOrdersUsesCases> jVar4, j<MobileOrderVnEventRecorder> jVar5, j<MobileOrderCopyProvider> jVar6) {
        return new MobileOrderMyOrdersViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MobileOrderMyOrdersViewModel newInstance(yp.b bVar, OppAnalyticsHelper oppAnalyticsHelper, MyOrdersScreenAnalyticsManager myOrdersScreenAnalyticsManager, MyOrdersUsesCases myOrdersUsesCases, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderMyOrdersViewModel(bVar, oppAnalyticsHelper, myOrdersScreenAnalyticsManager, myOrdersUsesCases, mobileOrderVnEventRecorder, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMyOrdersViewModel m248get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (OppAnalyticsHelper) this.analyticsHelperProvider.get(), (MyOrdersScreenAnalyticsManager) this.analyticsManagerProvider.get(), (MyOrdersUsesCases) this.usesCasesProvider.get(), (MobileOrderVnEventRecorder) this.vnEventRecorderProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
