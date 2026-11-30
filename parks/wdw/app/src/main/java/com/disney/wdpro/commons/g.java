package com.disney.wdpro.commons;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class g implements im0.b<f> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(f fVar, com.disney.wdpro.analytics.k kVar) {
        fVar.analyticsHelper = kVar;
    }

    public static void b(f fVar, dagger.android.f<Object> fVar2) {
        fVar.androidInjector = fVar2;
    }

    public static void c(f fVar, AuthenticationManager authenticationManager) {
        fVar.authenticationManager = authenticationManager;
    }

    public static void d(f fVar, StickyEventBus stickyEventBus) {
        fVar.bus = stickyEventBus;
    }

    public static void e(f fVar, com.disney.wdpro.analytics.o oVar) {
        fVar.crashHelper = oVar;
    }

    public static void f(f fVar, com.disney.wdpro.aligator.c.b bVar) {
        fVar.navigationListener = bVar;
    }

    public static void g(f fVar, Optional<dn.b> optional) {
        fVar.screenReporter = optional;
    }

    public static void h(f fVar, dn.c cVar) {
        fVar.screenReporterLifecycleObserver = cVar;
    }
}
