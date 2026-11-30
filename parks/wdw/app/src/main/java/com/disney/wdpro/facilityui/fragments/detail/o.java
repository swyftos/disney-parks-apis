package com.disney.wdpro.facilityui.fragments.detail;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements im0.b<n> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<n.c> expeditedAccessDataProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<gp.l> facilityDetailScreenConfigsWrapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.p> fdsFacilityAvailabilityCheckerProvider;
    private final jm0.j<n.e> forecastedWaitTimeDataProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(n nVar, n.c cVar) {
        nVar.expeditedAccessDataProvider = cVar;
    }

    public static void b(n nVar, y0 y0Var) {
        nVar.facilityConfig = y0Var;
    }

    public static void c(n nVar, gp.l lVar) {
        nVar.facilityDetailScreenConfigsWrapper = lVar;
    }

    public static void d(n nVar, com.disney.wdpro.facilityui.manager.p pVar) {
        nVar.facilityManager = pVar;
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
