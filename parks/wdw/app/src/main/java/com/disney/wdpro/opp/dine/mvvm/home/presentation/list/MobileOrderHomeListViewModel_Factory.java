package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.navigation.MobileOrderHomeListNavigator;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeListViewModel_Factory implements jm0.e<MobileOrderHomeListViewModel> {
    private final jm0.j<MobileOrderHomeListAnalyticsManager> analyticsManagerProvider;
    private final jm0.j<MobileOrderCopyProvider> copyProvider;
    private final jm0.j<oq.b> dispatcherProvider;
    private final jm0.j<MobileOrderHomeListEventRecorder> listEventRecorderProvider;
    private final jm0.j<MobileOrderHomeListNavigator> navigatorProvider;
    private final jm0.j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeListViewModel_Factory(jm0.j<MobileOrderHomeUseCases> jVar, jm0.j<oq.b> jVar2, jm0.j<MobileOrderHomeListNavigator> jVar3, jm0.j<MobileOrderCopyProvider> jVar4, jm0.j<MobileOrderHomeListAnalyticsManager> jVar5, jm0.j<MobileOrderHomeListEventRecorder> jVar6) {
        this.useCasesProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.navigatorProvider = jVar3;
        this.copyProvider = jVar4;
        this.analyticsManagerProvider = jVar5;
        this.listEventRecorderProvider = jVar6;
    }

    public static MobileOrderHomeListViewModel_Factory create(jm0.j<MobileOrderHomeUseCases> jVar, jm0.j<oq.b> jVar2, jm0.j<MobileOrderHomeListNavigator> jVar3, jm0.j<MobileOrderCopyProvider> jVar4, jm0.j<MobileOrderHomeListAnalyticsManager> jVar5, jm0.j<MobileOrderHomeListEventRecorder> jVar6) {
        return new MobileOrderHomeListViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MobileOrderHomeListViewModel newInstance(MobileOrderHomeUseCases mobileOrderHomeUseCases, oq.b bVar, MobileOrderHomeListNavigator mobileOrderHomeListNavigator, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeListAnalyticsManager mobileOrderHomeListAnalyticsManager, MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder) {
        return new MobileOrderHomeListViewModel(mobileOrderHomeUseCases, bVar, mobileOrderHomeListNavigator, mobileOrderCopyProvider, mobileOrderHomeListAnalyticsManager, mobileOrderHomeListEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListViewModel m172get() {
        return newInstance((MobileOrderHomeUseCases) this.useCasesProvider.get(), (oq.b) this.dispatcherProvider.get(), (MobileOrderHomeListNavigator) this.navigatorProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeListAnalyticsManager) this.analyticsManagerProvider.get(), (MobileOrderHomeListEventRecorder) this.listEventRecorderProvider.get());
    }
}
