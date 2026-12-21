package com.go.disney.disneycruise.onboard.di;

import android.app.Application;
import android.content.Context;
import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.di.AssetModule;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import com.disney.ix.asset.domain.service.GameAssetsRemoteService;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayReportingEvents;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenMigrationEncrypt;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.network.interceptors.CacheControlInterceptor;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.analytics.OnboardShipSelectionAnalytics;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardSettings;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.PlayRemoteConfigRepository;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import com.go.disney.disneycruise.util.NetworkConnectivityLiveData;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.Component;
import java.util.concurrent.Executor;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclCommonsComponent.class}, modules = {DclOnBoardCommonsModule.class, AssetModule.class})
@DclOnBoardCommonsScope
public interface DclOnBoardCommonsComponent {
    void inject(DclFragment dclFragment);

    void inject(DclOnBoardActivity dclOnBoardActivity);

    @Named(OnboardPlayRemoteConfigManager.NAME)
    PlayRemoteConfigManager playRemoteConfigInterface();

    AcceptanceServiceManager provideAcceptanceServiceManager();

    AdobeAnalyticsHelper provideAdobeAnalyticsHelper();

    AppMetricsHelper provideAppMetricsHelper();

    Application provideApplication();

    ParkAppConfiguration provideApplicationConfiguration();

    Context provideApplicationContext();

    AssemblyServiceApiClient provideAssemblyServiceApiClient();

    AssetDownloadService provideAssetDownloadService();

    AssetManager provideAssetManager();

    AtHomeToOnboardEmbarking provideAtHomeToOnboardEmbarking();

    AtHomeToOnboardSettings provideAtHomeToOnboardSettings();

    BadgeHelper provideBadgeHelper();

    BannerHelper provideBannerHelper();

    BrazeManager provideBrazeManager();

    CacheControl provideCacheControl();

    CacheControlInterceptor provideCacheControlInterceptor();

    ChildPermissionManager provideChildPermissionManager();

    ConfigBaseProxy provideConfigProxy();

    PlayRemoteConfigRepository provideConfigurationsRepository();

    CoroutineDispatcherProvider provideCoroutineDispatcherProvider();

    CryptoSecurityUtils provideCryptoSecurityUtils();

    DateChangedLiveData provideDateChangedLiveData();

    DclApplicationGlobalActionListener provideDclApplicationGlobalActionListener();

    DclDataStorage provideDclDataStorage();

    DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper();

    DclSettings provideDclSettings();

    DownloadModelManager provideDownloadModelManager();

    @Named(OnboardDuaAssetManager.NAME)
    DuaAssetManager provideDuaAssetManager();

    EntryPointPreferences provideEntryPointPreferences();

    Executor provideExecutor();

    FavoritesApiClient provideFavoritesApiClient();

    FavoritesPreferences provideFavoritesPreferences();

    FavoritesRepository provideFavoritesRepository();

    FcmTokenData provideFcmTokenData();

    FcmTokenMigrationEncrypt provideFcmTokenMigrationEncrypt();

    GameAssetsRemoteService provideGameAssetsRemoteService();

    GlobalEagleRepository provideGlobalEagleRepository();

    GlobalEagleViewModelFactory provideGlobalEagleViewModelFactory();

    GpsConnectionHelper provideGpsConnectionHelper();

    GtmConfig provideGtmConfig();

    GuestApiClient provideGuestApiClient();

    GuestData provideGuestData();

    GuestRepository provideGuestRepository();

    MagicBandGuideApiRepository provideMagicBandGuideApiRepository();

    MinorPermissionsSettings provideMinorPermissionsSettings();

    MusterDrillManager provideMusterDrillManager();

    MusterDrillSettings provideMusterDrillSettings();

    Navigator.NavigationListener provideNavigationListener();

    NetworkConnectionHelper provideNetworkConnectionHelper();

    NetworkConnectivityLiveData provideNetworkConnectivityLiveData();

    NetworkPreferences provideNetworkPreferences();

    @Named("NotificationAuthenticationListener")
    AuthenticationListener provideNotificationAuthenticationListener();

    NotificationsPermissionHelper provideNotificationsPermissionHelper();

    NotificationsPermissionStatusLiveData provideNotificationsPermissionStatusLiveData();

    NotificationsSettings provideNotificationsSettings();

    OnBoardBookableSettings provideOnBoardBookableSettings();

    OnBoardDclRouter provideOnBoardDclRouter();

    OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper();

    OnBoardPNAnalyticsManager provideOnBoardPNAnalyticsManager();

    OnboardShipSelectionAnalytics provideOnboardShipSelectionAnalytics();

    OneTrustHelper provideOneTrustHelper();

    ProxyConfigurations provideProxyConfigurations();

    RefreshSchedulerLiveData provideRefreshSchedulerLiveData();

    RemoteConfig provideRemoteConfig();

    RemoteGtmKeysRepeatingStore provideRemoteGtmKeysRepeatingStore();

    PlayReportingEvents provideReportingEvents();

    ResourceProvider provideResourcesProvider();

    RetrofitHelper provideRetrofitHelper();

    ShipConnectivityLiveData provideShipConnectivityLiveData();

    ShipImageUtils provideShipImageUtils();

    ShipTimeCache provideShipTimeCache();

    UnauthorizedHelper provideUnauthorizedHelper();

    UniversalNotificationWrapper provideUniversalNotificationsWrapper();

    VirtualGuestServicesManager provideVirtualGuestServicesManager();

    VoyageShipData provideVoyageShipData();

    VoyageStateCalculator provideVoyageStateCalculator();

    VoyageStateManager provideVoyageStateManager();

    VoyageStateRepository provideVoyageStateRepository();

    XControlRepository provideXControlRepository();
}
