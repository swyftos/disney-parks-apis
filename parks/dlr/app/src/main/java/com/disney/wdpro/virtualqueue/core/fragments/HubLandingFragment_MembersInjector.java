package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class HubLandingFragment_MembersInjector implements sk0.b<HubLandingFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final tk0.j<FacilityUtils> facilityUtilsProvider;
    private final tk0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SelectQueueMainAdapter.Factory> selectQueueMainAdapterFactoryProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueRegions> vqRegionsProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private HubLandingFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<PicassoUtils> jVar12, tk0.j<FacilityUtils> jVar13, tk0.j<VirtualQueueAnalytics> jVar14, tk0.j<VirtualQueueRegions> jVar15, tk0.j<VirtualQueueNavigationEntriesProvider> jVar16, tk0.j<u1.c> jVar17, tk0.j<SelectQueueMainAdapter.Factory> jVar18, tk0.j<CreatePartyFragmentRouter> jVar19) {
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
        this.picassoUtilsProvider = jVar12;
        this.facilityUtilsProvider = jVar13;
        this.vqAnalyticsProvider = jVar14;
        this.vqRegionsProvider = jVar15;
        this.navigationEntriesProvider = jVar16;
        this.viewModelFactoryProvider = jVar17;
        this.selectQueueMainAdapterFactoryProvider = jVar18;
        this.createPartyRouterProvider = jVar19;
    }

    public static sk0.b<HubLandingFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<PicassoUtils> jVar12, tk0.j<FacilityUtils> jVar13, tk0.j<VirtualQueueAnalytics> jVar14, tk0.j<VirtualQueueRegions> jVar15, tk0.j<VirtualQueueNavigationEntriesProvider> jVar16, tk0.j<u1.c> jVar17, tk0.j<SelectQueueMainAdapter.Factory> jVar18, tk0.j<CreatePartyFragmentRouter> jVar19) {
        return new HubLandingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectCreatePartyRouter(HubLandingFragment hubLandingFragment, CreatePartyFragmentRouter createPartyFragmentRouter) {
        hubLandingFragment.createPartyRouter = createPartyFragmentRouter;
    }

    public static void injectFacilityUtils(HubLandingFragment hubLandingFragment, FacilityUtils facilityUtils) {
        hubLandingFragment.facilityUtils = facilityUtils;
    }

    public static void injectNavigationEntriesProvider(HubLandingFragment hubLandingFragment, VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        hubLandingFragment.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public static void injectPicassoUtils(HubLandingFragment hubLandingFragment, PicassoUtils picassoUtils) {
        hubLandingFragment.picassoUtils = picassoUtils;
    }

    public static void injectSelectQueueMainAdapterFactory(HubLandingFragment hubLandingFragment, SelectQueueMainAdapter.Factory factory) {
        hubLandingFragment.selectQueueMainAdapterFactory = factory;
    }

    public static void injectViewModelFactory(HubLandingFragment hubLandingFragment, u1.c cVar) {
        hubLandingFragment.viewModelFactory = cVar;
    }

    public static void injectVqAnalytics(HubLandingFragment hubLandingFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        hubLandingFragment.vqAnalytics = virtualQueueAnalytics;
    }

    public static void injectVqRegions(HubLandingFragment hubLandingFragment, VirtualQueueRegions virtualQueueRegions) {
        hubLandingFragment.vqRegions = virtualQueueRegions;
    }

    public void injectMembers(HubLandingFragment hubLandingFragment) {
        com.disney.wdpro.commons.g.d(hubLandingFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(hubLandingFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(hubLandingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(hubLandingFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(hubLandingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(hubLandingFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(hubLandingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(hubLandingFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(hubLandingFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(hubLandingFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(hubLandingFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
        injectPicassoUtils(hubLandingFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectFacilityUtils(hubLandingFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectVqAnalytics(hubLandingFragment, (VirtualQueueAnalytics) this.vqAnalyticsProvider.get());
        injectVqRegions(hubLandingFragment, (VirtualQueueRegions) this.vqRegionsProvider.get());
        injectNavigationEntriesProvider(hubLandingFragment, (VirtualQueueNavigationEntriesProvider) this.navigationEntriesProvider.get());
        injectViewModelFactory(hubLandingFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectSelectQueueMainAdapterFactory(hubLandingFragment, (SelectQueueMainAdapter.Factory) this.selectQueueMainAdapterFactoryProvider.get());
        injectCreatePartyRouter(hubLandingFragment, (CreatePartyFragmentRouter) this.createPartyRouterProvider.get());
    }
}
