package com.disney.wdpro.park.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes22.dex */
public final class e2 implements im0.b<d2> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final jm0.j<com.disney.wdpro.park.morescreen.adapters.b> moreAdapterProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    @Named("ioDispatcher")
    public static void a(d2 d2Var, kotlinx.coroutines.l0 l0Var) {
        d2Var.ioDispatcher = l0Var;
    }

    public static void b(d2 d2Var, com.disney.wdpro.park.morescreen.adapters.b bVar) {
        d2Var.moreAdapter = bVar;
    }

    public static void c(d2 d2Var, com.disney.wdpro.commons.n nVar) {
        d2Var.parkAppConfiguration = nVar;
    }

    public static void d(d2 d2Var, androidx.lifecycle.u1.c cVar) {
        d2Var.viewModelFactory = cVar;
    }
}
