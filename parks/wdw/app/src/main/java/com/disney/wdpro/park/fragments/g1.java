package com.disney.wdpro.park.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class g1 implements im0.b<e1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(e1 e1Var, com.disney.wdpro.park.braze.c cVar) {
        e1Var.brazeHelper = cVar;
    }

    public static void b(e1 e1Var, LiveConfigurations liveConfigurations) {
        e1Var.liveConfigurations = liveConfigurations;
    }
}
