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
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentViewModel_Factory implements tk0.e<WalkUpListFragmentViewModel> {
    private final tk0.j<DineCheckInCopyProvider> copyProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<DineCheckInConfiguration> dineCheckInConfigurationProvider;
    private final tk0.j<FacilityFacetUtil> dineFacilityFacetUtilProvider;
    private final tk0.j<DineReservationDataProvider> dineReservationDataProvider;
    private final tk0.j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final tk0.j<DispatcherProvider> dispatcherProvider;
    private final tk0.j<DineCheckInGeolocationEventRecorder> geolocationEventRecorderProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<l> locationMonitorProvider;
    private final tk0.j<WalkUpListActivityNavigator> navigatorProvider;
    private final tk0.j<n> syncFacilityManagerProvider;
    private final tk0.j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;
    private final tk0.j<WalkUpListScreenAnalyticsManager> walkUpListScreenAnalyticsManagerProvider;
    private final tk0.j<WalkUpListUseCases> walkUpListUseCasesProvider;

    private WalkUpListFragmentViewModel_Factory(tk0.j<WalkUpListActivityNavigator> jVar, tk0.j<n> jVar2, tk0.j<l> jVar3, tk0.j<FacilityFacetUtil> jVar4, tk0.j<DiningReservationWalkUpManager> jVar5, tk0.j<DineReservationDataProvider> jVar6, tk0.j<LiveConfigurations> jVar7, tk0.j<WalkUpAnalyticsHelper> jVar8, tk0.j<WalkUpListScreenAnalyticsManager> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<DineCheckInConfiguration> jVar11, tk0.j<DineCheckInGeolocationEventRecorder> jVar12, tk0.j<DineCheckInCopyProvider> jVar13, tk0.j<WalkUpListUseCases> jVar14, tk0.j<DispatcherProvider> jVar15) {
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

    public static WalkUpListFragmentViewModel_Factory create(tk0.j<WalkUpListActivityNavigator> jVar, tk0.j<n> jVar2, tk0.j<l> jVar3, tk0.j<FacilityFacetUtil> jVar4, tk0.j<DiningReservationWalkUpManager> jVar5, tk0.j<DineReservationDataProvider> jVar6, tk0.j<LiveConfigurations> jVar7, tk0.j<WalkUpAnalyticsHelper> jVar8, tk0.j<WalkUpListScreenAnalyticsManager> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<DineCheckInConfiguration> jVar11, tk0.j<DineCheckInGeolocationEventRecorder> jVar12, tk0.j<DineCheckInCopyProvider> jVar13, tk0.j<WalkUpListUseCases> jVar14, tk0.j<DispatcherProvider> jVar15) {
        return new WalkUpListFragmentViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static WalkUpListFragmentViewModel newInstance(WalkUpListActivityNavigator walkUpListActivityNavigator, n nVar, l lVar, FacilityFacetUtil facilityFacetUtil, DiningReservationWalkUpManager diningReservationWalkUpManager, DineReservationDataProvider dineReservationDataProvider, LiveConfigurations liveConfigurations, WalkUpAnalyticsHelper walkUpAnalyticsHelper, WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager, DestinationCode destinationCode, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider, WalkUpListUseCases walkUpListUseCases, DispatcherProvider dispatcherProvider) {
        return new WalkUpListFragmentViewModel(walkUpListActivityNavigator, nVar, lVar, facilityFacetUtil, diningReservationWalkUpManager, dineReservationDataProvider, liveConfigurations, walkUpAnalyticsHelper, walkUpListScreenAnalyticsManager, destinationCode, dineCheckInConfiguration, dineCheckInGeolocationEventRecorder, dineCheckInCopyProvider, walkUpListUseCases, dispatcherProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListFragmentViewModel m181get() {
        return newInstance((WalkUpListActivityNavigator) this.navigatorProvider.get(), (n) this.syncFacilityManagerProvider.get(), (l) this.locationMonitorProvider.get(), (FacilityFacetUtil) this.dineFacilityFacetUtilProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (DineReservationDataProvider) this.dineReservationDataProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (WalkUpListScreenAnalyticsManager) this.walkUpListScreenAnalyticsManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (DineCheckInConfiguration) this.dineCheckInConfigurationProvider.get(), (DineCheckInGeolocationEventRecorder) this.geolocationEventRecorderProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (WalkUpListUseCases) this.walkUpListUseCasesProvider.get(), (DispatcherProvider) this.dispatcherProvider.get());
    }
}
