package com.disney.wdpro.wayfindingui.ui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class v implements im0.b<u> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<com.disney.wdpro.wayfindingui.manager.c> wayfindingUIManagerProvider;

    public static void a(u uVar, com.disney.wdpro.commons.utils.a aVar) {
        uVar.appVersionUtils = aVar;
    }

    public static void b(u uVar, com.disney.wdpro.commons.utils.l lVar) {
        uVar.glueTextUtil = lVar;
    }

    public static void c(u uVar, LiveConfigurations liveConfigurations) {
        uVar.liveConfigurations = liveConfigurations;
    }

    public static void d(u uVar, com.disney.wdpro.commons.x xVar) {
        uVar.time = xVar;
    }

    public static void e(u uVar, com.disney.wdpro.wayfindingui.manager.c cVar) {
        uVar.wayfindingUIManager = cVar;
    }
}
