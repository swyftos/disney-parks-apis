package com.disney.wdpro.park.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class o0 implements im0.b<n0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.h> healthCheckStateHelperProvider;
    private final jm0.j<oo.y> healthRepositoryProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(n0 n0Var, com.disney.wdpro.park.helpers.h hVar) {
        n0Var.healthCheckStateHelper = hVar;
    }

    public static void b(n0 n0Var, oo.y yVar) {
        n0Var.healthRepository = yVar;
    }
}
