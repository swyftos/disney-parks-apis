package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.conflict.ConflictGuestAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ConflictFragment_MembersInjector implements sk0.b<ConflictFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<ConflictGuestAdapter.Factory> conflictGuestAdapterFactoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FacilityUtils> facilityUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PerformanceTracking> performanceTrackingProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final tk0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private ConflictFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<FacilityUtils> jVar15, tk0.j<PerformanceTracking> jVar16, tk0.j<ConflictGuestAdapter.Factory> jVar17) {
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
        this.facilityUtilsProvider = jVar15;
        this.performanceTrackingProvider = jVar16;
        this.conflictGuestAdapterFactoryProvider = jVar17;
    }

    public static sk0.b<ConflictFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<FacilityUtils> jVar15, tk0.j<PerformanceTracking> jVar16, tk0.j<ConflictGuestAdapter.Factory> jVar17) {
        return new ConflictFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectConflictGuestAdapterFactory(ConflictFragment conflictFragment, ConflictGuestAdapter.Factory factory) {
        conflictFragment.conflictGuestAdapterFactory = factory;
    }

    public static void injectFacilityUtils(ConflictFragment conflictFragment, FacilityUtils facilityUtils) {
        conflictFragment.facilityUtils = facilityUtils;
    }

    public static void injectLocationMonitor(ConflictFragment conflictFragment, com.disney.wdpro.commons.monitor.l lVar) {
        conflictFragment.locationMonitor = lVar;
    }

    public static void injectPerformanceTracking(ConflictFragment conflictFragment, PerformanceTracking performanceTracking) {
        conflictFragment.performanceTracking = performanceTracking;
    }

    public static void injectVirtualQueueAnalytics(ConflictFragment conflictFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        conflictFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(ConflictFragment conflictFragment, VirtualQueueManager virtualQueueManager) {
        conflictFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(ConflictFragment conflictFragment) {
        com.disney.wdpro.commons.g.d(conflictFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(conflictFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(conflictFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(conflictFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(conflictFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(conflictFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(conflictFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(conflictFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(conflictFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(conflictFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(conflictFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(conflictFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(conflictFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectLocationMonitor(conflictFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectFacilityUtils(conflictFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectPerformanceTracking(conflictFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectConflictGuestAdapterFactory(conflictFragment, (ConflictGuestAdapter.Factory) this.conflictGuestAdapterFactoryProvider.get());
    }
}
