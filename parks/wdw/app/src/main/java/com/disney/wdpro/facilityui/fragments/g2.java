package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 implements im0.b<f2> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<Map<String, Class<?>>> headerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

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
