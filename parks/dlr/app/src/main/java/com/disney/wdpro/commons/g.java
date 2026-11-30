package com.disney.wdpro.commons;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements sk0.b<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    public static void a(f fVar, com.disney.wdpro.analytics.k kVar) {
        fVar.analyticsHelper = kVar;
    }

    public static void b(f fVar, dagger.android.f<Object> fVar2) {
        fVar.androidInjector = fVar2;
    }

    public static void c(f fVar, com.disney.wdpro.httpclient.authentication.f fVar2) {
        fVar.authenticationManager = fVar2;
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

    public static void g(f fVar, Optional<km.b> optional) {
        fVar.screenReporter = optional;
    }

    public static void h(f fVar, km.c cVar) {
        fVar.screenReporterLifecycleObserver = cVar;
    }
}
