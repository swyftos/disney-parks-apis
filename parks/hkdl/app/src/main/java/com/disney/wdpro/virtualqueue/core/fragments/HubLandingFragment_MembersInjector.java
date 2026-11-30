package com.disney.wdpro.virtualqueue.core.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class HubLandingFragment_MembersInjector implements bl0.b<HubLandingFragment> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final dl0.j<FacilityUtils> facilityUtilsProvider;
    private final dl0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<PicassoUtils> picassoUtilsProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SelectQueueMainAdapter.Factory> selectQueueMainAdapterFactoryProvider;
    private final dl0.j<u1.c> viewModelFactoryProvider;
    private final dl0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final dl0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final dl0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final dl0.j<VirtualQueueRegions> vqRegionsProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private HubLandingFragment_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<PicassoUtils> jVar12, dl0.j<FacilityUtils> jVar13, dl0.j<VirtualQueueAnalytics> jVar14, dl0.j<VirtualQueueRegions> jVar15, dl0.j<VirtualQueueNavigationEntriesProvider> jVar16, dl0.j<u1.c> jVar17, dl0.j<SelectQueueMainAdapter.Factory> jVar18, dl0.j<CreatePartyFragmentRouter> jVar19) {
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

    public static bl0.b<HubLandingFragment> create(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<PicassoUtils> jVar12, dl0.j<FacilityUtils> jVar13, dl0.j<VirtualQueueAnalytics> jVar14, dl0.j<VirtualQueueRegions> jVar15, dl0.j<VirtualQueueNavigationEntriesProvider> jVar16, dl0.j<u1.c> jVar17, dl0.j<SelectQueueMainAdapter.Factory> jVar18, dl0.j<CreatePartyFragmentRouter> jVar19) {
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
        com.disney.wdpro.commons.g.a(hubLandingFragment, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(hubLandingFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(hubLandingFragment, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(hubLandingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(hubLandingFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(hubLandingFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(hubLandingFragment, (cl0.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(hubLandingFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(hubLandingFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(hubLandingFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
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
