package com.disney.wdpro.facilityui.fragments.detail;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o implements sk0.b<n> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<n.c> expeditedAccessDataProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<ro.l> facilityDetailScreenConfigsWrapperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.util.p> fdsFacilityAvailabilityCheckerProvider;
    private final tk0.j<n.e> forecastedWaitTimeDataProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(n nVar, n.c cVar) {
        nVar.expeditedAccessDataProvider = cVar;
    }

    public static void b(n nVar, y0 y0Var) {
        nVar.facilityConfig = y0Var;
    }

    public static void c(n nVar, ro.l lVar) {
        nVar.facilityDetailScreenConfigsWrapper = lVar;
    }

    public static void d(n nVar, com.disney.wdpro.facilityui.manager.n nVar2) {
        nVar.facilityManager = nVar2;
    }

    public static void e(n nVar, com.disney.wdpro.facilityui.util.p pVar) {
        nVar.fdsFacilityAvailabilityChecker = pVar;
    }

    public static void f(n nVar, n.e eVar) {
        nVar.forecastedWaitTimeDataProvider = eVar;
    }

    public static void g(n nVar, com.disney.wdpro.commons.utils.l lVar) {
        nVar.glueTextUtil = lVar;
    }

    public static void h(n nVar, x xVar) {
        nVar.time = xVar;
    }
}
