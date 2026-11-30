package com.disney.wdpro.facilityui.fragments.parkhours;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements im0.b<k> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.parkhours.adapters.a> parkHoursAdapterProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(k kVar, y0 y0Var) {
        kVar.facilityConfig = y0Var;
    }

    public static void b(k kVar, com.disney.wdpro.commons.utils.l lVar) {
        kVar.glueTextUtil = lVar;
    }

    public static void c(k kVar, com.disney.wdpro.facilityui.fragments.parkhours.adapters.a aVar) {
        kVar.parkHoursAdapter = aVar;
    }

    public static void d(k kVar, x xVar) {
        kVar.time = xVar;
    }

    public static void e(k kVar, u1.c cVar) {
        kVar.viewModelFactory = cVar;
    }
}
