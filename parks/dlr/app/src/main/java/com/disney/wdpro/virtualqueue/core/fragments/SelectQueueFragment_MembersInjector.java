package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import android.graphics.Point;
import androidx.lifecycle.u1;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectQueueFragment_MembersInjector implements sk0.b<SelectQueueFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final tk0.j<FacilityUtils> facilityUtilsProvider;
    private final tk0.j<VirtualQueueNavigationEntriesProvider> navigationEntriesProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<PerformanceTracking> performanceTrackingProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<Point> screenSizeProvider;
    private final tk0.j<SelectQueueMainAdapter.Factory> selectQueueMainAdapterFactoryProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;
    private final tk0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final tk0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final tk0.j<VirtualQueueAnalytics> vqAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> vqAuthenticationManagerProvider;
    private final tk0.j<VirtualQueueRegions> vqRegionsProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private SelectQueueFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueRegions> jVar12, tk0.j<VirtualQueueManager> jVar13, tk0.j<PicassoUtils> jVar14, tk0.j<VirtualQueueAnalytics> jVar15, tk0.j<FacilityUtils> jVar16, tk0.j<SharedPreferences> jVar17, tk0.j<VirtualQueueNavigationEntriesProvider> jVar18, tk0.j<PerformanceTracking> jVar19, tk0.j<u1.c> jVar20, tk0.j<com.disney.wdpro.commons.n> jVar21, tk0.j<Point> jVar22, tk0.j<SelectQueueMainAdapter.Factory> jVar23, tk0.j<CreatePartyFragmentRouter> jVar24) {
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
        this.vqRegionsProvider = jVar12;
        this.virtualQueueManagerProvider = jVar13;
        this.picassoUtilsProvider = jVar14;
        this.vqAnalyticsProvider = jVar15;
        this.facilityUtilsProvider = jVar16;
        this.sharedPreferencesProvider = jVar17;
        this.navigationEntriesProvider = jVar18;
        this.performanceTrackingProvider = jVar19;
        this.viewModelFactoryProvider = jVar20;
        this.parkAppConfigurationProvider = jVar21;
        this.screenSizeProvider = jVar22;
        this.selectQueueMainAdapterFactoryProvider = jVar23;
        this.createPartyRouterProvider = jVar24;
    }

    public static sk0.b<SelectQueueFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<VirtualQueueRepository> jVar9, tk0.j<VirtualQueueThemer> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<VirtualQueueRegions> jVar12, tk0.j<VirtualQueueManager> jVar13, tk0.j<PicassoUtils> jVar14, tk0.j<VirtualQueueAnalytics> jVar15, tk0.j<FacilityUtils> jVar16, tk0.j<SharedPreferences> jVar17, tk0.j<VirtualQueueNavigationEntriesProvider> jVar18, tk0.j<PerformanceTracking> jVar19, tk0.j<u1.c> jVar20, tk0.j<com.disney.wdpro.commons.n> jVar21, tk0.j<Point> jVar22, tk0.j<SelectQueueMainAdapter.Factory> jVar23, tk0.j<CreatePartyFragmentRouter> jVar24) {
        return new SelectQueueFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static void injectCreatePartyRouter(SelectQueueFragment selectQueueFragment, CreatePartyFragmentRouter createPartyFragmentRouter) {
        selectQueueFragment.createPartyRouter = createPartyFragmentRouter;
    }

    public static void injectFacilityUtils(SelectQueueFragment selectQueueFragment, FacilityUtils facilityUtils) {
        selectQueueFragment.facilityUtils = facilityUtils;
    }

    public static void injectNavigationEntriesProvider(SelectQueueFragment selectQueueFragment, VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        selectQueueFragment.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public static void injectParkAppConfiguration(SelectQueueFragment selectQueueFragment, com.disney.wdpro.commons.n nVar) {
        selectQueueFragment.parkAppConfiguration = nVar;
    }

    public static void injectPerformanceTracking(SelectQueueFragment selectQueueFragment, PerformanceTracking performanceTracking) {
        selectQueueFragment.performanceTracking = performanceTracking;
    }

    public static void injectPicassoUtils(SelectQueueFragment selectQueueFragment, PicassoUtils picassoUtils) {
        selectQueueFragment.picassoUtils = picassoUtils;
    }

    @Named("ScreenSize")
    public static void injectScreenSize(SelectQueueFragment selectQueueFragment, Point point) {
        selectQueueFragment.screenSize = point;
    }

    public static void injectSelectQueueMainAdapterFactory(SelectQueueFragment selectQueueFragment, SelectQueueMainAdapter.Factory factory) {
        selectQueueFragment.selectQueueMainAdapterFactory = factory;
    }

    public static void injectSharedPreferences(SelectQueueFragment selectQueueFragment, SharedPreferences sharedPreferences) {
        selectQueueFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectViewModelFactory(SelectQueueFragment selectQueueFragment, u1.c cVar) {
        selectQueueFragment.viewModelFactory = cVar;
    }

    public static void injectVirtualQueueManager(SelectQueueFragment selectQueueFragment, VirtualQueueManager virtualQueueManager) {
        selectQueueFragment.virtualQueueManager = virtualQueueManager;
    }

    public static void injectVqAnalytics(SelectQueueFragment selectQueueFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        selectQueueFragment.vqAnalytics = virtualQueueAnalytics;
    }

    public static void injectVqRegions(SelectQueueFragment selectQueueFragment, VirtualQueueRegions virtualQueueRegions) {
        selectQueueFragment.vqRegions = virtualQueueRegions;
    }

    public void injectMembers(SelectQueueFragment selectQueueFragment) {
        com.disney.wdpro.commons.g.d(selectQueueFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(selectQueueFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(selectQueueFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(selectQueueFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(selectQueueFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(selectQueueFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(selectQueueFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(selectQueueFragment, (dagger.android.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(selectQueueFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(selectQueueFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(selectQueueFragment, (com.disney.wdpro.httpclient.authentication.f) this.vqAuthenticationManagerProvider.get());
        injectVqRegions(selectQueueFragment, (VirtualQueueRegions) this.vqRegionsProvider.get());
        injectVirtualQueueManager(selectQueueFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectPicassoUtils(selectQueueFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectVqAnalytics(selectQueueFragment, (VirtualQueueAnalytics) this.vqAnalyticsProvider.get());
        injectFacilityUtils(selectQueueFragment, (FacilityUtils) this.facilityUtilsProvider.get());
        injectSharedPreferences(selectQueueFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectNavigationEntriesProvider(selectQueueFragment, (VirtualQueueNavigationEntriesProvider) this.navigationEntriesProvider.get());
        injectPerformanceTracking(selectQueueFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectViewModelFactory(selectQueueFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectParkAppConfiguration(selectQueueFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectScreenSize(selectQueueFragment, (Point) this.screenSizeProvider.get());
        injectSelectQueueMainAdapterFactory(selectQueueFragment, (SelectQueueMainAdapter.Factory) this.selectQueueMainAdapterFactoryProvider.get());
        injectCreatePartyRouter(selectQueueFragment, (CreatePartyFragmentRouter) this.createPartyRouterProvider.get());
    }
}
