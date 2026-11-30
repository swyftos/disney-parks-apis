package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ReviewDetailsFragment_MembersInjector implements bl0.b<ReviewDetailsFragment> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<CreatePartyMainAdapter.Factory> createPartyMainAdapterFactoryProvider;
    private final dl0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final dl0.j<FacilityUtils> facilityUtilsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<PartyListAdapter.Factory> partyListAdapterFactoryProvider;
    private final dl0.j<PerformanceTracking> performanceTrackingProvider;
    private final dl0.j<QueueStateManagement> queueStateManagementProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;
    private final dl0.j<u1.c> viewModelFactoryProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final dl0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final dl0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private ReviewDetailsFragment_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<PerformanceTracking> jVar14, dl0.j<com.disney.wdpro.commons.monitor.l> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<FacilityUtils> jVar17, dl0.j<u1.c> jVar18, dl0.j<QueueStateManagement> jVar19, dl0.j<PartyListAdapter.Factory> jVar20, dl0.j<CreatePartyMainAdapter.Factory> jVar21, dl0.j<CreatePartyFragmentRouter> jVar22, dl0.j<VQTripsFeatureFlag> jVar23) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.virtualQueueRepositoryProvider = jVar9;
        this.vqThemerProvider = jVar10;
        this.vqAuthenticationManagerProvider = jVar11;
        this.virtualQueueManagerProvider = jVar12;
        this.virtualQueueAnalyticsProvider = jVar13;
        this.performanceTrackingProvider = jVar14;
        this.locationMonitorProvider = jVar15;
        this.parkAppConfigurationProvider = jVar16;
        this.facilityUtilsProvider = jVar17;
        this.viewModelFactoryProvider = jVar18;
        this.queueStateManagementProvider = jVar19;
        this.partyListAdapterFactoryProvider = jVar20;
        this.createPartyMainAdapterFactoryProvider = jVar21;
        this.createPartyRouterProvider = jVar22;
        this.tripsFeatureFlagProvider = jVar23;
    }

    public static bl0.b<ReviewDetailsFragment> create(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<PerformanceTracking> jVar14, dl0.j<com.disney.wdpro.commons.monitor.l> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<FacilityUtils> jVar17, dl0.j<u1.c> jVar18, dl0.j<QueueStateManagement> jVar19, dl0.j<PartyListAdapter.Factory> jVar20, dl0.j<CreatePartyMainAdapter.Factory> jVar21, dl0.j<CreatePartyFragmentRouter> jVar22, dl0.j<VQTripsFeatureFlag> jVar23) {
        return new ReviewDetailsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23);
    }

    public static void injectCreatePartyMainAdapterFactory(ReviewDetailsFragment reviewDetailsFragment, CreatePartyMainAdapter.Factory factory) {
        reviewDetailsFragment.createPartyMainAdapterFactory = factory;
    }

    public static void injectCreatePartyRouter(ReviewDetailsFragment reviewDetailsFragment, CreatePartyFragmentRouter createPartyFragmentRouter) {
        reviewDetailsFragment.createPartyRouter = createPartyFragmentRouter;
    }

    public static void injectFacilityUtils(ReviewDetailsFragment reviewDetailsFragment, FacilityUtils facilityUtils) {
        reviewDetailsFragment.facilityUtils = facilityUtils;
    }

    public static void injectLocationMonitor(ReviewDetailsFragment reviewDetailsFragment, com.disney.wdpro.commons.monitor.l lVar) {
        reviewDetailsFragment.locationMonitor = lVar;
    }

    public static void injectParkAppConfiguration(ReviewDetailsFragment reviewDetailsFragment, com.disney.wdpro.commons.n nVar) {
        reviewDetailsFragment.parkAppConfiguration = nVar;
    }

    public static void injectPartyListAdapterFactory(ReviewDetailsFragment reviewDetailsFragment, PartyListAdapter.Factory factory) {
        reviewDetailsFragment.partyListAdapterFactory = factory;
    }

    public static void injectPerformanceTracking(ReviewDetailsFragment reviewDetailsFragment, PerformanceTracking performanceTracking) {
        reviewDetailsFragment.performanceTracking = performanceTracking;
    }

    public static void injectQueueStateManagement(ReviewDetailsFragment reviewDetailsFragment, QueueStateManagement queueStateManagement) {
        reviewDetailsFragment.queueStateManagement = queueStateManagement;
    }

    public static void injectTripsFeatureFlag(ReviewDetailsFragment reviewDetailsFragment, VQTripsFeatureFlag vQTripsFeatureFlag) {
        reviewDetailsFragment.tripsFeatureFlag = vQTripsFeatureFlag;
    }

    public static void injectViewModelFactory(ReviewDetailsFragment reviewDetailsFragment, u1.c cVar) {
        reviewDetailsFragment.viewModelFactory = cVar;
    }

    public static void injectVirtualQueueAnalytics(ReviewDetailsFragment reviewDetailsFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        reviewDetailsFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(ReviewDetailsFragment reviewDetailsFragment, VirtualQueueManager virtualQueueManager) {
        reviewDetailsFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(ReviewDetailsFragment reviewDetailsFragment) {
        com.disney.wdpro.commons.g.d(reviewDetailsFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(reviewDetailsFragment, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(reviewDetailsFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reviewDetailsFragment, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reviewDetailsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reviewDetailsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reviewDetailsFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reviewDetailsFragment, (cl0.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(reviewDetailsFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(reviewDetailsFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(reviewDetailsFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(reviewDetailsFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(reviewDetailsFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectPerformanceTracking(reviewDetailsFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectLocationMonitor(reviewDetailsFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectParkAppConfiguration(reviewDetailsFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectFacilityUtils(reviewDetailsFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectViewModelFactory(reviewDetailsFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectQueueStateManagement(reviewDetailsFragment, (QueueStateManagement) this.queueStateManagementProvider.get());
        injectPartyListAdapterFactory(reviewDetailsFragment, (PartyListAdapter.Factory) this.partyListAdapterFactoryProvider.get());
        injectCreatePartyMainAdapterFactory(reviewDetailsFragment, (CreatePartyMainAdapter.Factory) this.createPartyMainAdapterFactoryProvider.get());
        injectCreatePartyRouter(reviewDetailsFragment, (CreatePartyFragmentRouter) this.createPartyRouterProvider.get());
        injectTripsFeatureFlag(reviewDetailsFragment, (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
