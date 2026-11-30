package com.disney.wdpro.park.activities;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k0 implements sk0.b<SplashActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.policy.a> ageBandPolicyProvider;
    private final tk0.j<f40.a> ageBlockingNavigatorProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.park.v> finderNavigationEntriesProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<com.disney.wdpro.park.deeplink.b0> mainDeepLinkHandlerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final tk0.j<kl.g> pushNavProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.park.splash.f> splashAnimationHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.d> timeTrackerProvider;
    private final tk0.j<com.disney.wdpro.park.tutorial.p> tutorialUtilsProvider;

    public static void a(SplashActivity splashActivity, com.disney.wdpro.commons.policy.a aVar) {
        splashActivity.ageBandPolicy = aVar;
    }

    public static void b(SplashActivity splashActivity, f40.a aVar) {
        splashActivity.ageBlockingNavigator = aVar;
    }

    public static void c(SplashActivity splashActivity, com.disney.wdpro.park.analytics.f fVar) {
        splashActivity.analyticsUtil = fVar;
    }

    public static void d(SplashActivity splashActivity, sk0.a<com.disney.wdpro.park.v> aVar) {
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

    public static void i(SplashActivity splashActivity, kl.g gVar) {
        splashActivity.pushNav = gVar;
    }

    public static void j(SplashActivity splashActivity, com.disney.wdpro.park.splash.f fVar) {
        splashActivity.splashAnimationHelper = fVar;
    }

    public static void k(SplashActivity splashActivity, sk0.a<com.disney.wdpro.commons.monitor.d> aVar) {
        splashActivity.timeTracker = aVar;
    }

    public static void l(SplashActivity splashActivity, com.disney.wdpro.park.tutorial.p pVar) {
        splashActivity.tutorialUtils = pVar;
    }
}
