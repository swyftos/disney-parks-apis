package com.disney.wdpro.commons;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements bl0.b<f> {
    public static void a(f fVar, qm.j jVar) {
        fVar.analyticsHelper = jVar;
    }

    public static void b(f fVar, cl0.f<Object> fVar2) {
        fVar.androidInjector = fVar2;
    }

    public static void c(f fVar, AuthenticationManager authenticationManager) {
        fVar.authenticationManager = authenticationManager;
    }

    public static void d(f fVar, StickyEventBus stickyEventBus) {
        fVar.bus = stickyEventBus;
    }

    public static void e(f fVar, qm.n nVar) {
        fVar.crashHelper = nVar;
    }

    public static void f(f fVar, com.disney.wdpro.aligator.c.b bVar) {
        fVar.navigationListener = bVar;
    }

    public static void g(f fVar, Optional<zo.b> optional) {
        fVar.screenReporter = optional;
    }

    public static void h(f fVar, zo.c cVar) {
        fVar.screenReporterLifecycleObserver = cVar;
    }
}
