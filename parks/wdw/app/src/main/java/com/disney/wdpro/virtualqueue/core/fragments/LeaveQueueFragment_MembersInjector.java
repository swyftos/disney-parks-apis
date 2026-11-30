package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.leave_queue.LeaveQueueMainAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class LeaveQueueFragment_MembersInjector implements im0.b<LeaveQueueFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FacilityUtils> facilityUtilsProvider;
    private final jm0.j<LeaveQueueMainAdapter.Factory> leaveQueueMainAdapterFactoryProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PerformanceTracking> performanceTrackingProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<SharedPreferences> sharedPreferencesProvider;
    private final jm0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final jm0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final jm0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final jm0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private LeaveQueueFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<SharedPreferences> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<FacilityUtils> jVar16, jm0.j<LeaveQueueMainAdapter.Factory> jVar17) {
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
        this.sharedPreferencesProvider = jVar14;
        this.performanceTrackingProvider = jVar15;
        this.facilityUtilsProvider = jVar16;
        this.leaveQueueMainAdapterFactoryProvider = jVar17;
    }

    public static im0.b<LeaveQueueFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<SharedPreferences> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<FacilityUtils> jVar16, jm0.j<LeaveQueueMainAdapter.Factory> jVar17) {
        return new LeaveQueueFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectFacilityUtils(LeaveQueueFragment leaveQueueFragment, FacilityUtils facilityUtils) {
        leaveQueueFragment.facilityUtils = facilityUtils;
    }

    public static void injectLeaveQueueMainAdapterFactory(LeaveQueueFragment leaveQueueFragment, LeaveQueueMainAdapter.Factory factory) {
        leaveQueueFragment.leaveQueueMainAdapterFactory = factory;
    }

    public static void injectPerformanceTracking(LeaveQueueFragment leaveQueueFragment, PerformanceTracking performanceTracking) {
        leaveQueueFragment.performanceTracking = performanceTracking;
    }

    public static void injectSharedPreferences(LeaveQueueFragment leaveQueueFragment, SharedPreferences sharedPreferences) {
        leaveQueueFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectVirtualQueueAnalytics(LeaveQueueFragment leaveQueueFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        leaveQueueFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(LeaveQueueFragment leaveQueueFragment, VirtualQueueManager virtualQueueManager) {
        leaveQueueFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(LeaveQueueFragment leaveQueueFragment) {
        com.disney.wdpro.commons.g.d(leaveQueueFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(leaveQueueFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(leaveQueueFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(leaveQueueFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(leaveQueueFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(leaveQueueFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(leaveQueueFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(leaveQueueFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(leaveQueueFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(leaveQueueFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(leaveQueueFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(leaveQueueFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(leaveQueueFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectSharedPreferences(leaveQueueFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectPerformanceTracking(leaveQueueFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectFacilityUtils(leaveQueueFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectLeaveQueueMainAdapterFactory(leaveQueueFragment, (LeaveQueueMainAdapter.Factory) this.leaveQueueMainAdapterFactoryProvider.get());
    }
}
