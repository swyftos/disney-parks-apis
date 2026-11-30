package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class DetailFragment_MembersInjector implements bl0.b<DetailFragment> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<LoggedInUser> loggedInUserProvider;
    private final dl0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<PeekViewActions> peekViewActionsProvider;
    private final dl0.j<PerformanceTracking> performanceTrackingProvider;
    private final dl0.j<QueuesPositionsAdapter.Factory> queuesPositionsAdapterFactoryProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SharedPreferences> sharedPreferencesProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final dl0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final dl0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final dl0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private DetailFragment_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<VirtualQueueNavigationEntriesProvider> jVar14, dl0.j<com.disney.wdpro.commons.n> jVar15, dl0.j<SharedPreferences> jVar16, dl0.j<PerformanceTracking> jVar17, dl0.j<VirtualQueueAnalytics> jVar18, dl0.j<PeekViewActions> jVar19, dl0.j<LoggedInUser> jVar20, dl0.j<QueuesPositionsAdapter.Factory> jVar21) {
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

    public static bl0.b<DetailFragment> create(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<VirtualQueueManager> jVar12, dl0.j<VirtualQueueAnalytics> jVar13, dl0.j<VirtualQueueNavigationEntriesProvider> jVar14, dl0.j<com.disney.wdpro.commons.n> jVar15, dl0.j<SharedPreferences> jVar16, dl0.j<PerformanceTracking> jVar17, dl0.j<VirtualQueueAnalytics> jVar18, dl0.j<PeekViewActions> jVar19, dl0.j<LoggedInUser> jVar20, dl0.j<QueuesPositionsAdapter.Factory> jVar21) {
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
        com.disney.wdpro.commons.g.a(detailFragment, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(detailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(detailFragment, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(detailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(detailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(detailFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(detailFragment, (cl0.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(detailFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(detailFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(detailFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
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
