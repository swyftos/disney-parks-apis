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

/* JADX INFO: loaded from: classes30.dex */
public final class ReviewDetailsFragment_MembersInjector implements im0.b<ReviewDetailsFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<CreatePartyMainAdapter.Factory> createPartyMainAdapterFactoryProvider;
    private final jm0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final jm0.j<FacilityUtils> facilityUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<PartyListAdapter.Factory> partyListAdapterFactoryProvider;
    private final jm0.j<PerformanceTracking> performanceTrackingProvider;
    private final jm0.j<QueueStateManagement> queueStateManagementProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;
    private final jm0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final jm0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final jm0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final jm0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private ReviewDetailsFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<PerformanceTracking> jVar14, jm0.j<com.disney.wdpro.commons.monitor.l> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<FacilityUtils> jVar17, jm0.j<u1.c> jVar18, jm0.j<QueueStateManagement> jVar19, jm0.j<PartyListAdapter.Factory> jVar20, jm0.j<CreatePartyMainAdapter.Factory> jVar21, jm0.j<CreatePartyFragmentRouter> jVar22, jm0.j<VQTripsFeatureFlag> jVar23) {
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

    public static im0.b<ReviewDetailsFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<PerformanceTracking> jVar14, jm0.j<com.disney.wdpro.commons.monitor.l> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<FacilityUtils> jVar17, jm0.j<u1.c> jVar18, jm0.j<QueueStateManagement> jVar19, jm0.j<PartyListAdapter.Factory> jVar20, jm0.j<CreatePartyMainAdapter.Factory> jVar21, jm0.j<CreatePartyFragmentRouter> jVar22, jm0.j<VQTripsFeatureFlag> jVar23) {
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
        com.disney.wdpro.commons.g.a(reviewDetailsFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(reviewDetailsFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reviewDetailsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reviewDetailsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reviewDetailsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reviewDetailsFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reviewDetailsFragment, (dagger.android.f) this.androidInjectorProvider.get());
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
