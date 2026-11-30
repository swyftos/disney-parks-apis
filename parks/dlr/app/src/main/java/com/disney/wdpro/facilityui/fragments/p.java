package com.disney.wdpro.facilityui.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p implements sk0.b<o> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.adapters.e> finderListAdapterProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<List<ro.z>> parkHoursProvider;
    private final tk0.j<List<ro.a0>> propertiesProvider;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.facilityui.search.h> searchScreenAnalyticsProvider;
    private final tk0.j<List<ro.z>> themeParksProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(o oVar, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        oVar.facilityDetailNavigationProvider = dVar;
    }

    public static void b(o oVar, com.disney.wdpro.facilityui.business.u uVar) {
        oVar.facilityLocationRule = uVar;
    }

    public static void c(o oVar, com.disney.wdpro.facilityui.manager.n nVar) {
        oVar.facilityManager = nVar;
    }

    public static void d(o oVar, com.disney.wdpro.facilityui.manager.k kVar) {
        oVar.facilityTypeContainer = kVar;
    }

    public static void e(o oVar, com.disney.wdpro.facilityui.adapters.e eVar) {
        oVar.finderListAdapter = eVar;
    }

    public static void f(o oVar, com.disney.wdpro.commons.utils.l lVar) {
        oVar.glueTextUtil = lVar;
    }

    public static void g(o oVar, List<ro.z> list) {
        oVar.parkHours = list;
    }

    public static void h(o oVar, List<ro.a0> list) {
        oVar.properties = list;
    }

    public static void i(o oVar, yn.c0 c0Var) {
        oVar.schedulesRepository = c0Var;
    }

    public static void j(o oVar, com.disney.wdpro.facilityui.search.h hVar) {
        oVar.searchScreenAnalytics = hVar;
    }

    public static void k(o oVar, List<ro.z> list) {
        oVar.themeParks = list;
    }

    public static void l(o oVar, androidx.lifecycle.u1.c cVar) {
        oVar.viewModelFactory = cVar;
    }
}
