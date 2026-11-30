package com.disney.wdpro.virtualqueue.core.viewmodels;

import bl0.b;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PartyViewModel_MembersInjector implements b<PartyViewModel> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LoggedInUser> loggedInUserProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PerformanceTracking> performanceTrackingProvider;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueManager> virtualQueueManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private PartyViewModel_MembersInjector(j<VirtualQueueManager> jVar, j<FacilityUtils> jVar2, j<VirtualQueueThemer> jVar3, j<VirtualQueueAnalytics> jVar4, j<PerformanceTracking> jVar5, j<n> jVar6, j<LoggedInUser> jVar7) {
        this.virtualQueueManagerProvider = jVar;
        this.facilityUtilsProvider = jVar2;
        this.vqThemerProvider = jVar3;
        this.virtualQueueAnalyticsProvider = jVar4;
        this.performanceTrackingProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
        this.loggedInUserProvider = jVar7;
    }

    public static b<PartyViewModel> create(j<VirtualQueueManager> jVar, j<FacilityUtils> jVar2, j<VirtualQueueThemer> jVar3, j<VirtualQueueAnalytics> jVar4, j<PerformanceTracking> jVar5, j<n> jVar6, j<LoggedInUser> jVar7) {
        return new PartyViewModel_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectFacilityUtils(PartyViewModel partyViewModel, FacilityUtils facilityUtils) {
        partyViewModel.facilityUtils = facilityUtils;
    }

    public static void injectLoggedInUser(PartyViewModel partyViewModel, LoggedInUser loggedInUser) {
        partyViewModel.loggedInUser = loggedInUser;
    }

    public static void injectParkAppConfiguration(PartyViewModel partyViewModel, n nVar) {
        partyViewModel.parkAppConfiguration = nVar;
    }

    public static void injectPerformanceTracking(PartyViewModel partyViewModel, PerformanceTracking performanceTracking) {
        partyViewModel.performanceTracking = performanceTracking;
    }

    public static void injectVirtualQueueAnalytics(PartyViewModel partyViewModel, VirtualQueueAnalytics virtualQueueAnalytics) {
        partyViewModel.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(PartyViewModel partyViewModel, VirtualQueueManager virtualQueueManager) {
        partyViewModel.virtualQueueManager = virtualQueueManager;
    }

    public static void injectVqThemer(PartyViewModel partyViewModel, VirtualQueueThemer virtualQueueThemer) {
        partyViewModel.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(PartyViewModel partyViewModel) {
        injectVirtualQueueManager(partyViewModel, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectFacilityUtils(partyViewModel, (FacilityUtils) this.facilityUtilsProvider.get());
        injectVqThemer(partyViewModel, (VirtualQueueThemer) this.vqThemerProvider.get());
        injectVirtualQueueAnalytics(partyViewModel, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectPerformanceTracking(partyViewModel, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectParkAppConfiguration(partyViewModel, (n) this.parkAppConfigurationProvider.get());
        injectLoggedInUser(partyViewModel, (LoggedInUser) this.loggedInUserProvider.get());
    }
}
