package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements im0.b<o> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.adapters.e> finderListAdapterProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<List<gp.a0>> parkHoursProvider;
    private final jm0.j<List<gp.b0>> propertiesProvider;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.facilityui.search.h> searchScreenAnalyticsProvider;
    private final jm0.j<List<gp.a0>> themeParksProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(o oVar, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        oVar.facilityDetailNavigationProvider = dVar;
    }

    public static void b(o oVar, com.disney.wdpro.facilityui.business.u uVar) {
        oVar.facilityLocationRule = uVar;
    }

    public static void c(o oVar, com.disney.wdpro.facilityui.manager.p pVar) {
        oVar.facilityManager = pVar;
    }

    public static void d(o oVar, com.disney.wdpro.facilityui.manager.m mVar) {
        oVar.facilityTypeContainer = mVar;
    }

    public static void e(o oVar, com.disney.wdpro.facilityui.adapters.e eVar) {
        oVar.finderListAdapter = eVar;
    }

    public static void f(o oVar, com.disney.wdpro.commons.utils.l lVar) {
        oVar.glueTextUtil = lVar;
    }

    public static void g(o oVar, List<gp.a0> list) {
        oVar.parkHours = list;
    }

    public static void h(o oVar, List<gp.b0> list) {
        oVar.properties = list;
    }

    public static void i(o oVar, oo.e0 e0Var) {
        oVar.schedulesRepository = e0Var;
    }

    public static void j(o oVar, com.disney.wdpro.facilityui.search.h hVar) {
        oVar.searchScreenAnalytics = hVar;
    }

    public static void k(o oVar, List<gp.a0> list) {
        oVar.themeParks = list;
    }

    public static void l(o oVar, androidx.lifecycle.u1.c cVar) {
        oVar.viewModelFactory = cVar;
    }
}
