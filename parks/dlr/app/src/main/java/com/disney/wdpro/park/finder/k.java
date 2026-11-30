package com.disney.wdpro.park.finder;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.n;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.support.bottombar.x;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements sk0.b<j> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<x> configSourceProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<n> featureMenuFragmentProvider;
    private final tk0.j<com.disney.wdpro.park.settings.o> homeFragmentProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<Optional<b0>> optionalTripExploreTripsFragmentProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.park.settings.x> searchConfigProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(j jVar, x xVar) {
        jVar.configSource = xVar;
    }

    public static void b(j jVar, n nVar) {
        jVar.featureMenuFragmentProvider = nVar;
    }

    public static void c(j jVar, com.disney.wdpro.park.settings.o oVar) {
        jVar.homeFragmentProvider = oVar;
    }

    public static void d(j jVar, i0 i0Var) {
        jVar.navigationBarStrategy = i0Var;
    }

    public static void e(j jVar, Optional<b0> optional) {
        jVar.optionalTripExploreTripsFragmentProvider = optional;
    }

    public static void f(j jVar, com.disney.wdpro.park.settings.x xVar) {
        jVar.searchConfig = xVar;
    }

    public static void g(j jVar, u1.c cVar) {
        jVar.viewModelFactory = cVar;
    }
}
