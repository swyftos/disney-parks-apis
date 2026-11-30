package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class w0 implements sk0.b<v0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider2;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<y0> facilityConfigProvider2;
    private final tk0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityUIManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(v0 v0Var, com.disney.wdpro.analytics.o oVar) {
        v0Var.crashHelper = oVar;
    }

    public static void b(v0 v0Var, y0 y0Var) {
        v0Var.facilityConfig = y0Var;
    }

    public static void c(v0 v0Var, com.disney.wdpro.facilityui.business.u uVar) {
        v0Var.facilityLocationRule = uVar;
    }

    public static void d(v0 v0Var, com.disney.wdpro.facilityui.business.v vVar) {
        v0Var.facilityStatusRule = vVar;
    }

    public static void e(v0 v0Var, com.disney.wdpro.facilityui.manager.n nVar) {
        v0Var.facilityUIManager = nVar;
    }

    public static void f(v0 v0Var, com.disney.wdpro.commons.utils.l lVar) {
        v0Var.glueTextUtil = lVar;
    }

    public static void g(v0 v0Var, LiveConfigurations liveConfigurations) {
        v0Var.liveConfigurations = liveConfigurations;
    }

    public static void h(v0 v0Var, androidx.lifecycle.u1.c cVar) {
        v0Var.viewModelFactory = cVar;
    }
}
