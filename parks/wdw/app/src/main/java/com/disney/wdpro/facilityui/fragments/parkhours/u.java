package com.disney.wdpro.facilityui.fragments.parkhours;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import oo.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements im0.b<t> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<e0> schedulesRepositoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.parkhours.adapters.b> todayAdapterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(t tVar, y0 y0Var) {
        tVar.facilityConfig = y0Var;
    }

    public static void b(t tVar, com.disney.wdpro.facilityui.manager.p pVar) {
        tVar.facilityManager = pVar;
    }

    public static void c(t tVar, com.disney.wdpro.commons.utils.l lVar) {
        tVar.glueTextUtil = lVar;
    }

    public static void d(t tVar, e0 e0Var) {
        tVar.schedulesRepository = e0Var;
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
