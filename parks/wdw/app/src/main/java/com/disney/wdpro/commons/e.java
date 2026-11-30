package com.disney.wdpro.commons;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements im0.b<d> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    public static void a(d dVar, vm.a aVar) {
        dVar.adobeNotificationTrackingHelper = aVar;
    }

    public static void b(d dVar, com.disney.wdpro.analytics.k kVar) {
        dVar.analyticsHelper = kVar;
    }

    public static void c(d dVar, dagger.android.f<Object> fVar) {
        dVar.androidInjector = fVar;
    }

    public static void d(d dVar, AuthenticationManager authenticationManager) {
        dVar.authenticationManager = authenticationManager;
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

    public static void h(d dVar, Optional<dn.b> optional) {
        dVar.screenReporter = optional;
    }

    public static void i(d dVar, dn.c cVar) {
        dVar.screenReporterLifecycleObserver = cVar;
    }

    public static void j(d dVar, com.disney.wdpro.commons.settings.f fVar) {
        dVar.secretConfig = fVar;
    }
}
