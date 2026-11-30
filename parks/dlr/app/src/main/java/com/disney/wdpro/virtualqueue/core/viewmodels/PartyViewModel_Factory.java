package com.disney.wdpro.virtualqueue.core.viewmodels;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PartyViewModel_Factory implements e<PartyViewModel> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LoggedInUser> loggedInUserProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PerformanceTracking> performanceTrackingProvider;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueManager> virtualQueueManagerProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private PartyViewModel_Factory(j<VirtualQueueManager> jVar, j<FacilityUtils> jVar2, j<VirtualQueueThemer> jVar3, j<VirtualQueueAnalytics> jVar4, j<PerformanceTracking> jVar5, j<n> jVar6, j<LoggedInUser> jVar7) {
        this.virtualQueueManagerProvider = jVar;
        this.facilityUtilsProvider = jVar2;
        this.vqThemerProvider = jVar3;
        this.virtualQueueAnalyticsProvider = jVar4;
        this.performanceTrackingProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
        this.loggedInUserProvider = jVar7;
    }

    public static PartyViewModel_Factory create(j<VirtualQueueManager> jVar, j<FacilityUtils> jVar2, j<VirtualQueueThemer> jVar3, j<VirtualQueueAnalytics> jVar4, j<PerformanceTracking> jVar5, j<n> jVar6, j<LoggedInUser> jVar7) {
        return new PartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static PartyViewModel newInstance() {
        return new PartyViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyViewModel m176get() {
        PartyViewModel partyViewModelNewInstance = newInstance();
        PartyViewModel_MembersInjector.injectVirtualQueueManager(partyViewModelNewInstance, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        PartyViewModel_MembersInjector.injectFacilityUtils(partyViewModelNewInstance, (FacilityUtils) this.facilityUtilsProvider.get());
        PartyViewModel_MembersInjector.injectVqThemer(partyViewModelNewInstance, (VirtualQueueThemer) this.vqThemerProvider.get());
        PartyViewModel_MembersInjector.injectVirtualQueueAnalytics(partyViewModelNewInstance, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        PartyViewModel_MembersInjector.injectPerformanceTracking(partyViewModelNewInstance, (PerformanceTracking) this.performanceTrackingProvider.get());
        PartyViewModel_MembersInjector.injectParkAppConfiguration(partyViewModelNewInstance, (n) this.parkAppConfigurationProvider.get());
        PartyViewModel_MembersInjector.injectLoggedInUser(partyViewModelNewInstance, (LoggedInUser) this.loggedInUserProvider.get());
        return partyViewModelNewInstance;
    }
}
