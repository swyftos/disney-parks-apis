package com.disney.wdpro.park.dashboard;

import androidx.lifecycle.u1;
import com.disney.wdpro.park.j6;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o0 implements sk0.b<n0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.c> appBarStatusAnimationHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.d> appLifeCycleStateProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.e> authenticationDataProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<com.disney.wdpro.support.util.v> mediaTypeUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.n> notificationsSettingsHelperProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> onboardingLocationSettingsProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<com.google.common.base.p<j6>> parkReservationApiClientProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.utils.e> themeableHeaderNewRelicHelperProvider;
    private final tk0.j<com.disney.wdpro.park.tutorial.p> tutorailUtilsProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;
    private final tk0.j<u1.c> viewModelProviderFactoryProvider;

    public static void a(n0 n0Var, com.disney.wdpro.park.analytics.f fVar) {
        n0Var.analyticsUtil = fVar;
    }

    public static void b(n0 n0Var, com.disney.wdpro.park.helpers.c cVar) {
        n0Var.appBarStatusAnimationHelper = cVar;
    }

    public static void c(n0 n0Var, com.disney.wdpro.dash.couchbase.d dVar) {
        n0Var.appLifeCycleState = dVar;
    }

    public static void d(n0 n0Var, com.disney.wdpro.httpclient.authentication.e eVar) {
        n0Var.authenticationDataProvider = eVar;
    }

    public static void e(n0 n0Var, com.disney.wdpro.support.permissions.b bVar) {
        n0Var.bluetoothSettingsHelper = bVar;
    }

    @Named("")
    public static void f(n0 n0Var, k70.g gVar) {
        n0Var.launcherRegistration = gVar;
    }

    public static void g(n0 n0Var, com.disney.wdpro.support.util.v vVar) {
        n0Var.mediaTypeUtil = vVar;
    }

    public static void h(n0 n0Var, com.disney.wdpro.support.permissions.n nVar) {
        n0Var.notificationsSettingsHelper = nVar;
    }

    @Named("locationSettingsOnboarding")
    public static void i(n0 n0Var, com.disney.wdpro.support.permissions.m mVar) {
        n0Var.onboardingLocationSettings = mVar;
    }

    public static void j(n0 n0Var, com.disney.wdpro.dash.couchbase.o oVar) {
        n0Var.parkLibLocalizationUtils = oVar;
    }

    public static void k(n0 n0Var, com.google.common.base.p<j6> pVar) {
        n0Var.parkReservationApiClient = pVar;
    }

    public static void l(n0 n0Var, com.disney.wdpro.dash.couchbase.t tVar) {
        n0Var.performanceTrackingUtil = tVar;
    }

    public static void m(n0 n0Var, com.disney.wdpro.support.permissions.a0 a0Var) {
        n0Var.permissionsUtil = a0Var;
    }

    public static void n(n0 n0Var, com.disney.wdpro.park.dashboard.utils.e eVar) {
        n0Var.themeableHeaderNewRelicHelper = eVar;
    }

    public static void o(n0 n0Var, com.disney.wdpro.park.tutorial.p pVar) {
        n0Var.tutorailUtils = pVar;
    }

    public static void p(n0 n0Var, u1.c cVar) {
        n0Var.viewModelProviderFactory = cVar;
    }
}
