package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class DetailFragment_MembersInjector implements sk0.b<DetailFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<LoggedInUser> loggedInUserProvider;
    private final tk0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<PeekViewActions> peekViewActionsProvider;
    private final tk0.j<PerformanceTracking> performanceTrackingProvider;
    private final tk0.j<QueuesPositionsAdapter.Factory> queuesPositionsAdapterFactoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final tk0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private DetailFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<VirtualQueueNavigationEntriesProvider> jVar14, tk0.j<com.disney.wdpro.commons.n> jVar15, tk0.j<SharedPreferences> jVar16, tk0.j<PerformanceTracking> jVar17, tk0.j<VirtualQueueAnalytics> jVar18, tk0.j<PeekViewActions> jVar19, tk0.j<LoggedInUser> jVar20, tk0.j<QueuesPositionsAdapter.Factory> jVar21) {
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
        this.parkAppConfigurationProvider = jVar15;
        this.sharedPreferencesProvider = jVar16;
        this.performanceTrackingProvider = jVar17;
        this.vqAnalyticsProvider = jVar18;
        this.peekViewActionsProvider = jVar19;
        this.loggedInUserProvider = jVar20;
        this.queuesPositionsAdapterFactoryProvider = jVar21;
    }

    public static sk0.b<DetailFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<VirtualQueueNavigationEntriesProvider> jVar14, tk0.j<com.disney.wdpro.commons.n> jVar15, tk0.j<SharedPreferences> jVar16, tk0.j<PerformanceTracking> jVar17, tk0.j<VirtualQueueAnalytics> jVar18, tk0.j<PeekViewActions> jVar19, tk0.j<LoggedInUser> jVar20, tk0.j<QueuesPositionsAdapter.Factory> jVar21) {
        return new DetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectLoggedInUser(DetailFragment detailFragment, LoggedInUser loggedInUser) {
        detailFragment.loggedInUser = loggedInUser;
    }

    public static void injectNavigationEntriesProvider(DetailFragment detailFragment, VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        detailFragment.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public static void injectParkAppConfiguration(DetailFragment detailFragment, com.disney.wdpro.commons.n nVar) {
        detailFragment.parkAppConfiguration = nVar;
    }

    public static void injectPeekViewActions(DetailFragment detailFragment, PeekViewActions peekViewActions) {
        detailFragment.peekViewActions = peekViewActions;
    }

    public static void injectPerformanceTracking(DetailFragment detailFragment, PerformanceTracking performanceTracking) {
        detailFragment.performanceTracking = performanceTracking;
    }

    public static void injectQueuesPositionsAdapterFactory(DetailFragment detailFragment, QueuesPositionsAdapter.Factory factory) {
        detailFragment.queuesPositionsAdapterFactory = factory;
    }

    public static void injectSharedPreferences(DetailFragment detailFragment, SharedPreferences sharedPreferences) {
        detailFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectVirtualQueueAnalytics(DetailFragment detailFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        detailFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(DetailFragment detailFragment, VirtualQueueManager virtualQueueManager) {
        detailFragment.virtualQueueManager = virtualQueueManager;
    }

    public static void injectVqAnalytics(DetailFragment detailFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        detailFragment.vqAnalytics = virtualQueueAnalytics;
    }

    public void injectMembers(DetailFragment detailFragment) {
        com.disney.wdpro.commons.g.d(detailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(detailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(detailFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(detailFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(detailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(detailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(detailFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(detailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(detailFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(detailFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(detailFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(detailFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(detailFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectNavigationEntriesProvider(detailFragment, (VirtualQueueNavigationEntriesProvider) this.navigationEntriesProvider.get());
        injectParkAppConfiguration(detailFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectSharedPreferences(detailFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectPerformanceTracking(detailFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectVqAnalytics(detailFragment, (VirtualQueueAnalytics) this.vqAnalyticsProvider.get());
        injectPeekViewActions(detailFragment, (PeekViewActions) this.peekViewActionsProvider.get());
        injectLoggedInUser(detailFragment, (LoggedInUser) this.loggedInUserProvider.get());
        injectQueuesPositionsAdapterFactory(detailFragment, (QueuesPositionsAdapter.Factory) this.queuesPositionsAdapterFactoryProvider.get());
    }
}
