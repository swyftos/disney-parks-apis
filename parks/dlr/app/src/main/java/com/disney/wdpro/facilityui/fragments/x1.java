package com.disney.wdpro.facilityui.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class x1 implements sk0.b<w1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.facilityui.util.x> glyphValidatorProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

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
