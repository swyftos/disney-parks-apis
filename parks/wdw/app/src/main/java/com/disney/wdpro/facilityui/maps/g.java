package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements im0.b<f> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final jm0.j<cp.b> mapPermissionLifecycleObserverFactoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(f fVar, cp.b bVar) {
        fVar.mapPermissionLifecycleObserverFactory = bVar;
    }

    @Named(com.disney.wdpro.facilityui.d.GENERIC_DISNEY_MAP_PROVIDER_DELEGATE)
    public static void b(f fVar, com.disney.wdpro.facilityui.maps.provider.i iVar) {
        fVar.mapProviderDelegate = iVar;
    }
}
