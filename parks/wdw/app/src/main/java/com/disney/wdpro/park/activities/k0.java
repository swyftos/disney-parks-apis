package com.disney.wdpro.park.activities;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class k0 implements im0.b<SplashActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.policy.a> ageBandPolicyProvider;
    private final jm0.j<t40.a> ageBlockingNavigatorProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.park.v> finderNavigationEntriesProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<com.disney.wdpro.park.deeplink.b0> mainDeepLinkHandlerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final jm0.j<dm.g> pushNavProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.park.splash.f> splashAnimationHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.d> timeTrackerProvider;
    private final jm0.j<com.disney.wdpro.park.tutorial.p> tutorialUtilsProvider;

    public static void a(SplashActivity splashActivity, com.disney.wdpro.commons.policy.a aVar) {
        splashActivity.ageBandPolicy = aVar;
    }

    public static void b(SplashActivity splashActivity, t40.a aVar) {
        splashActivity.ageBlockingNavigator = aVar;
    }

    public static void c(SplashActivity splashActivity, com.disney.wdpro.park.analytics.f fVar) {
        splashActivity.analyticsUtil = fVar;
    }

    public static void d(SplashActivity splashActivity, im0.a<com.disney.wdpro.park.v> aVar) {
        splashActivity.finderNavigationEntriesProvider = aVar;
    }

    @Named("ioDispatcher")
    public static void e(SplashActivity splashActivity, l0 l0Var) {
        splashActivity.ioDispatcher = l0Var;
    }

    public static void f(SplashActivity splashActivity, com.disney.wdpro.park.deeplink.b0 b0Var) {
        splashActivity.mainDeepLinkHandler = b0Var;
    }

    public static void g(SplashActivity splashActivity, com.disney.wdpro.commons.n nVar) {
        splashActivity.parkAppConfig = nVar;
    }

    public static void h(SplashActivity splashActivity, com.disney.wdpro.dash.couchbase.t tVar) {
        splashActivity.performanceTrackingUtil = tVar;
    }

    public static void i(SplashActivity splashActivity, dm.g gVar) {
        splashActivity.pushNav = gVar;
    }

    public static void j(SplashActivity splashActivity, com.disney.wdpro.park.splash.f fVar) {
        splashActivity.splashAnimationHelper = fVar;
    }

    public static void k(SplashActivity splashActivity, im0.a<com.disney.wdpro.commons.monitor.d> aVar) {
        splashActivity.timeTracker = aVar;
    }

    public static void l(SplashActivity splashActivity, com.disney.wdpro.park.tutorial.p pVar) {
        splashActivity.tutorialUtils = pVar;
    }
}
