package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.SharedPreferences;
import android.graphics.Point;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment_MembersInjector;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class HowToVisitFragment_MembersInjector implements bl0.b<HowToVisitFragment> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<PerformanceTracking> performanceTrackingProvider;
    private final dl0.j<PicassoUtils> picassoUtilsProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<Point> screenSizeProvider;
    private final dl0.j<SharedPreferences> sharedPreferencesProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueManager> virtualQueueManagerProvider;
    private final dl0.j<VirtualQueueRepository> virtualQueueRepositoryProvider;
    private final dl0.j<AuthenticationManager> vqAuthenticationManagerProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private HowToVisitFragment_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<SharedPreferences> jVar12, dl0.j<VirtualQueueManager> jVar13, dl0.j<VirtualQueueAnalytics> jVar14, dl0.j<PicassoUtils> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<PerformanceTracking> jVar17, dl0.j<Point> jVar18) {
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
        this.sharedPreferencesProvider = jVar12;
        this.virtualQueueManagerProvider = jVar13;
        this.virtualQueueAnalyticsProvider = jVar14;
        this.picassoUtilsProvider = jVar15;
        this.parkAppConfigurationProvider = jVar16;
        this.performanceTrackingProvider = jVar17;
        this.screenSizeProvider = jVar18;
    }

    public static bl0.b<HowToVisitFragment> create(dl0.j<StickyEventBus> jVar, dl0.j<qm.j> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.aligator.c.b> jVar5, dl0.j<Optional<zo.b>> jVar6, dl0.j<zo.c> jVar7, dl0.j<cl0.f<Object>> jVar8, dl0.j<VirtualQueueRepository> jVar9, dl0.j<VirtualQueueThemer> jVar10, dl0.j<AuthenticationManager> jVar11, dl0.j<SharedPreferences> jVar12, dl0.j<VirtualQueueManager> jVar13, dl0.j<VirtualQueueAnalytics> jVar14, dl0.j<PicassoUtils> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<PerformanceTracking> jVar17, dl0.j<Point> jVar18) {
        return new HowToVisitFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectParkAppConfiguration(HowToVisitFragment howToVisitFragment, com.disney.wdpro.commons.n nVar) {
        howToVisitFragment.parkAppConfiguration = nVar;
    }

    public static void injectPerformanceTracking(HowToVisitFragment howToVisitFragment, PerformanceTracking performanceTracking) {
        howToVisitFragment.performanceTracking = performanceTracking;
    }

    public static void injectPicassoUtils(HowToVisitFragment howToVisitFragment, PicassoUtils picassoUtils) {
        howToVisitFragment.picassoUtils = picassoUtils;
    }

    @Named("ScreenSize")
    public static void injectScreenSize(HowToVisitFragment howToVisitFragment, Point point) {
        howToVisitFragment.screenSize = point;
    }

    public static void injectSharedPreferences(HowToVisitFragment howToVisitFragment, SharedPreferences sharedPreferences) {
        howToVisitFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectVirtualQueueAnalytics(HowToVisitFragment howToVisitFragment, VirtualQueueAnalytics virtualQueueAnalytics) {
        howToVisitFragment.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public static void injectVirtualQueueManager(HowToVisitFragment howToVisitFragment, VirtualQueueManager virtualQueueManager) {
        howToVisitFragment.virtualQueueManager = virtualQueueManager;
    }

    public void injectMembers(HowToVisitFragment howToVisitFragment) {
        com.disney.wdpro.commons.g.d(howToVisitFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(howToVisitFragment, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(howToVisitFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(howToVisitFragment, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(howToVisitFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(howToVisitFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(howToVisitFragment, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(howToVisitFragment, (cl0.f) this.androidInjectorProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVirtualQueueRepository(howToVisitFragment, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqThemer(howToVisitFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
        VirtualQueueBaseFragment_MembersInjector.injectVqAuthenticationManager(howToVisitFragment, (AuthenticationManager) this.vqAuthenticationManagerProvider.get());
        injectSharedPreferences(howToVisitFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectVirtualQueueManager(howToVisitFragment, (VirtualQueueManager) this.virtualQueueManagerProvider.get());
        injectVirtualQueueAnalytics(howToVisitFragment, (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
        injectPicassoUtils(howToVisitFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectParkAppConfiguration(howToVisitFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectPerformanceTracking(howToVisitFragment, (PerformanceTracking) this.performanceTrackingProvider.get());
        injectScreenSize(howToVisitFragment, (Point) this.screenSizeProvider.get());
    }
}
