package com.disney.wdpro.dinecheckin.precheckin.loading;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInLoadingViewModel_Factory implements e<PreCheckInLoadingViewModel> {
    private final j<CheckInAnalyticsHelper> analyticsHelperProvider;
    private final j<n> appConfigurationProvider;
    private final j<CheckInApiManager> checkInApiManagerProvider;
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final j<DineReservationDataProvider> dineReservationDataProvider;
    private final j<DispatcherProvider> dispatchersProvider;
    private final j<PreCheckInEventRecorder> eventRecorderProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> eventRecorderResourceWrapperProvider;
    private final j<l> locationMonitorProvider;
    private final j<DinePreCheckInActivityNavigator> navigatorProvider;
    private final j<x> timeProvider;

    private PreCheckInLoadingViewModel_Factory(j<DinePreCheckInActivityNavigator> jVar, j<DineReservationDataProvider> jVar2, j<l> jVar3, j<CheckInApiManager> jVar4, j<DispatcherProvider> jVar5, j<n> jVar6, j<CheckInAnalyticsHelper> jVar7, j<x> jVar8, j<DineCheckInConfiguration> jVar9, j<DineCheckInCopyProvider> jVar10, j<CheckInSession> jVar11, j<PreCheckInEventRecorder> jVar12, j<DineCheckInEventRecorderResourceWrapper> jVar13) {
        this.navigatorProvider = jVar;
        this.dineReservationDataProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.checkInApiManagerProvider = jVar4;
        this.dispatchersProvider = jVar5;
        this.appConfigurationProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.timeProvider = jVar8;
        this.dineCheckInConfigurationProvider = jVar9;
        this.copyProvider = jVar10;
        this.checkInSessionProvider = jVar11;
        this.eventRecorderProvider = jVar12;
        this.eventRecorderResourceWrapperProvider = jVar13;
    }

    public static PreCheckInLoadingViewModel_Factory create(j<DinePreCheckInActivityNavigator> jVar, j<DineReservationDataProvider> jVar2, j<l> jVar3, j<CheckInApiManager> jVar4, j<DispatcherProvider> jVar5, j<n> jVar6, j<CheckInAnalyticsHelper> jVar7, j<x> jVar8, j<DineCheckInConfiguration> jVar9, j<DineCheckInCopyProvider> jVar10, j<CheckInSession> jVar11, j<PreCheckInEventRecorder> jVar12, j<DineCheckInEventRecorderResourceWrapper> jVar13) {
        return new PreCheckInLoadingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static PreCheckInLoadingViewModel newInstance(DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator, DineReservationDataProvider dineReservationDataProvider, l lVar, CheckInApiManager checkInApiManager, DispatcherProvider dispatcherProvider, n nVar, CheckInAnalyticsHelper checkInAnalyticsHelper, x xVar, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInCopyProvider dineCheckInCopyProvider, CheckInSession checkInSession, PreCheckInEventRecorder preCheckInEventRecorder, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        return new PreCheckInLoadingViewModel(dinePreCheckInActivityNavigator, dineReservationDataProvider, lVar, checkInApiManager, dispatcherProvider, nVar, checkInAnalyticsHelper, xVar, dineCheckInConfiguration, dineCheckInCopyProvider, checkInSession, preCheckInEventRecorder, dineCheckInEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreCheckInLoadingViewModel m158get() {
        return newInstance((DinePreCheckInActivityNavigator) this.navigatorProvider.get(), (DineReservationDataProvider) this.dineReservationDataProvider.get(), (l) this.locationMonitorProvider.get(), (CheckInApiManager) this.checkInApiManagerProvider.get(), (DispatcherProvider) this.dispatchersProvider.get(), (n) this.appConfigurationProvider.get(), (CheckInAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (CheckInSession) this.checkInSessionProvider.get(), (PreCheckInEventRecorder) this.eventRecorderProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.eventRecorderResourceWrapperProvider.get());
    }
}
