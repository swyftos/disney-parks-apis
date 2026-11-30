package com.disney.wdpro.wayfindingui.ui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class d implements im0.b<c> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final jm0.j<cp.b> mapPermissionFlowOrchestratorFactoryProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<u90.a> routeHandlerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.wayfindingui.manager.c> wayfindingUIManagerProvider;

    public static void a(c cVar, com.disney.wdpro.commons.utils.l lVar) {
        cVar.glueTextUtil = lVar;
    }

    public static void b(c cVar, com.disney.wdpro.facilityui.maps.r rVar) {
        cVar.mapConfiguration = rVar;
    }

    public static void c(c cVar, cp.b bVar) {
        cVar.mapPermissionFlowOrchestratorFactory = bVar;
    }

    public static void d(c cVar, u90.a aVar) {
        cVar.routeHandler = aVar;
    }

    public static void e(c cVar, com.disney.wdpro.wayfindingui.manager.c cVar2) {
        cVar.wayfindingUIManager = cVar2;
    }
}
