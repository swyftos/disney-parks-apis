package com.disney.wdpro.wayfindingui.ui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class e0 implements im0.b<d0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.u> facilityLocationRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityUIManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<com.disney.wdpro.wayfindingui.manager.c> wayfindingUIManagerProvider;

    public static void a(d0 d0Var, com.disney.wdpro.facilityui.business.u uVar) {
        d0Var.facilityLocationRule = uVar;
    }

    public static void b(d0 d0Var, com.disney.wdpro.facilityui.business.v vVar) {
        d0Var.facilityStatusRule = vVar;
    }

    public static void c(d0 d0Var, com.disney.wdpro.facilityui.manager.m mVar) {
        d0Var.facilityTypeContainer = mVar;
    }

    public static void d(d0 d0Var, com.disney.wdpro.facilityui.manager.p pVar) {
        d0Var.facilityUIManager = pVar;
    }

    public static void e(d0 d0Var, com.disney.wdpro.commons.utils.l lVar) {
        d0Var.glueTextUtil = lVar;
    }

    public static void f(d0 d0Var, com.disney.wdpro.commons.x xVar) {
        d0Var.time = xVar;
    }

    public static void g(d0 d0Var, com.disney.wdpro.wayfindingui.manager.c cVar) {
        d0Var.wayfindingUIManager = cVar;
    }
}
