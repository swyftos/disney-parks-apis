package com.disney.wdpro.park.dashboard;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.i6;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public final class o0 implements im0.b<n0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.c> appBarStatusAnimationHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.d> appLifeCycleStateProvider;
    private final jm0.j<AuthenticationDataProvider> authenticationDataProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<com.disney.wdpro.support.util.w> mediaTypeUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.n> notificationsSettingsHelperProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> onboardingLocationSettingsProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final jm0.j<com.google.common.base.p<i6>> parkReservationApiClientProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.utils.c> themeableHeaderNewRelicHelperProvider;
    private final jm0.j<com.disney.wdpro.park.tutorial.p> tutorailUtilsProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;
    private final jm0.j<u1.c> viewModelProviderFactoryProvider;

    public static void a(n0 n0Var, com.disney.wdpro.park.analytics.f fVar) {
        n0Var.analyticsUtil = fVar;
    }

    public static void b(n0 n0Var, com.disney.wdpro.park.helpers.c cVar) {
        n0Var.appBarStatusAnimationHelper = cVar;
    }

    public static void c(n0 n0Var, com.disney.wdpro.dash.couchbase.d dVar) {
        n0Var.appLifeCycleState = dVar;
    }

    public static void d(n0 n0Var, AuthenticationDataProvider authenticationDataProvider) {
        n0Var.authenticationDataProvider = authenticationDataProvider;
    }

    public static void e(n0 n0Var, com.disney.wdpro.support.permissions.b bVar) {
        n0Var.bluetoothSettingsHelper = bVar;
    }

    @Named("")
    public static void f(n0 n0Var, k80.g gVar) {
        n0Var.launcherRegistration = gVar;
    }

    public static void g(n0 n0Var, com.disney.wdpro.support.util.w wVar) {
        n0Var.mediaTypeUtil = wVar;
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

    public static void k(n0 n0Var, com.google.common.base.p<i6> pVar) {
        n0Var.parkReservationApiClient = pVar;
    }

    public static void l(n0 n0Var, com.disney.wdpro.dash.couchbase.t tVar) {
        n0Var.performanceTrackingUtil = tVar;
    }

    public static void m(n0 n0Var, com.disney.wdpro.support.permissions.a0 a0Var) {
        n0Var.permissionsUtil = a0Var;
    }

    public static void n(n0 n0Var, com.disney.wdpro.park.dashboard.utils.c cVar) {
        n0Var.themeableHeaderNewRelicHelper = cVar;
    }

    public static void o(n0 n0Var, com.disney.wdpro.park.tutorial.p pVar) {
        n0Var.tutorailUtils = pVar;
    }

    public static void p(n0 n0Var, u1.c cVar) {
        n0Var.viewModelProviderFactory = cVar;
    }
}
