package com.disney.wdpro.dinecheckin.walkup.search;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.managers.MakeAReservationScreenAnalyticsManager;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.DestinationCode;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpSearchViewModel_Factory implements e<WalkUpSearchViewModel> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final j<DispatcherProvider> dispatcherProvider;
    private final j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final j<l> locationMonitorProvider;
    private final j<MakeAReservationScreenAnalyticsManager> makeAReservationScreenAnalyticsManagerProvider;
    private final j<p> syncFacilityManagerProvider;

    private WalkUpSearchViewModel_Factory(j<p> jVar, j<DineCheckInCopyProvider> jVar2, j<DiningReservationWalkUpManager> jVar3, j<l> jVar4, j<DestinationCode> jVar5, j<MakeAReservationScreenAnalyticsManager> jVar6, j<DineCheckInConfiguration> jVar7, j<DispatcherProvider> jVar8, j<AuthenticationManager> jVar9, j<DineCheckInGeolocationEventRecorder> jVar10) {
        this.syncFacilityManagerProvider = jVar;
        this.copyProvider = jVar2;
        this.diningReservationWalkUpManagerProvider = jVar3;
        this.locationMonitorProvider = jVar4;
        this.destinationCodeProvider = jVar5;
        this.makeAReservationScreenAnalyticsManagerProvider = jVar6;
        this.dineCheckInConfigurationProvider = jVar7;
        this.dispatcherProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.geolocationEventRecorderProvider = jVar10;
    }

    public static WalkUpSearchViewModel_Factory create(j<p> jVar, j<DineCheckInCopyProvider> jVar2, j<DiningReservationWalkUpManager> jVar3, j<l> jVar4, j<DestinationCode> jVar5, j<MakeAReservationScreenAnalyticsManager> jVar6, j<DineCheckInConfiguration> jVar7, j<DispatcherProvider> jVar8, j<AuthenticationManager> jVar9, j<DineCheckInGeolocationEventRecorder> jVar10) {
        return new WalkUpSearchViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static WalkUpSearchViewModel newInstance(p pVar, DineCheckInCopyProvider dineCheckInCopyProvider, DiningReservationWalkUpManager diningReservationWalkUpManager, l lVar, DestinationCode destinationCode, MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager, DineCheckInConfiguration dineCheckInConfiguration, DispatcherProvider dispatcherProvider, AuthenticationManager authenticationManager, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder) {
        return new WalkUpSearchViewModel(pVar, dineCheckInCopyProvider, diningReservationWalkUpManager, lVar, destinationCode, makeAReservationScreenAnalyticsManager, dineCheckInConfiguration, dispatcherProvider, authenticationManager, dineCheckInGeolocationEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpSearchViewModel m204get() {
        return newInstance((p) this.syncFacilityManagerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (l) this.locationMonitorProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (MakeAReservationScreenAnalyticsManager) this.makeAReservationScreenAnalyticsManagerProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DispatcherProvider) this.dispatcherProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get());
    }
}
