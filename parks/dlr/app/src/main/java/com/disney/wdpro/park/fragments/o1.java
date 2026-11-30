package com.disney.wdpro.park.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o1 implements sk0.b<n1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(n1 n1Var, com.disney.wdpro.dash.couchbase.o oVar) {
        n1Var.parkLibLocalizationUtils = oVar;
    }
}
