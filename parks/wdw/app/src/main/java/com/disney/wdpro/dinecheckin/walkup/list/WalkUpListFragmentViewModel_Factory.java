package com.disney.wdpro.dinecheckin.walkup.list;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.managers.WalkUpListScreenAnalyticsManager;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.walkup.FacilityFacetUtil;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.WalkUpListUseCases;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpListFragmentViewModel_Factory implements jm0.e<WalkUpListFragmentViewModel> {
    private final jm0.j<DineCheckInCopyProvider> copyProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final jm0.j<FacilityFacetUtil> dineFacilityFacetUtilProvider;
    private final jm0.j<DineReservationDataProvider> dineReservationDataProvider;
    private final jm0.j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final jm0.j<DispatcherProvider> dispatcherProvider;
    private final jm0.j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<l> locationMonitorProvider;
    private final jm0.j<WalkUpListActivityNavigator> navigatorProvider;
    private final jm0.j<p> syncFacilityManagerProvider;
    private final jm0.j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;
    private final jm0.j<WalkUpListScreenAnalyticsManager> walkUpListScreenAnalyticsManagerProvider;
    private final jm0.j<WalkUpListUseCases> walkUpListUseCasesProvider;

    private WalkUpListFragmentViewModel_Factory(jm0.j<WalkUpListActivityNavigator> jVar, jm0.j<p> jVar2, jm0.j<l> jVar3, jm0.j<FacilityFacetUtil> jVar4, jm0.j<DiningReservationWalkUpManager> jVar5, jm0.j<DineReservationDataProvider> jVar6, jm0.j<LiveConfigurations> jVar7, jm0.j<WalkUpAnalyticsHelper> jVar8, jm0.j<WalkUpListScreenAnalyticsManager> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<DineCheckInConfiguration> jVar11, jm0.j<DineCheckInGeolocationEventRecorder> jVar12, jm0.j<DineCheckInCopyProvider> jVar13, jm0.j<WalkUpListUseCases> jVar14, jm0.j<DispatcherProvider> jVar15) {
        this.navigatorProvider = jVar;
        this.syncFacilityManagerProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.dineFacilityFacetUtilProvider = jVar4;
        this.diningReservationWalkUpManagerProvider = jVar5;
        this.dineReservationDataProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
        this.walkUpAnalyticsHelperProvider = jVar8;
        this.walkUpListScreenAnalyticsManagerProvider = jVar9;
        this.destinationCodeProvider = jVar10;
        this.dineCheckInConfigurationProvider = jVar11;
        this.geolocationEventRecorderProvider = jVar12;
        this.copyProvider = jVar13;
        this.walkUpListUseCasesProvider = jVar14;
        this.dispatcherProvider = jVar15;
    }

    public static WalkUpListFragmentViewModel_Factory create(jm0.j<WalkUpListActivityNavigator> jVar, jm0.j<p> jVar2, jm0.j<l> jVar3, jm0.j<FacilityFacetUtil> jVar4, jm0.j<DiningReservationWalkUpManager> jVar5, jm0.j<DineReservationDataProvider> jVar6, jm0.j<LiveConfigurations> jVar7, jm0.j<WalkUpAnalyticsHelper> jVar8, jm0.j<WalkUpListScreenAnalyticsManager> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<DineCheckInConfiguration> jVar11, jm0.j<DineCheckInGeolocationEventRecorder> jVar12, jm0.j<DineCheckInCopyProvider> jVar13, jm0.j<WalkUpListUseCases> jVar14, jm0.j<DispatcherProvider> jVar15) {
        return new WalkUpListFragmentViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static WalkUpListFragmentViewModel newInstance(WalkUpListActivityNavigator walkUpListActivityNavigator, p pVar, l lVar, FacilityFacetUtil facilityFacetUtil, DiningReservationWalkUpManager diningReservationWalkUpManager, DineReservationDataProvider dineReservationDataProvider, LiveConfigurations liveConfigurations, WalkUpAnalyticsHelper walkUpAnalyticsHelper, WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager, DestinationCode destinationCode, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider, WalkUpListUseCases walkUpListUseCases, DispatcherProvider dispatcherProvider) {
        return new WalkUpListFragmentViewModel(walkUpListActivityNavigator, pVar, lVar, facilityFacetUtil, diningReservationWalkUpManager, dineReservationDataProvider, liveConfigurations, walkUpAnalyticsHelper, walkUpListScreenAnalyticsManager, destinationCode, dineCheckInConfiguration, dineCheckInGeolocationEventRecorder, dineCheckInCopyProvider, walkUpListUseCases, dispatcherProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListFragmentViewModel m181get() {
        return newInstance((WalkUpListActivityNavigator) this.navigatorProvider.get(), (p) this.syncFacilityManagerProvider.get(), (l) this.locationMonitorProvider.get(), (FacilityFacetUtil) this.dineFacilityFacetUtilProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (DineReservationDataProvider) this.dineReservationDataProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (WalkUpListScreenAnalyticsManager) this.walkUpListScreenAnalyticsManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (WalkUpListUseCases) this.walkUpListUseCasesProvider.get(), (DispatcherProvider) this.dispatcherProvider.get());
    }
}
