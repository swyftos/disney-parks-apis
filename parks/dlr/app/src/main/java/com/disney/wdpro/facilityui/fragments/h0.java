package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h0 implements sk0.b<g0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<y0> facilityConfigProvider2;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider2;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(g0 g0Var, y0 y0Var) {
        g0Var.facilityConfig = y0Var;
    }

    public static void b(g0 g0Var, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        g0Var.facilityDetailNavigationProvider = dVar;
    }

    public static void c(g0 g0Var, com.disney.wdpro.facilityui.business.u uVar) {
        g0Var.facilityLocationRule = uVar;
    }

    public static void d(g0 g0Var, com.disney.wdpro.facilityui.business.v vVar) {
        g0Var.facilityStatusRule = vVar;
    }

    public static void e(g0 g0Var, com.disney.wdpro.commons.utils.l lVar) {
        g0Var.glueTextUtil = lVar;
    }

    public static void f(g0 g0Var, LiveConfigurations liveConfigurations) {
        g0Var.liveConfigurations = liveConfigurations;
    }

    public static void g(g0 g0Var, com.disney.wdpro.commons.monitor.l lVar) {
        g0Var.locationMonitor = lVar;
    }

    public static void h(g0 g0Var, androidx.lifecycle.u1.c cVar) {
        g0Var.viewModelFactory = cVar;
    }
}
