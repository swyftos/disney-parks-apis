package com.disney.wdpro.facilityui.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g2 implements sk0.b<f2> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<Map<String, Class<?>>> headerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(f2 f2Var, com.disney.wdpro.commons.utils.l lVar) {
        f2Var.glueTextUtil = lVar;
    }

    public static void b(f2 f2Var, Map<String, Class<?>> map) {
        f2Var.headerProvider = map;
    }

    public static void c(f2 f2Var, androidx.lifecycle.u1.c cVar) {
        f2Var.viewModelFactory = cVar;
    }
}
