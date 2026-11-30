package com.disney.wdpro.commons;

import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements bl0.b<d> {
    public static void a(d dVar, ko.a aVar) {
        dVar.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(d dVar, qm.j jVar) {
        dVar.analyticsHelper = jVar;
    }

    public static void c(d dVar, cl0.f<Object> fVar) {
        dVar.androidInjector = fVar;
    }

    public static void d(d dVar, AuthenticationManager authenticationManager) {
        dVar.authenticationManager = authenticationManager;
    }

    public static void e(d dVar, StickyEventBus stickyEventBus) {
        dVar.bus = stickyEventBus;
    }

    public static void f(d dVar, qm.n nVar) {
        dVar.crashHelper = nVar;
    }

    public static void g(d dVar, com.disney.wdpro.aligator.c.b bVar) {
        dVar.navigationListener = bVar;
    }

    public static void h(d dVar, Optional<zo.b> optional) {
        dVar.screenReporter = optional;
    }

    public static void i(d dVar, zo.c cVar) {
        dVar.screenReporterLifecycleObserver = cVar;
    }

    public static void j(d dVar, SecretConfig secretConfig) {
        dVar.secretConfig = secretConfig;
    }
}
