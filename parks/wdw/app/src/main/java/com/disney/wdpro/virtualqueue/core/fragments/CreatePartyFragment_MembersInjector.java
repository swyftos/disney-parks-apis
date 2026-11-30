package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class CreatePartyFragment_MembersInjector implements im0.b<CreatePartyFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<CreatePartyMainAdapter.Factory> createPartyMainAdapterFactoryProvider;
    private final jm0.j<FacilityUtils> facilityUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<PerformanceTracking> performanceTrackingProvider;
    private final jm0.j<QueueStateManagement> queueStateManagementProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;
    private final jm0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final jm0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final jm0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final jm0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private CreatePartyFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.monitor.l> jVar14, jm0.j<VirtualQueueNavigationEntriesProvider> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<FacilityUtils> jVar17, jm0.j<PerformanceTracking> jVar18, jm0.j<u1.c> jVar19, jm0.j<QueueStateManagement> jVar20, jm0.j<CreatePartyMainAdapter.Factory> jVar21) {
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
        this.locationMonitorProvider = jVar14;
        this.navigationEntriesProvider = jVar15;
        this.parkAppConfigurationProvider = jVar16;
        this.facilityUtilsProvider = jVar17;
        this.performanceTrackingProvider = jVar18;
        this.viewModelFactoryProvider = jVar19;
        this.queueStateManagementProvider = jVar20;
        this.createPartyMainAdapterFactoryProvider = jVar21;
    }

    public static im0.b<CreatePartyFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.monitor.l> jVar14, jm0.j<VirtualQueueNavigationEntriesProvider> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<FacilityUtils> jVar17, jm0.j<PerformanceTracking> jVar18, jm0.j<u1.c> jVar19, jm0.j<QueueStateManagement> jVar20, jm0.j<CreatePartyMainAdapter.Factory> jVar21) {
        return new CreatePartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectCreatePartyMainAdapterFactory(CreatePartyFragment createPartyFragment, CreatePartyMainAdapter.Factory factory) {
        createPartyFragment.createPartyMainAdapterFactory = factory;
    }

    public static void injectFacilityUtils(CreatePartyFragment createPartyFragment, FacilityUtils facilityUtils) {
        createPartyFragment.facilityUtils = facilityUtils;
    }

    public static void injectLocationMonitor(CreatePartyFragment createPartyFragment, com.disney.wdpro.commons.monitor.l lVar) {
        createPartyFragment.locationMonitor = lVar;
    }

    public static void injectNavigationEntriesProvider(CreatePartyFragment createPartyFragment, VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        createPartyFragment.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public static void injectParkAppConfiguration(CreatePartyFragment createPartyFragment, com.disney.wdpro.commons.n nVar) {
        createPartyFragment.parkAppConfiguration = nVar;
    }

    public static void injectPerformanceTracking(CreatePartyFragment createPartyFragment, PerformanceTracking performanceTracking) {
        createPartyFragment.performanceTracking = performanceTracking;
    }

    public static void injectQueueStateManagement(CreatePartyFragment createPartyFragment, QueueStateManagement queueStateManagement) {
        createPartyFragment.queueStateManagement = queueStateManagement;
    }

    public static void injectViewModelFactory(CreatePartyFragment createPartyFragment, u1.c cVar) {
        createPartyFragment.viewModelFactory = cVar;
    }

    public static void injectVirtualQueueAnalytics(CreatePartyFragment createPartyFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        createPartyFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(CreatePartyFragment createPartyFragment, VirtualQueueManager virtualQueueManager) {
        createPartyFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(CreatePartyFragment createPartyFragment) {
        com.disney.wdpro.commons.g.d(createPartyFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(createPartyFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(createPartyFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(createPartyFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(createPartyFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(createPartyFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(createPartyFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(createPartyFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(createPartyFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(createPartyFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(createPartyFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(createPartyFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(createPartyFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectLocationMonitor(createPartyFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectNavigationEntriesProvider(createPartyFragment, (VirtualQueueNavigationEntriesProvider) this.navigationEntriesProvider.get());
        injectParkAppConfiguration(createPartyFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectFacilityUtils(createPartyFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectPerformanceTracking(createPartyFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectViewModelFactory(createPartyFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectQueueStateManagement(createPartyFragment, (QueueStateManagement) this.queueStateManagementProvider.get());
        injectCreatePartyMainAdapterFactory(createPartyFragment, (CreatePartyMainAdapter.Factory) this.createPartyMainAdapterFactoryProvider.get());
    }
}
