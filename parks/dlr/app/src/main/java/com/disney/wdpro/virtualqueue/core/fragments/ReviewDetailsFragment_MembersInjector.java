package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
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

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ReviewDetailsFragment_MembersInjector implements sk0.b<ReviewDetailsFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<CreatePartyMainAdapter.Factory> createPartyMainAdapterFactoryProvider;
    private final tk0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final tk0.j<FacilityUtils> facilityUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<PartyListAdapter.Factory> partyListAdapterFactoryProvider;
    private final tk0.j<PerformanceTracking> performanceTrackingProvider;
    private final tk0.j<QueueStateManagement> queueStateManagementProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;
    private final tk0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final tk0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private ReviewDetailsFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<PerformanceTracking> jVar14, tk0.j<com.disney.wdpro.commons.monitor.l> jVar15, tk0.j<com.disney.wdpro.commons.n> jVar16, tk0.j<FacilityUtils> jVar17, tk0.j<u1.c> jVar18, tk0.j<QueueStateManagement> jVar19, tk0.j<PartyListAdapter.Factory> jVar20, tk0.j<CreatePartyMainAdapter.Factory> jVar21, tk0.j<CreatePartyFragmentRouter> jVar22, tk0.j<VQTripsFeatureFlag> jVar23) {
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

    public static sk0.b<ReviewDetailsFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<PerformanceTracking> jVar14, tk0.j<com.disney.wdpro.commons.monitor.l> jVar15, tk0.j<com.disney.wdpro.commons.n> jVar16, tk0.j<FacilityUtils> jVar17, tk0.j<u1.c> jVar18, tk0.j<QueueStateManagement> jVar19, tk0.j<PartyListAdapter.Factory> jVar20, tk0.j<CreatePartyMainAdapter.Factory> jVar21, tk0.j<CreatePartyFragmentRouter> jVar22, tk0.j<VQTripsFeatureFlag> jVar23) {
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
        com.disney.wdpro.commons.g.c(reviewDetailsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reviewDetailsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reviewDetailsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reviewDetailsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reviewDetailsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reviewDetailsFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(reviewDetailsFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(reviewDetailsFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(reviewDetailsFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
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
