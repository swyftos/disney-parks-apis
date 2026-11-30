package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class VirtualQueueConfirmationFragment_MembersInjector implements im0.b<VirtualQueueConfirmationFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<PerformanceTracking> performanceTrackingProvider;
    private final jm0.j<QueuesPositionsAdapter.Factory> queuesPositionsAdapterFactoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final jm0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final jm0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final jm0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final jm0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueConfirmationFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.n> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<VirtualQueueAnalytics> jVar16, jm0.j<QueuesPositionsAdapter.Factory> jVar17) {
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
        this.parkAppConfigurationProvider = jVar14;
        this.performanceTrackingProvider = jVar15;
        this.vqAnalyticsProvider = jVar16;
        this.queuesPositionsAdapterFactoryProvider = jVar17;
    }

    public static im0.b<VirtualQueueConfirmationFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.n> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<VirtualQueueAnalytics> jVar16, jm0.j<QueuesPositionsAdapter.Factory> jVar17) {
        return new VirtualQueueConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectParkAppConfiguration(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, com.disney.wdpro.commons.n nVar) {
        virtualQueueConfirmationFragment.parkAppConfiguration = nVar;
    }

    public static void injectPerformanceTracking(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, PerformanceTracking performanceTracking) {
        virtualQueueConfirmationFragment.performanceTracking = performanceTracking;
    }

    public static void injectQueuesPositionsAdapterFactory(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, QueuesPositionsAdapter.Factory factory) {
        virtualQueueConfirmationFragment.queuesPositionsAdapterFactory = factory;
    }

    public static void injectVirtualQueueAnalytics(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        virtualQueueConfirmationFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, VirtualQueueManager virtualQueueManager) {
        virtualQueueConfirmationFragment.virtualQueueManager = virtualQueueManager;
    }

    public static void injectVqAnalytics(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        virtualQueueConfirmationFragment.vqAnalytics = virtualQueueAnalytics;
    }

    public void injectMembers(VirtualQueueConfirmationFragment virtualQueueConfirmationFragment) {
        com.disney.wdpro.commons.g.d(virtualQueueConfirmationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(virtualQueueConfirmationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(virtualQueueConfirmationFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(virtualQueueConfirmationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(virtualQueueConfirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(virtualQueueConfirmationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(virtualQueueConfirmationFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(virtualQueueConfirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(virtualQueueConfirmationFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(virtualQueueConfirmationFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(virtualQueueConfirmationFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(virtualQueueConfirmationFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(virtualQueueConfirmationFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectParkAppConfiguration(virtualQueueConfirmationFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectPerformanceTracking(virtualQueueConfirmationFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectVqAnalytics(virtualQueueConfirmationFragment, (VirtualQueueAnalytics) this.vqAnalyticsProvider.get());
        injectQueuesPositionsAdapterFactory(virtualQueueConfirmationFragment, (QueuesPositionsAdapter.Factory) this.queuesPositionsAdapterFactoryProvider.get());
    }
}
