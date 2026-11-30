package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.navigation.MobileOrderHomeListNavigator;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListViewModel_Factory implements tk0.e<MobileOrderHomeListViewModel> {
    private final tk0.j<MobileOrderHomeListAnalyticsManager> analyticsManagerProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileOrderHomeListEventRecorder> listEventRecorderProvider;
    private final tk0.j<MobileOrderHomeListNavigator> navigatorProvider;
    private final tk0.j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeListViewModel_Factory(tk0.j<MobileOrderHomeUseCases> jVar, tk0.j<yp.b> jVar2, tk0.j<MobileOrderHomeListNavigator> jVar3, tk0.j<MobileOrderCopyProvider> jVar4, tk0.j<MobileOrderHomeListAnalyticsManager> jVar5, tk0.j<MobileOrderHomeListEventRecorder> jVar6) {
        this.useCasesProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.navigatorProvider = jVar3;
        this.copyProvider = jVar4;
        this.analyticsManagerProvider = jVar5;
        this.listEventRecorderProvider = jVar6;
    }

    public static MobileOrderHomeListViewModel_Factory create(tk0.j<MobileOrderHomeUseCases> jVar, tk0.j<yp.b> jVar2, tk0.j<MobileOrderHomeListNavigator> jVar3, tk0.j<MobileOrderCopyProvider> jVar4, tk0.j<MobileOrderHomeListAnalyticsManager> jVar5, tk0.j<MobileOrderHomeListEventRecorder> jVar6) {
        return new MobileOrderHomeListViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MobileOrderHomeListViewModel newInstance(MobileOrderHomeUseCases mobileOrderHomeUseCases, yp.b bVar, MobileOrderHomeListNavigator mobileOrderHomeListNavigator, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeListAnalyticsManager mobileOrderHomeListAnalyticsManager, MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder) {
        return new MobileOrderHomeListViewModel(mobileOrderHomeUseCases, bVar, mobileOrderHomeListNavigator, mobileOrderCopyProvider, mobileOrderHomeListAnalyticsManager, mobileOrderHomeListEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListViewModel m172get() {
        return newInstance((MobileOrderHomeUseCases) this.useCasesProvider.get(), (yp.b) this.dispatcherProvider.get(), (MobileOrderHomeListNavigator) this.navigatorProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeListAnalyticsManager) this.analyticsManagerProvider.get(), (MobileOrderHomeListEventRecorder) this.listEventRecorderProvider.get());
    }
}
