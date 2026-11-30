package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o1 implements sk0.b<m1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<y0> facilityConfigProvider2;
    private final tk0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<List<ro.z>> parkHoursProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;

    public static void a(m1 m1Var, com.disney.wdpro.facilityui.manager.i iVar) {
        m1Var.facetCategoryConfig = iVar;
    }

    public static void b(m1 m1Var, y0 y0Var) {
        m1Var.facilityConfig = y0Var;
    }

    public static void c(m1 m1Var, com.disney.wdpro.facilityui.business.u uVar) {
        m1Var.facilityLocationRule = uVar;
    }

    public static void d(m1 m1Var, com.disney.wdpro.facilityui.business.v vVar) {
        m1Var.facilityStatusRule = vVar;
    }

    public static void e(m1 m1Var, com.disney.wdpro.commons.utils.l lVar) {
        m1Var.glueTextUtil = lVar;
    }

    public static void f(m1 m1Var, LiveConfigurations liveConfigurations) {
        m1Var.liveConfigurations = liveConfigurations;
    }

    public static void g(m1 m1Var, List<ro.z> list) {
        m1Var.parkHours = list;
    }

    public static void h(m1 m1Var, yn.c0 c0Var) {
        m1Var.schedulesRepository = c0Var;
    }

    public static void i(m1 m1Var, com.disney.wdpro.facilityui.maps.provider.m mVar) {
        m1Var.travelTimeProvider = mVar;
    }
}
