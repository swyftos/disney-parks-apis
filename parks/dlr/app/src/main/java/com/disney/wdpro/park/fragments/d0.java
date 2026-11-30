package com.disney.wdpro.park.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d0 implements sk0.b<c0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.support.bottombar.x> configSourceProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<cl.c> themeBridgeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(c0 c0Var, com.disney.wdpro.support.bottombar.x xVar) {
        c0Var.configSource = xVar;
    }

    public static void b(c0 c0Var, cl.c cVar) {
        c0Var.themeBridge = cVar;
    }

    public static void c(c0 c0Var, androidx.lifecycle.u1.c cVar) {
        c0Var.viewModelFactory = cVar;
    }
}
