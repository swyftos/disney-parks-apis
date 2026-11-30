package com.disney.wdpro.wayfindingui.ui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes30.dex */
public final class x implements im0.b<w> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationReferenceProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(w wVar, com.disney.wdpro.facilityui.manager.m mVar) {
        wVar.facilityTypeContainer = mVar;
    }

    public static void b(w wVar, com.disney.wdpro.commons.monitor.l lVar) {
        wVar.locationMonitor = lVar;
    }

    public static void c(w wVar, com.disney.wdpro.facilityui.maps.r rVar) {
        wVar.mapConfigurationReference = rVar;
    }
}
