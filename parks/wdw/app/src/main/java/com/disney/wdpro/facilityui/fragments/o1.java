package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 implements im0.b<m1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<y0> facilityConfigProvider2;
    private final jm0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final jm0.j<cp.b> mapPermissionLifecycleObserverFactoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<List<gp.a0>> parkHoursProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;

    public static void a(m1 m1Var, com.disney.wdpro.facilityui.manager.k kVar) {
        m1Var.facetCategoryConfig = kVar;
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

    public static void g(m1 m1Var, List<gp.a0> list) {
        m1Var.parkHours = list;
    }

    public static void h(m1 m1Var, oo.e0 e0Var) {
        m1Var.schedulesRepository = e0Var;
    }

    public static void i(m1 m1Var, com.disney.wdpro.facilityui.maps.provider.m mVar) {
        m1Var.travelTimeProvider = mVar;
    }
}
