package com.disney.wdpro.android.mdx.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class h implements im0.b<g> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.business.my_plan.e> myPlansManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    public static void a(g gVar, com.disney.wdpro.facilityui.manager.k kVar) {
        gVar.facetCategoryConfig = kVar;
    }

    public static void b(g gVar, com.disney.wdpro.android.mdx.business.my_plan.e eVar) {
        gVar.myPlansManager = eVar;
    }

    public static void c(g gVar, com.disney.wdpro.commons.x xVar) {
        gVar.time = xVar;
    }
}
