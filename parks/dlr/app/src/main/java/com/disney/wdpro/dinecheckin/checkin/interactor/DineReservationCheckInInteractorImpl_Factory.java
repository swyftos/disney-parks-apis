package com.disney.wdpro.dinecheckin.checkin.interactor;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineReservationCheckInInteractorImpl_Factory implements e<DineReservationCheckInInteractorImpl> {
    private final j<n> appConfigurationProvider;
    private final j<CheckInAnalyticsHelper> checkInAnalyticsHelperProvider;
    private final j<CheckInApiManager> checkInApiManagerProvider;
    private final j<DineCheckInConfiguration> checkInConfigurationProvider;
    private final j<CheckInEventHelper> checkInEventHelperProvider;
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DineReservationDataProvider> dineReservationDataProvider;
    private final j<DineCheckInReservationDetailsEventRecorder> eventRecorderProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> eventRecorderResourceWrapperProvider;
    private final j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final j<l> locationMonitorProvider;
    private final j<x> timeProvider;

    private DineReservationCheckInInteractorImpl_Factory(j<CheckInApiManager> jVar, j<DineCheckInCopyProvider> jVar2, j<CheckInAnalyticsHelper> jVar3, j<DineReservationDataProvider> jVar4, j<n> jVar5, j<CheckInEventHelper> jVar6, j<x> jVar7, j<l> jVar8, j<DineCheckInConfiguration> jVar9, j<DineCheckInReservationDetailsEventRecorder> jVar10, j<DineCheckInEventRecorderResourceWrapper> jVar11, j<DineCheckInGeolocationEventRecorder> jVar12, j<CheckInSession> jVar13) {
        this.checkInApiManagerProvider = jVar;
        this.copyProvider = jVar2;
        this.checkInAnalyticsHelperProvider = jVar3;
        this.dineReservationDataProvider = jVar4;
        this.appConfigurationProvider = jVar5;
        this.checkInEventHelperProvider = jVar6;
        this.timeProvider = jVar7;
        this.locationMonitorProvider = jVar8;
        this.checkInConfigurationProvider = jVar9;
        this.eventRecorderProvider = jVar10;
        this.eventRecorderResourceWrapperProvider = jVar11;
        this.geolocationEventRecorderProvider = jVar12;
        this.checkInSessionProvider = jVar13;
    }

    public static DineReservationCheckInInteractorImpl_Factory create(j<CheckInApiManager> jVar, j<DineCheckInCopyProvider> jVar2, j<CheckInAnalyticsHelper> jVar3, j<DineReservationDataProvider> jVar4, j<n> jVar5, j<CheckInEventHelper> jVar6, j<x> jVar7, j<l> jVar8, j<DineCheckInConfiguration> jVar9, j<DineCheckInReservationDetailsEventRecorder> jVar10, j<DineCheckInEventRecorderResourceWrapper> jVar11, j<DineCheckInGeolocationEventRecorder> jVar12, j<CheckInSession> jVar13) {
        return new DineReservationCheckInInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static DineReservationCheckInInteractorImpl newInstance(CheckInApiManager checkInApiManager, DineCheckInCopyProvider dineCheckInCopyProvider, CheckInAnalyticsHelper checkInAnalyticsHelper, DineReservationDataProvider dineReservationDataProvider, n nVar, CheckInEventHelper checkInEventHelper, x xVar, l lVar, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInReservationDetailsEventRecorder dineCheckInReservationDetailsEventRecorder, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, CheckInSession checkInSession) {
        return new DineReservationCheckInInteractorImpl(checkInApiManager, dineCheckInCopyProvider, checkInAnalyticsHelper, dineReservationDataProvider, nVar, checkInEventHelper, xVar, lVar, dineCheckInConfiguration, dineCheckInReservationDetailsEventRecorder, dineCheckInEventRecorderResourceWrapper, dineCheckInGeolocationEventRecorder, checkInSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationCheckInInteractorImpl m19get() {
        return newInstance((CheckInApiManager) this.checkInApiManagerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (CheckInAnalyticsHelper) this.checkInAnalyticsHelperProvider.get(), (DineReservationDataProvider) this.dineReservationDataProvider.get(), (n) this.appConfigurationProvider.get(), (CheckInEventHelper) this.checkInEventHelperProvider.get(), (x) this.timeProvider.get(), (l) this.locationMonitorProvider.get(), (DineCheckInConfiguration) this.checkInConfigurationProvider.get(), (DineCheckInReservationDetailsEventRecorder) this.eventRecorderProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.eventRecorderResourceWrapperProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get(), (CheckInSession) this.checkInSessionProvider.get());
    }
}
