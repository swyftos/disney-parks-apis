package com.disney.wdpro.park.tutorial;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public final class n implements im0.b<TutorialActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<b> bluetoothPermissionProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> defaultLocationSettingsProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<e> genericMapPrivacyPermissionHandlerProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<z80.b> mapFeatureToggleProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<f> notificationsPermissionProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.n> notificationsSettingsHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final jm0.j<t> performanceTrackingUtilProvider;
    private final jm0.j<a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.d> timeTrackerProvider;
    private final jm0.j<p> tutorialUtilsProvider;

    public static void a(TutorialActivity tutorialActivity, com.disney.wdpro.park.analytics.f fVar) {
        tutorialActivity.analyticsUtil = fVar;
    }

    public static void b(TutorialActivity tutorialActivity, b bVar) {
        tutorialActivity.bluetoothPermission = bVar;
    }

    public static void c(TutorialActivity tutorialActivity, com.disney.wdpro.support.permissions.b bVar) {
        tutorialActivity.bluetoothSettingsHelper = bVar;
    }

    @Named("locationSettingsDefault")
    public static void d(TutorialActivity tutorialActivity, com.disney.wdpro.support.permissions.m mVar) {
        tutorialActivity.defaultLocationSettings = mVar;
    }

    public static void e(TutorialActivity tutorialActivity, com.disney.wdpro.park.finder.b bVar) {
        tutorialActivity.finderConfiguration = bVar;
    }

    public static void f(TutorialActivity tutorialActivity, e eVar) {
        tutorialActivity.genericMapPrivacyPermissionHandler = eVar;
    }

    @Named("")
    public static void g(TutorialActivity tutorialActivity, k80.g gVar) {
        tutorialActivity.launcherRegistration = gVar;
    }

    public static void h(TutorialActivity tutorialActivity, z80.b bVar) {
        tutorialActivity.mapFeatureToggle = bVar;
    }

    public static void i(TutorialActivity tutorialActivity, f fVar) {
        tutorialActivity.notificationsPermission = fVar;
    }

    public static void j(TutorialActivity tutorialActivity, com.disney.wdpro.support.permissions.n nVar) {
        tutorialActivity.notificationsSettingsHelper = nVar;
    }

    public static void k(TutorialActivity tutorialActivity, com.disney.wdpro.dash.couchbase.o oVar) {
        tutorialActivity.parkLibLocalizationUtils = oVar;
    }

    public static void l(TutorialActivity tutorialActivity, t tVar) {
        tutorialActivity.performanceTrackingUtil = tVar;
    }

    public static void m(TutorialActivity tutorialActivity, a0 a0Var) {
        tutorialActivity.permissionsUtil = a0Var;
    }

    public static void n(TutorialActivity tutorialActivity, com.disney.wdpro.commons.monitor.d dVar) {
        tutorialActivity.timeTracker = dVar;
    }

    public static void o(TutorialActivity tutorialActivity, p pVar) {
        tutorialActivity.tutorialUtils = pVar;
    }
}
