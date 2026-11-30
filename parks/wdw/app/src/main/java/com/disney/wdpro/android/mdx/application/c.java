package com.disney.wdpro.android.mdx.application;

import com.disney.wdpro.analytics.t;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.CleanCacheInteractor;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcher;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;
import oo.e0;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements im0.b<MdxApplication> {
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.park.util.b> anrWatcherProvider;
    private final jm0.j<com.disney.wdpro.park.a> appStartUpEntitiesProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.a> baseMapProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<q> campaignHelperProvider;
    private final jm0.j<CleanCacheInteractor> cleanCacheInteractorProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<ScheduledExecutorService> executorServiceProvider;
    private final jm0.j<oo.j> experienceRepositoryLazyProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<oo.n> facilityStatusRepositoryProvider;
    private final jm0.j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final jm0.j<bm.a> lifecycleObserverProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<MAForegroundDispatcher> maForegroundDispatcherProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final jm0.j<g> mdxSessionProvider;
    private final jm0.j<com.disney.wdpro.park.feature_flags.a> parkLibLaunchDarklyClientManagerProvider;
    private final jm0.j<u> parkLibSecretConfigProvider;
    private final jm0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final jm0.j<e0> schedulesRepositoryProvider;
    private final jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final jm0.j<dl.c> themeBridgeProvider;
    private final jm0.j<t> timeTrackerProvider;
    private final jm0.j<com.disney.wdpro.analytics.u> timerTrackerConfigProvider;
    private final jm0.j<b0> tripExploreNavBarOmnibusConfigProvider;
    private final jm0.j<androidx.work.c> workerConfigurationProvider;

    public static void a(MdxApplication mdxApplication, AuthenticationManager authenticationManager) {
        mdxApplication.authenticationManager = authenticationManager;
    }

    public static void b(MdxApplication mdxApplication, Provider<com.disney.wdpro.facilityui.maps.provider.a> provider) {
        mdxApplication.baseMapProviderProvider = provider;
    }

    public static void c(MdxApplication mdxApplication, StickyEventBus stickyEventBus) {
        mdxApplication.bus = stickyEventBus;
    }

    public static void d(MdxApplication mdxApplication, q qVar) {
        mdxApplication.campaignHelper = qVar;
    }

    public static void e(MdxApplication mdxApplication, CleanCacheInteractor cleanCacheInteractor) {
        mdxApplication.cleanCacheInteractor = cleanCacheInteractor;
    }

    public static void f(MdxApplication mdxApplication, oo.m mVar) {
        mdxApplication.facilityRepository = mVar;
    }

    public static void g(MdxApplication mdxApplication, oo.n nVar) {
        mdxApplication.facilityStatusRepository = nVar;
    }

    public static void h(MdxApplication mdxApplication, FlutterParkEngineManager flutterParkEngineManager) {
        mdxApplication.flutterEngineManager = flutterParkEngineManager;
    }

    public static void i(MdxApplication mdxApplication, MAForegroundDispatcher mAForegroundDispatcher) {
        mdxApplication.maForegroundDispatcher = mAForegroundDispatcher;
    }

    public static void j(MdxApplication mdxApplication, c5 c5Var) {
        mdxApplication.mdxSecretConfig = c5Var;
    }

    public static void k(MdxApplication mdxApplication, g gVar) {
        mdxApplication.mdxSession = gVar;
    }

    public static void l(MdxApplication mdxApplication, ProfileEnvironment profileEnvironment) {
        mdxApplication.profileEnvironment = profileEnvironment;
    }

    public static void m(MdxApplication mdxApplication, e0 e0Var) {
        mdxApplication.schedulesRepository = e0Var;
    }

    public static void n(MdxApplication mdxApplication, dl.c cVar) {
        mdxApplication.themeBridge = cVar;
    }

    public static void o(MdxApplication mdxApplication, b0 b0Var) {
        mdxApplication.tripExploreNavBarOmnibusConfig = b0Var;
    }
}
