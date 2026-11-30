package com.disney.wdpro.facilityui.fragments.parkhours;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import yn.c0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class u implements sk0.b<t> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<c0> schedulesRepositoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.parkhours.adapters.b> todayAdapterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(t tVar, y0 y0Var) {
        tVar.facilityConfig = y0Var;
    }

    public static void b(t tVar, com.disney.wdpro.facilityui.manager.n nVar) {
        tVar.facilityManager = nVar;
    }

    public static void c(t tVar, com.disney.wdpro.commons.utils.l lVar) {
        tVar.glueTextUtil = lVar;
    }

    public static void d(t tVar, c0 c0Var) {
        tVar.schedulesRepository = c0Var;
    }

    public static void e(t tVar, x xVar) {
        tVar.time = xVar;
    }

    public static void f(t tVar, com.disney.wdpro.facilityui.fragments.parkhours.adapters.b bVar) {
        tVar.todayAdapter = bVar;
    }

    public static void g(t tVar, u1.c cVar) {
        tVar.viewModelFactory = cVar;
    }
}
