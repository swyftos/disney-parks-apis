package com.disney.wdpro.support.video;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes12.dex */
public final class z implements im0.b<w> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<a0> videoPlayerDelegateProvider;

    public static void a(w wVar, oo.j jVar) {
        wVar.experienceRepository = jVar;
    }

    public static void b(w wVar, com.disney.wdpro.commons.utils.l lVar) {
        wVar.glueTextUtil = lVar;
    }

    public static void c(w wVar, com.disney.wdpro.commons.monitor.v vVar) {
        wVar.reachabilityMonitor = vVar;
    }

    public static void d(w wVar, a0 a0Var) {
        wVar.videoPlayerDelegate = a0Var;
    }
}
