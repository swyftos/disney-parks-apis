package com.disney.wdpro.park.finder;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.c0;
import com.disney.wdpro.park.settings.n;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.support.bottombar.x;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements im0.b<j> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<x> configSourceProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<n> featureMenuFragmentProvider;
    private final jm0.j<com.disney.wdpro.park.settings.o> homeFragmentProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<Optional<c0>> optionalTripExploreTripsFragmentProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.park.settings.x> searchConfigProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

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

    public static void e(j jVar, Optional<c0> optional) {
        jVar.optionalTripExploreTripsFragmentProvider = optional;
    }

    public static void f(j jVar, com.disney.wdpro.park.settings.x xVar) {
        jVar.searchConfig = xVar;
    }

    public static void g(j jVar, u1.c cVar) {
        jVar.viewModelFactory = cVar;
    }
}
