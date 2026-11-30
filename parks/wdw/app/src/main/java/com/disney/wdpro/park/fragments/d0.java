package com.disney.wdpro.park.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class d0 implements im0.b<c0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.x> configSourceProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<dl.c> themeBridgeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(c0 c0Var, com.disney.wdpro.support.bottombar.x xVar) {
        c0Var.configSource = xVar;
    }

    public static void b(c0 c0Var, dl.c cVar) {
        c0Var.themeBridge = cVar;
    }

    public static void c(c0 c0Var, androidx.lifecycle.u1.c cVar) {
        c0Var.viewModelFactory = cVar;
    }
}
