package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.LiveConfigurations;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p0 implements sk0.b<o0> {
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.b> anrWatcherProvider;
    private final tk0.j<a> appStartUpEntitiesProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<ScheduledExecutorService> executorServiceProvider;
    private final tk0.j<yn.i> experienceRepositoryLazyProvider;
    private final tk0.j<il.a> lifecycleObserverProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.park.feature_flags.a> parkLibLaunchDarklyClientManagerProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;
    private final tk0.j<com.disney.wdpro.analytics.u> timerTrackerConfigProvider;
    private final tk0.j<androidx.work.c> workerConfigurationProvider;

    public static void a(o0 o0Var, com.disney.wdpro.dash.couchbase.b bVar) {
        o0Var.anrWatcher = bVar;
    }

    public static void b(o0 o0Var, a aVar) {
        o0Var.appStartUpEntities = aVar;
    }

    public static void c(o0 o0Var, com.disney.wdpro.commons.utils.a aVar) {
        o0Var.appVersionUtils = aVar;
    }

    public static void d(o0 o0Var, sk0.a<com.disney.wdpro.analytics.o> aVar) {
        o0Var.crashHelper = aVar;
    }

    public static void e(o0 o0Var, sk0.a<com.disney.wdpro.dash.couchbase.m> aVar) {
        o0Var.dbManager = aVar;
    }

    public static void f(o0 o0Var, ScheduledExecutorService scheduledExecutorService) {
        o0Var.executorService = scheduledExecutorService;
    }

    public static void g(o0 o0Var, sk0.a<yn.i> aVar) {
        o0Var.experienceRepositoryLazy = aVar;
    }

    public static void h(o0 o0Var, il.a aVar) {
        o0Var.lifecycleObserver = aVar;
    }

    public static void i(o0 o0Var, sk0.a<LiveConfigurations> aVar) {
        o0Var.liveConfigurations = aVar;
    }

    public static void j(o0 o0Var, sk0.a<com.disney.wdpro.park.feature_flags.a> aVar) {
        o0Var.parkLibLaunchDarklyClientManager = aVar;
    }

    public static void k(o0 o0Var, com.disney.wdpro.park.settings.u uVar) {
        o0Var.parkLibSecretConfig = uVar;
    }

    public static void l(o0 o0Var, com.disney.wdpro.ref_unify_messaging.manager.a aVar) {
        o0Var.subscriptionListsManager = aVar;
    }

    public static void m(o0 o0Var, sk0.a<com.disney.wdpro.analytics.t> aVar) {
        o0Var.timeTracker = aVar;
    }

    public static void n(o0 o0Var, sk0.a<com.disney.wdpro.analytics.u> aVar) {
        o0Var.timerTrackerConfig = aVar;
    }

    public static void o(o0 o0Var, androidx.work.c cVar) {
        o0Var.workerConfiguration = cVar;
    }
}
