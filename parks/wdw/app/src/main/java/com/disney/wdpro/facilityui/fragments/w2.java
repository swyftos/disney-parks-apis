package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class w2 implements im0.b<v2> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.maplist.adapters.l> infoWindowAdapterProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider2;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final jm0.j<cp.b> mapPermissionLifecycleObserverFactoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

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
