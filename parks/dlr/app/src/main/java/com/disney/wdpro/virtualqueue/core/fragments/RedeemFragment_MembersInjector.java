package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.VirtualQueueDestinationProviderImpl;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.redeem.RedeemAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class RedeemFragment_MembersInjector implements sk0.b<RedeemFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PerformanceTracking> performanceTrackingProvider;
    private final tk0.j<RedeemAdapter.Factory> redeemAdapterFactoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final tk0.j<VirtualQueueDestinationProviderImpl> virtualQueueDestinationProvider;
    private final tk0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private RedeemFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<PerformanceTracking> jVar14, tk0.j<VirtualQueueDestinationProviderImpl> jVar15, tk0.j<RedeemAdapter.Factory> jVar16) {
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
        this.virtualQueueDestinationProvider = jVar15;
        this.redeemAdapterFactoryProvider = jVar16;
    }

    public static sk0.b<RedeemFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueManager> jVar12, tk0.j<VirtualQueueAnalytics> jVar13, tk0.j<PerformanceTracking> jVar14, tk0.j<VirtualQueueDestinationProviderImpl> jVar15, tk0.j<RedeemAdapter.Factory> jVar16) {
        return new RedeemFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectPerformanceTracking(RedeemFragment redeemFragment, PerformanceTracking performanceTracking) {
        redeemFragment.performanceTracking = performanceTracking;
    }

    public static void injectRedeemAdapterFactory(RedeemFragment redeemFragment, RedeemAdapter.Factory factory) {
        redeemFragment.redeemAdapterFactory = factory;
    }

    public static void injectVirtualQueueAnalytics(RedeemFragment redeemFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        redeemFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueDestinationProvider(RedeemFragment redeemFragment, VirtualQueueDestinationProviderImpl virtualQueueDestinationProviderImpl) {
        redeemFragment.virtualQueueDestinationProvider = virtualQueueDestinationProviderImpl;
    }

    public static void injectVirtualQueueManager(RedeemFragment redeemFragment, VirtualQueueManager virtualQueueManager) {
        redeemFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(RedeemFragment redeemFragment) {
        com.disney.wdpro.commons.g.d(redeemFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(redeemFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(redeemFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(redeemFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(redeemFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(redeemFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(redeemFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(redeemFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(redeemFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(redeemFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(redeemFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
        injectVirtualQueueManager(redeemFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(redeemFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectPerformanceTracking(redeemFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectVirtualQueueDestinationProvider(redeemFragment, (VirtualQueueDestinationProviderImpl) this.virtualQueueDestinationProvider.get());
        injectRedeemAdapterFactory(redeemFragment, (RedeemAdapter.Factory) this.redeemAdapterFactoryProvider.get());
    }
}
