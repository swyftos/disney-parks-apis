package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class p3 implements im0.b<o3> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.adapters.nextbus.g> nextBusAdapterProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.c0> nextBusAnalyticsProvider;
    private final jm0.j<com.disney.wdpro.facilityui.presenters.c> presenterProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<List<gp.w>> typesProvider;

    public static void a(o3 o3Var, com.disney.wdpro.commons.utils.l lVar) {
        o3Var.glueTextUtil = lVar;
    }

    public static void b(o3 o3Var, com.disney.wdpro.facilityui.adapters.nextbus.g gVar) {
        o3Var.nextBusAdapter = gVar;
    }

    public static void c(o3 o3Var, com.disney.wdpro.facilityui.util.c0 c0Var) {
        o3Var.nextBusAnalytics = c0Var;
    }

    public static void d(o3 o3Var, com.disney.wdpro.facilityui.presenters.c cVar) {
        o3Var.presenter = cVar;
    }

    public static void e(o3 o3Var, List<gp.w> list) {
        o3Var.types = list;
    }
}
