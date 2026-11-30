package com.disney.wdpro.dlr;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.CleanCacheInteractor;
import com.disney.wdpro.park.settings.a0;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;
import yn.c0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e implements sk0.b<DLRApplication> {
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.park.util.b> anrWatcherProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<com.disney.wdpro.park.a> appStartUpEntitiesProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.a> baseMapProvider;
    private final tk0.j<CleanCacheInteractor> cleanCacheInteractorProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<ScheduledExecutorService> executorServiceProvider;
    private final tk0.j<yn.i> experienceRepositoryLazyProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final tk0.j<il.a> lifecycleObserverProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.park.feature_flags.a> parkLibLaunchDarklyClientManagerProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<c0> schedulesRepositoryProvider;
    private final tk0.j<StickyEventBus> stickyEventBusProvider;
    private final tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final tk0.j<cl.c> themeBridgeProvider;
    private final tk0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;
    private final tk0.j<com.disney.wdpro.analytics.u> timerTrackerConfigProvider;
    private final tk0.j<a0> tripExploreNavBarOmnibusConfigProvider;
    private final tk0.j<androidx.work.c> workerConfigurationProvider;

    public static void a(DLRApplication dLRApplication, sk0.a<com.disney.wdpro.park.analytics.i> aVar) {
        dLRApplication.appInstanceIdProvider = aVar;
    }

    public static void b(DLRApplication dLRApplication, com.disney.wdpro.httpclient.authentication.f fVar) {
        dLRApplication.authenticationManager = fVar;
    }

    public static void c(DLRApplication dLRApplication, Provider<com.disney.wdpro.facilityui.maps.provider.a> provider) {
        dLRApplication.baseMapProviderProvider = provider;
    }

    public static void d(DLRApplication dLRApplication, CleanCacheInteractor cleanCacheInteractor) {
        dLRApplication.cleanCacheInteractor = cleanCacheInteractor;
    }

    public static void e(DLRApplication dLRApplication, DLRSecretConfig dLRSecretConfig) {
        dLRApplication.dlrSecretConfig = dLRSecretConfig;
    }

    public static void f(DLRApplication dLRApplication, yn.l lVar) {
        dLRApplication.facilityRepository = lVar;
    }

    public static void g(DLRApplication dLRApplication, yn.m mVar) {
        dLRApplication.facilityStatusRepository = mVar;
    }

    public static void h(DLRApplication dLRApplication, FlutterParkEngineManager flutterParkEngineManager) {
        dLRApplication.flutterEngineManager = flutterParkEngineManager;
    }

    public static void i(DLRApplication dLRApplication, ProfileEnvironment profileEnvironment) {
        dLRApplication.profileEnvironment = profileEnvironment;
    }

    public static void j(DLRApplication dLRApplication, c0 c0Var) {
        dLRApplication.schedulesRepository = c0Var;
    }

    public static void k(DLRApplication dLRApplication, StickyEventBus stickyEventBus) {
        dLRApplication.stickyEventBus = stickyEventBus;
    }

    public static void l(DLRApplication dLRApplication, cl.c cVar) {
        dLRApplication.themeBridge = cVar;
    }

    public static void m(DLRApplication dLRApplication, a0 a0Var) {
        dLRApplication.tripExploreNavBarOmnibusConfig = a0Var;
    }
}
