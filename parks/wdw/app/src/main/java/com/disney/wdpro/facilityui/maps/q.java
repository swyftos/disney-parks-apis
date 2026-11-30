package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements im0.b<p> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(p pVar, y0 y0Var) {
        pVar.facilityConfig = y0Var;
    }

    @Named("launcherRegistration")
    public static void b(p pVar, k80.g gVar) {
        pVar.launcherRegistration = gVar;
    }

    public static void c(p pVar, com.disney.wdpro.commons.monitor.l lVar) {
        pVar.locationMonitor = lVar;
    }

    @Named("locationSettingsDefault")
    public static void d(p pVar, com.disney.wdpro.support.permissions.m mVar) {
        pVar.locationSettings = mVar;
    }

    public static void e(p pVar, a0 a0Var) {
        pVar.permissionsUtil = a0Var;
    }
}
