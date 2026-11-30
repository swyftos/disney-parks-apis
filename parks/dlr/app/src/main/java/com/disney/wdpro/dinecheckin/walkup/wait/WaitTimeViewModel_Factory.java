package com.disney.wdpro.dinecheckin.walkup.wait;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator;
import com.disney.wdpro.dinecheckin.walkup.wait.use_cases.WaitTimeUseCases;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeViewModel_Factory implements tk0.e<WaitTimeViewModel> {
    private final j<n> appConfigurationProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<CheckInSession> checkInSessionProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final j<DineCheckInWaitTimesEventRecorder> dineCheckInWaitTimesEventRecorderProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final j<DispatcherProvider> dispatcherProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> eventRecordercopyProvider;
    private final j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l> locationMonitorProvider;
    private final j<WaiTimeHeaderNavigator> navigatorProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;
    private final j<WaitTimeUseCases> waitTimeUseCasesProvider;
    private final j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;
    private final j<WalkUpListActivityNavigator> walkUpListActivityNavigatorProvider;
    private final j<DineWalkUpListDataStorageManager> walkUpListDataStorageManagerProvider;

    private WaitTimeViewModel_Factory(j<com.disney.wdpro.facilityui.manager.n> jVar, j<WaiTimeHeaderNavigator> jVar2, j<WalkUpListActivityNavigator> jVar3, j<DiningReservationWalkUpManager> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<WalkUpAnalyticsHelper> jVar6, j<l> jVar7, j<ProfileManager> jVar8, j<n> jVar9, j<LiveConfigurations> jVar10, j<DineWalkUpListDataStorageManager> jVar11, j<DispatcherProvider> jVar12, j<DestinationCode> jVar13, j<DineCheckInConfiguration> jVar14, j<DineCheckInWaitTimesEventRecorder> jVar15, j<DineCheckInEventRecorderResourceWrapper> jVar16, j<DineCheckInGeolocationEventRecorder> jVar17, j<DineCheckInCopyProvider> jVar18, j<CheckInSession> jVar19, j<WaitTimeUseCases> jVar20) {
        this.syncFacilityManagerProvider = jVar;
        this.navigatorProvider = jVar2;
        this.walkUpListActivityNavigatorProvider = jVar3;
        this.diningReservationWalkUpManagerProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.walkUpAnalyticsHelperProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.profileManagerProvider = jVar8;
        this.appConfigurationProvider = jVar9;
        this.liveConfigurationsProvider = jVar10;
        this.walkUpListDataStorageManagerProvider = jVar11;
        this.dispatcherProvider = jVar12;
        this.destinationCodeProvider = jVar13;
        this.dineCheckInConfigurationProvider = jVar14;
        this.dineCheckInWaitTimesEventRecorderProvider = jVar15;
        this.eventRecordercopyProvider = jVar16;
        this.geolocationEventRecorderProvider = jVar17;
        this.copyProvider = jVar18;
        this.checkInSessionProvider = jVar19;
        this.waitTimeUseCasesProvider = jVar20;
    }

    public static WaitTimeViewModel_Factory create(j<com.disney.wdpro.facilityui.manager.n> jVar, j<WaiTimeHeaderNavigator> jVar2, j<WalkUpListActivityNavigator> jVar3, j<DiningReservationWalkUpManager> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<WalkUpAnalyticsHelper> jVar6, j<l> jVar7, j<ProfileManager> jVar8, j<n> jVar9, j<LiveConfigurations> jVar10, j<DineWalkUpListDataStorageManager> jVar11, j<DispatcherProvider> jVar12, j<DestinationCode> jVar13, j<DineCheckInConfiguration> jVar14, j<DineCheckInWaitTimesEventRecorder> jVar15, j<DineCheckInEventRecorderResourceWrapper> jVar16, j<DineCheckInGeolocationEventRecorder> jVar17, j<DineCheckInCopyProvider> jVar18, j<CheckInSession> jVar19, j<WaitTimeUseCases> jVar20) {
        return new WaitTimeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static WaitTimeViewModel newInstance(com.disney.wdpro.facilityui.manager.n nVar, WaiTimeHeaderNavigator waiTimeHeaderNavigator, WalkUpListActivityNavigator walkUpListActivityNavigator, DiningReservationWalkUpManager diningReservationWalkUpManager, com.disney.wdpro.httpclient.authentication.f fVar, WalkUpAnalyticsHelper walkUpAnalyticsHelper, l lVar, ProfileManager profileManager, n nVar2, LiveConfigurations liveConfigurations, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, DispatcherProvider dispatcherProvider, DestinationCode destinationCode, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInWaitTimesEventRecorder dineCheckInWaitTimesEventRecorder, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider, CheckInSession checkInSession, WaitTimeUseCases waitTimeUseCases) {
        return new WaitTimeViewModel(nVar, waiTimeHeaderNavigator, walkUpListActivityNavigator, diningReservationWalkUpManager, fVar, walkUpAnalyticsHelper, lVar, profileManager, nVar2, liveConfigurations, dineWalkUpListDataStorageManager, dispatcherProvider, destinationCode, dineCheckInConfiguration, dineCheckInWaitTimesEventRecorder, dineCheckInEventRecorderResourceWrapper, dineCheckInGeolocationEventRecorder, dineCheckInCopyProvider, checkInSession, waitTimeUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeViewModel m222get() {
        return newInstance((com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (WaiTimeHeaderNavigator) this.navigatorProvider.get(), (WalkUpListActivityNavigator) this.walkUpListActivityNavigatorProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (l) this.locationMonitorProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (n) this.appConfigurationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (DineWalkUpListDataStorageManager) this.walkUpListDataStorageManagerProvider.get(), (DispatcherProvider) this.dispatcherProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DineCheckInWaitTimesEventRecorder) this.dineCheckInWaitTimesEventRecorderProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.eventRecordercopyProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (CheckInSession) this.checkInSessionProvider.get(), (WaitTimeUseCases) this.waitTimeUseCasesProvider.get());
    }
}
