package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ConflictFragment_MembersInjector implements bl0.b<ConflictFragment> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<ConflictGuestAdapter.Factory> conflictGuestAdapterFactoryProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<FacilityUtils> facilityUtilsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<PerformanceTracking> performanceTrackingProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final dl0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final dl0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private ConflictFragment_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<com.disney.wdpro.commons.monitor.l> jVar14, dl0.j<FacilityUtils> jVar15, dl0.j<PerformanceTracking> jVar16, dl0.j<ConflictGuestAdapter.Factory> jVar17) {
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

    public static bl0.b<ConflictFragment> create(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<com.disney.wdpro.commons.monitor.l> jVar14, dl0.j<FacilityUtils> jVar15, dl0.j<PerformanceTracking> jVar16, dl0.j<ConflictGuestAdapter.Factory> jVar17) {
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
        com.disney.wdpro.commons.g.a(conflictFragment, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(conflictFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(conflictFragment, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(conflictFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(conflictFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(conflictFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(conflictFragment, (cl0.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(conflictFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(conflictFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(conflictFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(conflictFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(conflictFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectLocationMonitor(conflictFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectFacilityUtils(conflictFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectPerformanceTracking(conflictFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectConflictGuestAdapterFactory(conflictFragment, (ConflictGuestAdapter.Factory) this.conflictGuestAdapterFactoryProvider.get());
    }
}
