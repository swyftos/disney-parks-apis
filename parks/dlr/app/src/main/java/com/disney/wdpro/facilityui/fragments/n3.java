package com.disney.wdpro.facilityui.fragments;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class n3 implements sk0.b<m3> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> mapListAdapterProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(m3 m3Var, com.disney.wdpro.commons.utils.l lVar) {
        m3Var.glueTextUtil = lVar;
    }

    public static void b(m3 m3Var, com.disney.wdpro.facilityui.fragments.maplist.adapters.l lVar) {
        m3Var.mapListAdapter = lVar;
    }

    public static void c(m3 m3Var, androidx.lifecycle.u1.c cVar) {
        m3Var.viewModelFactory = cVar;
    }
}
