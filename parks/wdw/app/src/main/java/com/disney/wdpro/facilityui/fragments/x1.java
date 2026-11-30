package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 implements im0.b<w1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.x> glyphValidatorProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(w1 w1Var, com.disney.wdpro.commons.utils.l lVar) {
        w1Var.glueTextUtil = lVar;
    }

    public static void b(w1 w1Var, com.disney.wdpro.facilityui.util.x xVar) {
        w1Var.glyphValidator = xVar;
    }

    public static void c(w1 w1Var, androidx.lifecycle.u1.c cVar) {
        w1Var.viewModelFactory = cVar;
    }
}
