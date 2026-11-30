package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class n3 implements im0.b<m3> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> mapListAdapterProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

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
