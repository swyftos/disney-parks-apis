package com.disney.wdpro.park.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m0 implements sk0.b<l0> {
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

    public static void a(l0 l0Var, com.disney.wdpro.park.helpers.h hVar) {
        l0Var.healthCheckStateHelper = hVar;
    }

    public static void b(l0 l0Var, yn.x xVar) {
        l0Var.healthRepository = xVar;
    }
}
