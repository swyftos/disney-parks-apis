package com.disney.wdpro.park.fragments;

import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class s4 implements bl0.b<r4> {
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

    @Named("DashboardProvider")
    public static void e(r4 r4Var, m10.i iVar) {
        r4Var.dashboardProvider = iVar;
    }

    public static void f(r4 r4Var, y20.f fVar) {
        r4Var.dashboardSecretSettings = fVar;
    }

    public static void g(r4 r4Var, ep.m mVar) {
        r4Var.dbManager = mVar;
    }

    public static void h(r4 r4Var, lp.a aVar) {
        r4Var.disneySqlite = aVar;
    }

    public static void i(r4 r4Var, e20.d dVar) {
        r4Var.eventWatcherHelper = dVar;
    }

    public static void j(r4 r4Var, FakeLocationManager fakeLocationManager) {
        r4Var.fakeLocationManager = fakeLocationManager;
    }

    public static void k(r4 r4Var, b20.b bVar) {
        r4Var.finderConfiguration = bVar;
    }

    public static void l(r4 r4Var, com.disney.wdpro.facilityui.maps.r rVar) {
        r4Var.mapConfiguration = rVar;
    }

    public static void m(r4 r4Var, o80.b bVar) {
        r4Var.mapFeatureToggle = bVar;
    }

    public static void n(r4 r4Var, Optional<ep.p> optional) {
        r4Var.mapUtils = optional;
    }

    public static void o(r4 r4Var, x20.l lVar) {
        r4Var.oneTrustTokenApi = lVar;
    }

    public static void p(r4 r4Var, com.disney.wdpro.commons.n nVar) {
        r4Var.parkAppConfiguration = nVar;
    }

    public static void q(r4 r4Var, y20.u uVar) {
        r4Var.secretConfig = uVar;
    }
}
