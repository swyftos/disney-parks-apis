package com.disney.wdpro.facilityui.fragments.filters;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.o;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h implements sk0.b<g> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(g gVar, com.disney.wdpro.commons.utils.l lVar) {
        gVar.glueTextUtil = lVar;
    }

    public static void b(g gVar, u1.c cVar) {
        gVar.viewModelFactory = cVar;
    }
}
