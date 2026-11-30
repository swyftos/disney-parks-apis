package com.disney.wdpro.park.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r0 implements sk0.b<q0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.h> healthCheckStateHelperProvider;
    private final tk0.j<yn.x> healthRepositoryProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    public static void a(q0 q0Var, com.disney.wdpro.park.helpers.h hVar) {
        q0Var.healthCheckStateHelper = hVar;
    }

    public static void b(q0 q0Var, yn.x xVar) {
        q0Var.healthRepository = xVar;
    }
}
