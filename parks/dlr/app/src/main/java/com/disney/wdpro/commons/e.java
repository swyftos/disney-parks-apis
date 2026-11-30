package com.disney.wdpro.commons;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements sk0.b<d> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    public static void a(d dVar, cm.a aVar) {
        dVar.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(d dVar, com.disney.wdpro.analytics.k kVar) {
        dVar.analyticsHelper = kVar;
    }

    public static void c(d dVar, dagger.android.f<Object> fVar) {
        dVar.androidInjector = fVar;
    }

    public static void d(d dVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        dVar.authenticationManager = fVar;
    }

    public static void e(d dVar, StickyEventBus stickyEventBus) {
        dVar.bus = stickyEventBus;
    }

    public static void f(d dVar, com.disney.wdpro.analytics.o oVar) {
        dVar.crashHelper = oVar;
    }

    public static void g(d dVar, com.disney.wdpro.aligator.c.b bVar) {
        dVar.navigationListener = bVar;
    }

    public static void h(d dVar, Optional<km.b> optional) {
        dVar.screenReporter = optional;
    }

    public static void i(d dVar, km.c cVar) {
        dVar.screenReporterLifecycleObserver = cVar;
    }

    public static void j(d dVar, com.disney.wdpro.commons.settings.f fVar) {
        dVar.secretConfig = fVar;
    }
}
