package com.disney.wdpro.park.fragments;

import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public final class s4 implements im0.b<r4> {
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.j> apptentiveFeedbackHandlerProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.i> dashboardProvider;
    private final jm0.j<com.disney.wdpro.park.settings.f> dashboardSecretSettingsProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<hn.a> disneySqliteProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;
    private final jm0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final jm0.j<z80.b> mapFeatureToggleProvider;
    private final jm0.j<Optional<com.disney.wdpro.dash.couchbase.n>> mapUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.onetrust.l> oneTrustTokenApiProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    public static void a(r4 r4Var, com.disney.wdpro.park.analytics.i iVar) {
        r4Var.appInstanceIdProvider = iVar;
    }

    public static void b(r4 r4Var, com.disney.wdpro.commons.settings.b bVar) {
        r4Var.appSettings = bVar;
    }

    public static void c(r4 r4Var, com.disney.wdpro.park.analytics.j jVar) {
        r4Var.apptentiveFeedbackHandler = jVar;
    }

    public static void d(r4 r4Var, AuthenticationManager authenticationManager) {
        r4Var.authenticationManager = authenticationManager;
    }

    @Named(com.disney.wdpro.park.n1.DASHBOARD_PROVIDER)
    public static void e(r4 r4Var, com.disney.wdpro.park.dashboard.i iVar) {
        r4Var.dashboardProvider = iVar;
    }

    public static void f(r4 r4Var, com.disney.wdpro.park.settings.f fVar) {
        r4Var.dashboardSecretSettings = fVar;
    }

    public static void g(r4 r4Var, com.disney.wdpro.dash.couchbase.m mVar) {
        r4Var.dbManager = mVar;
    }

    public static void h(r4 r4Var, hn.a aVar) {
        r4Var.disneySqlite = aVar;
    }

    public static void i(r4 r4Var, com.disney.wdpro.park.helpers.d dVar) {
        r4Var.eventWatcherHelper = dVar;
    }

    public static void j(r4 r4Var, FakeLocationManager fakeLocationManager) {
        r4Var.fakeLocationManager = fakeLocationManager;
    }

    public static void k(r4 r4Var, com.disney.wdpro.park.finder.b bVar) {
        r4Var.finderConfiguration = bVar;
    }

    public static void l(r4 r4Var, com.disney.wdpro.facilityui.maps.r rVar) {
        r4Var.mapConfiguration = rVar;
    }

    public static void m(r4 r4Var, z80.b bVar) {
        r4Var.mapFeatureToggle = bVar;
    }

    public static void n(r4 r4Var, Optional<com.disney.wdpro.dash.couchbase.n> optional) {
        r4Var.mapUtils = optional;
    }

    public static void o(r4 r4Var, com.disney.wdpro.park.onetrust.l lVar) {
        r4Var.oneTrustTokenApi = lVar;
    }

    public static void p(r4 r4Var, com.disney.wdpro.commons.n nVar) {
        r4Var.parkAppConfiguration = nVar;
    }

    public static void q(r4 r4Var, com.disney.wdpro.park.settings.u uVar) {
        r4Var.secretConfig = uVar;
    }
}
