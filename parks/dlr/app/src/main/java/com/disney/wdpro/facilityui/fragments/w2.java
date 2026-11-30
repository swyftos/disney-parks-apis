package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class w2 implements sk0.b<v2> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> infoWindowAdapterProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider2;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    public static void a(v2 v2Var, com.disney.wdpro.facilityui.fragments.maplist.adapters.l lVar) {
        v2Var.infoWindowAdapter = lVar;
    }

    public static void b(v2 v2Var, LiveConfigurations liveConfigurations) {
        v2Var.liveConfigurations = liveConfigurations;
    }

    public static void c(v2 v2Var, com.disney.wdpro.commons.monitor.l lVar) {
        v2Var.locationMonitor = lVar;
    }

    public static void d(v2 v2Var, androidx.lifecycle.u1.c cVar) {
        v2Var.viewModelFactory = cVar;
    }
}
