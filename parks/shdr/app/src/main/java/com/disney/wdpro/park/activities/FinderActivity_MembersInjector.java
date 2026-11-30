package com.disney.wdpro.park.activities;

import com.disney.shdr.geo_location.GeoLocationConfiguration;
import com.disney.shdr.geo_location.GeoLocationServiceEnvironment;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.shdr.geo_location.service.POIApiClient;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.monitor.AnalyticsTimeTracker;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.NavigationEntriesProvider;
import com.disney.wdpro.park.finder.BaymaxDeepLinkHandler;
import com.disney.wdpro.park.manager.ResourceDownloader;
import com.disney.wdpro.park.manager.SplashAnimationManager;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.park.splash.SplashAnimationHelper;
import com.disney.wdpro.payment_ui_lib.PaymentConfiguration;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.shdr.deeplink.AppLinkApiImpl;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkDelegate;
import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.persistence.PersistenceManager;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.squareup.otto.StickyEventBus;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ACPAPIClient> acpapiClientProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AnalyticsTimeTracker> analyticsTimeTrackerProvider;
    private final Provider<AppConfiguration> appConfigProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<DeepLinkDelegate> deepLinkDelegateProvider;
    private final Provider<BaymaxDeepLinkHandler> finderDeepLinkHandlerProvider;
    private final Provider<GeoLocationConfiguration> geoLocationConfigurationProvider;
    private final Provider<GeoLocationServiceEnvironment> geoLocationServiceEnvironmentProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<HybridNavigationEntriesProvider> hybridNavigationEntriesProvider;
    private final Provider<NavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PaymentConfiguration> paymentConfigurationProvider;
    private final Provider<Map<PaymentType, PaymentTypeRes>> paymentTypeResMapProvider;
    private final Provider<PersistenceManager> persistenceManagerProvider;
    private final Provider<POIApiClient> poiApiClientProvider;
    private final Provider<PushManager> pushManagerProvider;
    private final Provider<ResourceDownloader> resourceDownloaderProvider;
    private final Provider<Settings<?>> settingsProvider;
    private final Provider<ShareServiceManager> shareServiceManagerProvider;
    private final Provider<AppLinkApiImpl> smsAppLinkApiProvider;
    private final Provider<SplashAnimationHelper> splashAnimationHelperProvider;
    private final Provider<SplashAnimationManager> splashAnimationManagerProvider;
    private final Provider<SyncFacilityViewModel> syncFacilityViewModelProvider;
    private final Provider<Time> timeProvider;
    private final Provider<Vendomatic> vendomaticProvider;
    private final Provider<ZootopiaZidInfoManager> zootopiaZidInfoManagerProvider;

    public FinderActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Settings<?>> provider6, Provider<NavigationEntriesProvider> provider7, Provider<AppConfiguration> provider8, Provider<Vendomatic> provider9, Provider<AnalyticsTimeTracker> provider10, Provider<PaymentConfiguration> provider11, Provider<DeepLinkDelegate> provider12, Provider<BaymaxDeepLinkHandler> provider13, Provider<POIApiClient> provider14, Provider<GeoLocationServiceEnvironment> provider15, Provider<GeoLocationConfiguration> provider16, Provider<GeoLocationUtil> provider17, Provider<ACPUtils> provider18, Provider<PushManager> provider19, Provider<PersistenceManager> provider20, Provider<ResourceDownloader> provider21, Provider<Map<PaymentType, PaymentTypeRes>> provider22, Provider<HybridNavigationEntriesProvider> provider23, Provider<Time> provider24, Provider<AppLinkApiImpl> provider25, Provider<ZootopiaZidInfoManager> provider26, Provider<SplashAnimationManager> provider27, Provider<SplashAnimationHelper> provider28, Provider<ACPAPIClient> provider29, Provider<ShareServiceManager> provider30, Provider<SyncFacilityViewModel> provider31) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.settingsProvider = provider6;
        this.navigationEntriesProvider = provider7;
        this.appConfigProvider = provider8;
        this.vendomaticProvider = provider9;
        this.analyticsTimeTrackerProvider = provider10;
        this.paymentConfigurationProvider = provider11;
        this.deepLinkDelegateProvider = provider12;
        this.finderDeepLinkHandlerProvider = provider13;
        this.poiApiClientProvider = provider14;
        this.geoLocationServiceEnvironmentProvider = provider15;
        this.geoLocationConfigurationProvider = provider16;
        this.geoLocationUtilProvider = provider17;
        this.acpUtilsProvider = provider18;
        this.pushManagerProvider = provider19;
        this.persistenceManagerProvider = provider20;
        this.resourceDownloaderProvider = provider21;
        this.paymentTypeResMapProvider = provider22;
        this.hybridNavigationEntriesProvider = provider23;
        this.timeProvider = provider24;
        this.smsAppLinkApiProvider = provider25;
        this.zootopiaZidInfoManagerProvider = provider26;
        this.splashAnimationManagerProvider = provider27;
        this.splashAnimationHelperProvider = provider28;
        this.acpapiClientProvider = provider29;
        this.shareServiceManagerProvider = provider30;
        this.syncFacilityViewModelProvider = provider31;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Settings<?>> provider6, Provider<NavigationEntriesProvider> provider7, Provider<AppConfiguration> provider8, Provider<Vendomatic> provider9, Provider<AnalyticsTimeTracker> provider10, Provider<PaymentConfiguration> provider11, Provider<DeepLinkDelegate> provider12, Provider<BaymaxDeepLinkHandler> provider13, Provider<POIApiClient> provider14, Provider<GeoLocationServiceEnvironment> provider15, Provider<GeoLocationConfiguration> provider16, Provider<GeoLocationUtil> provider17, Provider<ACPUtils> provider18, Provider<PushManager> provider19, Provider<PersistenceManager> provider20, Provider<ResourceDownloader> provider21, Provider<Map<PaymentType, PaymentTypeRes>> provider22, Provider<HybridNavigationEntriesProvider> provider23, Provider<Time> provider24, Provider<AppLinkApiImpl> provider25, Provider<ZootopiaZidInfoManager> provider26, Provider<SplashAnimationManager> provider27, Provider<SplashAnimationHelper> provider28, Provider<ACPAPIClient> provider29, Provider<ShareServiceManager> provider30, Provider<SyncFacilityViewModel> provider31) {
        return new FinderActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24, provider25, provider26, provider27, provider28, provider29, provider30, provider31);
    }

    public static void injectAcpUtils(FinderActivity finderActivity, ACPUtils aCPUtils) {
        finderActivity.acpUtils = aCPUtils;
    }

    public static void injectAcpapiClient(FinderActivity finderActivity, ACPAPIClient aCPAPIClient) {
        finderActivity.acpapiClient = aCPAPIClient;
    }

    public static void injectAnalyticsTimeTracker(FinderActivity finderActivity, AnalyticsTimeTracker analyticsTimeTracker) {
        finderActivity.analyticsTimeTracker = analyticsTimeTracker;
    }

    public static void injectAppConfig(FinderActivity finderActivity, AppConfiguration appConfiguration) {
        finderActivity.appConfig = appConfiguration;
    }

    public static void injectDeepLinkDelegate(FinderActivity finderActivity, DeepLinkDelegate deepLinkDelegate) {
        finderActivity.deepLinkDelegate = deepLinkDelegate;
    }

    public static void injectFinderDeepLinkHandler(FinderActivity finderActivity, Lazy lazy) {
        finderActivity.finderDeepLinkHandler = lazy;
    }

    public static void injectGeoLocationConfiguration(FinderActivity finderActivity, GeoLocationConfiguration geoLocationConfiguration) {
        finderActivity.geoLocationConfiguration = geoLocationConfiguration;
    }

    public static void injectGeoLocationServiceEnvironment(FinderActivity finderActivity, GeoLocationServiceEnvironment geoLocationServiceEnvironment) {
        finderActivity.geoLocationServiceEnvironment = geoLocationServiceEnvironment;
    }

    public static void injectGeoLocationUtil(FinderActivity finderActivity, GeoLocationUtil geoLocationUtil) {
        finderActivity.geoLocationUtil = geoLocationUtil;
    }

    public static void injectHybridNavigationEntriesProvider(FinderActivity finderActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        finderActivity.hybridNavigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public static void injectNavigationEntriesProvider(FinderActivity finderActivity, NavigationEntriesProvider navigationEntriesProvider) {
        finderActivity.navigationEntriesProvider = navigationEntriesProvider;
    }

    public static void injectPaymentConfiguration(FinderActivity finderActivity, PaymentConfiguration paymentConfiguration) {
        finderActivity.paymentConfiguration = paymentConfiguration;
    }

    public static void injectPaymentTypeResMap(FinderActivity finderActivity, Map<PaymentType, PaymentTypeRes> map) {
        finderActivity.paymentTypeResMap = map;
    }

    public static void injectPersistenceManager(FinderActivity finderActivity, PersistenceManager persistenceManager) {
        finderActivity.persistenceManager = persistenceManager;
    }

    public static void injectPoiApiClient(FinderActivity finderActivity, POIApiClient pOIApiClient) {
        finderActivity.poiApiClient = pOIApiClient;
    }

    public static void injectPushManager(FinderActivity finderActivity, PushManager pushManager) {
        finderActivity.pushManager = pushManager;
    }

    public static void injectResourceDownloader(FinderActivity finderActivity, ResourceDownloader resourceDownloader) {
        finderActivity.resourceDownloader = resourceDownloader;
    }

    public static void injectSettings(FinderActivity finderActivity, Settings<?> settings) {
        finderActivity.settings = settings;
    }

    public static void injectShareServiceManager(FinderActivity finderActivity, ShareServiceManager shareServiceManager) {
        finderActivity.shareServiceManager = shareServiceManager;
    }

    public static void injectSmsAppLinkApi(FinderActivity finderActivity, AppLinkApiImpl appLinkApiImpl) {
        finderActivity.smsAppLinkApi = appLinkApiImpl;
    }

    public static void injectSplashAnimationHelper(FinderActivity finderActivity, SplashAnimationHelper splashAnimationHelper) {
        finderActivity.splashAnimationHelper = splashAnimationHelper;
    }

    public static void injectSplashAnimationManager(FinderActivity finderActivity, SplashAnimationManager splashAnimationManager) {
        finderActivity.splashAnimationManager = splashAnimationManager;
    }

    public static void injectSyncFacilityViewModel(FinderActivity finderActivity, SyncFacilityViewModel syncFacilityViewModel) {
        finderActivity.syncFacilityViewModel = syncFacilityViewModel;
    }

    public static void injectTime(FinderActivity finderActivity, Time time) {
        finderActivity.time = time;
    }

    public static void injectVendomatic(FinderActivity finderActivity, Vendomatic vendomatic) {
        finderActivity.vendomatic = vendomatic;
    }

    public static void injectZootopiaZidInfoManager(FinderActivity finderActivity, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        finderActivity.zootopiaZidInfoManager = zootopiaZidInfoManager;
    }

    public void injectMembers(FinderActivity finderActivity) {
        BaseActivity_MembersInjector.injectBus(finderActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(finderActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(finderActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(finderActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(finderActivity, this.crashHelperProvider.get());
        injectSettings(finderActivity, this.settingsProvider.get());
        injectNavigationEntriesProvider(finderActivity, this.navigationEntriesProvider.get());
        injectAppConfig(finderActivity, this.appConfigProvider.get());
        injectVendomatic(finderActivity, this.vendomaticProvider.get());
        injectAnalyticsTimeTracker(finderActivity, this.analyticsTimeTrackerProvider.get());
        injectPaymentConfiguration(finderActivity, this.paymentConfigurationProvider.get());
        injectDeepLinkDelegate(finderActivity, this.deepLinkDelegateProvider.get());
        injectFinderDeepLinkHandler(finderActivity, DoubleCheck.lazy(this.finderDeepLinkHandlerProvider));
        injectPoiApiClient(finderActivity, this.poiApiClientProvider.get());
        injectGeoLocationServiceEnvironment(finderActivity, this.geoLocationServiceEnvironmentProvider.get());
        injectGeoLocationConfiguration(finderActivity, this.geoLocationConfigurationProvider.get());
        injectGeoLocationUtil(finderActivity, this.geoLocationUtilProvider.get());
        injectAcpUtils(finderActivity, this.acpUtilsProvider.get());
        injectPushManager(finderActivity, this.pushManagerProvider.get());
        injectPersistenceManager(finderActivity, this.persistenceManagerProvider.get());
        injectResourceDownloader(finderActivity, this.resourceDownloaderProvider.get());
        injectPaymentTypeResMap(finderActivity, this.paymentTypeResMapProvider.get());
        injectHybridNavigationEntriesProvider(finderActivity, this.hybridNavigationEntriesProvider.get());
        injectTime(finderActivity, this.timeProvider.get());
        injectSmsAppLinkApi(finderActivity, this.smsAppLinkApiProvider.get());
        injectZootopiaZidInfoManager(finderActivity, this.zootopiaZidInfoManagerProvider.get());
        injectSplashAnimationManager(finderActivity, this.splashAnimationManagerProvider.get());
        injectSplashAnimationHelper(finderActivity, this.splashAnimationHelperProvider.get());
        injectAcpapiClient(finderActivity, this.acpapiClientProvider.get());
        injectShareServiceManager(finderActivity, this.shareServiceManagerProvider.get());
        injectSyncFacilityViewModel(finderActivity, this.syncFacilityViewModelProvider.get());
    }
}
