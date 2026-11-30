package com.disney.wdpro.dinecheckin.walkup.search;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.managers.MakeAReservationScreenAnalyticsManager;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchViewModel_Factory implements e<WalkUpSearchViewModel> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final j<DispatcherProvider> dispatcherProvider;
    private final j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final j<l> locationMonitorProvider;
    private final j<MakeAReservationScreenAnalyticsManager> makeAReservationScreenAnalyticsManagerProvider;
    private final j<n> syncFacilityManagerProvider;

    private WalkUpSearchViewModel_Factory(j<n> jVar, j<DineCheckInCopyProvider> jVar2, j<DiningReservationWalkUpManager> jVar3, j<l> jVar4, j<DestinationCode> jVar5, j<MakeAReservationScreenAnalyticsManager> jVar6, j<DineCheckInConfiguration> jVar7, j<DispatcherProvider> jVar8, j<f> jVar9, j<DineCheckInGeolocationEventRecorder> jVar10) {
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

    public static WalkUpSearchViewModel_Factory create(j<n> jVar, j<DineCheckInCopyProvider> jVar2, j<DiningReservationWalkUpManager> jVar3, j<l> jVar4, j<DestinationCode> jVar5, j<MakeAReservationScreenAnalyticsManager> jVar6, j<DineCheckInConfiguration> jVar7, j<DispatcherProvider> jVar8, j<f> jVar9, j<DineCheckInGeolocationEventRecorder> jVar10) {
        return new WalkUpSearchViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static WalkUpSearchViewModel newInstance(n nVar, DineCheckInCopyProvider dineCheckInCopyProvider, DiningReservationWalkUpManager diningReservationWalkUpManager, l lVar, DestinationCode destinationCode, MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager, DineCheckInConfiguration dineCheckInConfiguration, DispatcherProvider dispatcherProvider, f fVar, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder) {
        return new WalkUpSearchViewModel(nVar, dineCheckInCopyProvider, diningReservationWalkUpManager, lVar, destinationCode, makeAReservationScreenAnalyticsManager, dineCheckInConfiguration, dispatcherProvider, fVar, dineCheckInGeolocationEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpSearchViewModel m204get() {
        return newInstance((n) this.syncFacilityManagerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (l) this.locationMonitorProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (MakeAReservationScreenAnalyticsManager) this.makeAReservationScreenAnalyticsManagerProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DispatcherProvider) this.dispatcherProvider.get(), (f) this.authenticationManagerProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get());
    }
}
