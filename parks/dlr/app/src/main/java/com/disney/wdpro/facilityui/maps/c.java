package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class c implements sk0.b<b> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final tk0.j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.i> mapProviderDelegateProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    public static void a(b bVar, no.b bVar2) {
        bVar.mapPermissionLifecycleObserverFactory = bVar2;
    }

    @Named(com.disney.wdpro.facilityui.d.LEGACY_DISNEY_MAP_PROVIDER_DELEGATE)
    public static void b(b bVar, com.disney.wdpro.facilityui.maps.provider.i iVar) {
        bVar.mapProviderDelegate = iVar;
    }
}
