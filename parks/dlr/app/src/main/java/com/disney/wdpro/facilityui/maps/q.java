package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q implements sk0.b<p> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    public static void a(p pVar, y0 y0Var) {
        pVar.facilityConfig = y0Var;
    }

    @Named("launcherRegistration")
    public static void b(p pVar, k70.g gVar) {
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
