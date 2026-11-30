package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class MyQueuesFragment_MembersInjector implements im0.b<MyQueuesFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<PtrMyQueuesHeader> headerViewProvider;
    private final jm0.j<LinearLayoutManager> layoutManagerProvider;
    private final jm0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PerformanceTracking> performanceTrackingProvider;
    private final jm0.j<QueuesPositionsAdapter.Factory> queuesPositionAdapterFactoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;
    private final jm0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final jm0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final jm0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final jm0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private MyQueuesFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<VirtualQueueNavigationEntriesProvider> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<LinearLayoutManager> jVar16, jm0.j<PtrMyQueuesHeader> jVar17, jm0.j<u1.c> jVar18, jm0.j<QueuesPositionsAdapter.Factory> jVar19) {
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
        this.navigationEntriesProvider = jVar14;
        this.performanceTrackingProvider = jVar15;
        this.layoutManagerProvider = jVar16;
        this.headerViewProvider = jVar17;
        this.viewModelFactoryProvider = jVar18;
        this.queuesPositionAdapterFactoryProvider = jVar19;
    }

    public static im0.b<MyQueuesFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<VirtualQueueRepository> jVar9, jm0.j<VirtualQueueThemer> jVar10, jm0.j<AuthenticationManager> jVar11, jm0.j<VirtualQueueManager> jVar12, jm0.j<VirtualQueueAnalytics> jVar13, jm0.j<VirtualQueueNavigationEntriesProvider> jVar14, jm0.j<PerformanceTracking> jVar15, jm0.j<LinearLayoutManager> jVar16, jm0.j<PtrMyQueuesHeader> jVar17, jm0.j<u1.c> jVar18, jm0.j<QueuesPositionsAdapter.Factory> jVar19) {
        return new MyQueuesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectHeaderView(MyQueuesFragment myQueuesFragment, PtrMyQueuesHeader ptrMyQueuesHeader) {
        myQueuesFragment.headerView = ptrMyQueuesHeader;
    }

    public static void injectLayoutManager(MyQueuesFragment myQueuesFragment, LinearLayoutManager linearLayoutManager) {
        myQueuesFragment.layoutManager = linearLayoutManager;
    }

    public static void injectNavigationEntriesProvider(MyQueuesFragment myQueuesFragment, VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        myQueuesFragment.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public static void injectPerformanceTracking(MyQueuesFragment myQueuesFragment, PerformanceTracking performanceTracking) {
        myQueuesFragment.performanceTracking = performanceTracking;
    }

    public static void injectQueuesPositionAdapterFactory(MyQueuesFragment myQueuesFragment, QueuesPositionsAdapter.Factory factory) {
        myQueuesFragment.queuesPositionAdapterFactory = factory;
    }

    public static void injectViewModelFactory(MyQueuesFragment myQueuesFragment, u1.c cVar) {
        myQueuesFragment.viewModelFactory = cVar;
    }

    public static void injectVirtualQueueAnalytics(MyQueuesFragment myQueuesFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        myQueuesFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(MyQueuesFragment myQueuesFragment, VirtualQueueManager virtualQueueManager) {
        myQueuesFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(MyQueuesFragment myQueuesFragment) {
        com.disney.wdpro.commons.g.d(myQueuesFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(myQueuesFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(myQueuesFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(myQueuesFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(myQueuesFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(myQueuesFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(myQueuesFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(myQueuesFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(myQueuesFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(myQueuesFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(myQueuesFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(myQueuesFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(myQueuesFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectNavigationEntriesProvider(myQueuesFragment, (VirtualQueueNavigationEntriesProvider) this.navigationEntriesProvider.get());
        injectPerformanceTracking(myQueuesFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectLayoutManager(myQueuesFragment, (LinearLayoutManager) this.layoutManagerProvider.get());
        injectHeaderView(myQueuesFragment, (PtrMyQueuesHeader) this.headerViewProvider.get());
        injectViewModelFactory(myQueuesFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectQueuesPositionAdapterFactory(myQueuesFragment, (QueuesPositionsAdapter.Factory) this.queuesPositionAdapterFactoryProvider.get());
    }
}
