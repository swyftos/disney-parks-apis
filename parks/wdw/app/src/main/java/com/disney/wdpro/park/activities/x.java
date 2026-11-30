package com.disney.wdpro.park.activities;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.dashboard.z0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public final class x implements im0.b<FinderActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.d> analyticsTimeTrackerProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.google.common.base.p<com.disney.wdpro.park.b>> autoLoginHandlerOptionalProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.h> ddAnimationUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.deeplink.s> deepLinkDispatcherProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> defaultLocationSettingsProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.deeplink.y> finderDeepLinkHandlerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.j> googlePlayServicesCheckerProvider;
    private final jm0.j<com.disney.wdpro.support.util.gradient.b> gradientVisibilityStateProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.google.common.base.p<com.disney.wdpro.dash.couchbase.m>> locationEventListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> onboardingLocationSettingsProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final jm0.j<v40.a> parkWorkManagerUtilsProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final jm0.j<dm.g> pushNavProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.park.splash.f> splashAnimationHelperProvider;
    private final jm0.j<z0> startupMessagesProvider;
    private final jm0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;
    private final jm0.j<com.disney.wdpro.park.tutorial.p> tutorialUtilsProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;
    private final jm0.j<u1.c> viewModelProviderFactoryProvider;

    public static void A(FinderActivity finderActivity, com.disney.wdpro.analytics.t tVar) {
        finderActivity.timeTracker = tVar;
    }

    public static void B(FinderActivity finderActivity, com.disney.wdpro.park.tutorial.p pVar) {
        finderActivity.tutorialUtils = pVar;
    }

    public static void C(FinderActivity finderActivity, Vendomatic vendomatic) {
        finderActivity.vendomatic = vendomatic;
    }

    public static void D(FinderActivity finderActivity, u1.c cVar) {
        finderActivity.viewModelProviderFactory = cVar;
    }

    public static void a(FinderActivity finderActivity, com.disney.wdpro.commons.monitor.d dVar) {
        finderActivity.analyticsTimeTracker = dVar;
    }

    public static void b(FinderActivity finderActivity, com.google.common.base.p<com.disney.wdpro.park.b> pVar) {
        finderActivity.autoLoginHandlerOptional = pVar;
    }

    public static void c(FinderActivity finderActivity, com.disney.wdpro.park.braze.c cVar) {
        finderActivity.brazeHelper = cVar;
    }

    public static void d(FinderActivity finderActivity, im0.a<com.disney.wdpro.dash.couchbase.m> aVar) {
        finderActivity.dbManager = aVar;
    }

    public static void e(FinderActivity finderActivity, com.disney.wdpro.dash.couchbase.h hVar) {
        finderActivity.ddAnimationUtils = hVar;
    }

    public static void f(FinderActivity finderActivity, com.disney.wdpro.park.deeplink.s sVar) {
        finderActivity.deepLinkDispatcher = sVar;
    }

    @Named("locationSettingsDefault")
    public static void g(FinderActivity finderActivity, com.disney.wdpro.support.permissions.m mVar) {
        finderActivity.defaultLocationSettings = mVar;
    }

    public static void h(FinderActivity finderActivity, com.disney.wdpro.commons.i18n.a aVar) {
        finderActivity.disneyLocale = aVar;
    }

    public static void i(FinderActivity finderActivity, oo.j jVar) {
        finderActivity.experienceRepository = jVar;
    }

    public static void j(FinderActivity finderActivity, com.disney.wdpro.park.finder.b bVar) {
        finderActivity.finderConfiguration = bVar;
    }

    public static void k(FinderActivity finderActivity, im0.a<com.disney.wdpro.park.deeplink.y> aVar) {
        finderActivity.finderDeepLinkHandler = aVar;
    }

    public static void l(FinderActivity finderActivity, com.disney.wdpro.dash.couchbase.j jVar) {
        finderActivity.googlePlayServicesChecker = jVar;
    }

    public static void m(FinderActivity finderActivity, com.disney.wdpro.support.util.gradient.b bVar) {
        finderActivity.gradientVisibilityState = bVar;
    }

    @Named("launcherRegistration")
    public static void n(FinderActivity finderActivity, k80.g gVar) {
        finderActivity.launcherRegistration = gVar;
    }

    public static void o(FinderActivity finderActivity, LiveConfigurations liveConfigurations) {
        finderActivity.liveConfigurations = liveConfigurations;
    }

    public static void p(FinderActivity finderActivity, com.google.common.base.p<com.disney.wdpro.dash.couchbase.m> pVar) {
        finderActivity.locationEventListener = pVar;
    }

    public static void q(FinderActivity finderActivity, com.disney.wdpro.commons.monitor.l lVar) {
        finderActivity.locationMonitor = lVar;
    }

    @Named("locationSettingsOnboarding")
    public static void r(FinderActivity finderActivity, com.disney.wdpro.support.permissions.m mVar) {
        finderActivity.onboardingLocationSettings = mVar;
    }

    public static void s(FinderActivity finderActivity, com.disney.wdpro.commons.n nVar) {
        finderActivity.parkAppConfiguration = nVar;
    }

    public static void t(FinderActivity finderActivity, com.disney.wdpro.dash.couchbase.o oVar) {
        finderActivity.parkLibLocalizationUtils = oVar;
    }

    public static void u(FinderActivity finderActivity, v40.a aVar) {
        finderActivity.parkWorkManagerUtils = aVar;
    }

    public static void v(FinderActivity finderActivity, com.disney.wdpro.dash.couchbase.t tVar) {
        finderActivity.performanceTrackingUtil = tVar;
    }

    public static void w(FinderActivity finderActivity, com.disney.wdpro.support.permissions.a0 a0Var) {
        finderActivity.permissionsUtil = a0Var;
    }

    public static void x(FinderActivity finderActivity, dm.g gVar) {
        finderActivity.pushNav = gVar;
    }

    public static void y(FinderActivity finderActivity, com.disney.wdpro.park.splash.f fVar) {
        finderActivity.splashAnimationHelper = fVar;
    }

    public static void z(FinderActivity finderActivity, z0 z0Var) {
        finderActivity.startupMessages = z0Var;
    }
}
