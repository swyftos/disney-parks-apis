package com.disney.wdpro.support.video;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class z implements sk0.b<w> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<a0> videoPlayerDelegateProvider;

    public static void a(w wVar, yn.i iVar) {
        wVar.experienceRepository = iVar;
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
