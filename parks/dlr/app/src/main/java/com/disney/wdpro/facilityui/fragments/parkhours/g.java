package com.disney.wdpro.facilityui.fragments.parkhours;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g implements sk0.b<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(f fVar, y0 y0Var) {
        fVar.facilityConfig = y0Var;
    }

    public static void b(f fVar, com.disney.wdpro.commons.utils.l lVar) {
        fVar.glueTextUtil = lVar;
    }

    public static void c(f fVar, LiveConfigurations liveConfigurations) {
        fVar.liveConfigurations = liveConfigurations;
    }

    public static void d(f fVar, x xVar) {
        fVar.time = xVar;
    }

    public static void e(f fVar, u1.c cVar) {
        fVar.viewModelFactory = cVar;
    }
}
