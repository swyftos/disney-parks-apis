package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.disney.ix.asset.di.AssetModule;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.paymentsui.di.PaymentsUIModule;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AdobePushNotificationsAnalytics;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.analytics.PerformanceMetricsAnalytics;
import com.go.disney.disneycruise.analytics.PerformancePreferences;
import com.go.disney.disneycruise.app.DclBaseSplashActivity;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.app.about.AboutAppFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.BrazeSettings;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.disneycruise.di.modules.AnalyticsModule;
import com.go.disney.disneycruise.di.modules.HalfStackModule;
import com.go.disney.disneycruise.di.modules.NotificationModule;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenMigrationEncrypt;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.network.interceptors.CacheControlInterceptor;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper;
import com.go.disney.disneycruise.notification.NotificationUserHandler;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.util.AdobeNotificationsManager;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.NetworkConnectivityLiveData;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import com.go.disney.disneycruise.util.OneTrustContextStorage;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import com.go.disney.disneycruise.util.PowerSaveModeManager;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.go.disney.disneycruise.util.SequenceDetector;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import dagger.Component;
import dagger.android.support.AndroidSupportInjectionModule;
import java.util.concurrent.Executor;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclNavigationComponent.class}, modules = {AndroidSupportInjectionModule.class, DclPaymentsModule.class, CommonsModule.class, PaymentsUIModule.class, DclCommonsModule.class, NotificationModule.class, AnalyticsModule.class, DclCommonViewModelModule.class, AssetModule.class, DclNetworkModule.class})
@Singleton
public interface DclCommonsComponent {
    void inject(DclBaseSplashActivity dclBaseSplashActivity);

    void inject(DclFragment dclFragment);

    void inject(AboutAppActivity aboutAppActivity);

    void inject(AboutAppFragment aboutAppFragment);

    void inject(DclBaseActivity dclBaseActivity);

    void inject(Template45PageFragment template45PageFragment);

    void inject(PositionInLineTicker positionInLineTicker);

    @Named("NotificationAuthenticationListener")
    AuthenticationListener notificationAuthenticationListener();

    DclCommonsActivitySubComponent plus(DclCommonsActivityModule dclCommonsActivityModule);

    HalfStackSubComponent plus(HalfStackModule halfStackModule);

    AdobeAnalyticsHelper provideAdobeAnalyticsHelper();

    AdobeNotificationHelper provideAdobeNotificationHelper();

    AdobeNotificationsManager provideAdobeNotificationsManager();

    AdobePushNotificationsAnalytics provideAdobePushNotificationsAnalytics();

    ApiHeaderProvider provideApiHeaderProvider();

    AppMetricsHelper provideAppMetricsHelper();

    @Named("AppTroubleshootingQrIntent")
    Intent provideAppTroubleshootingQrIntent();

    Application provideApplication();

    ParkAppConfiguration provideApplicationConfiguration();

    Context provideApplicationContext();

    AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource();

    @Named("CarryOverPrefs")
    SharedPreferences provideAtHomeToOnboardSharedPreferences();

    BadgeHelper provideBadgeHelper();

    BannerHelper provideBannerHelper();

    BrazeManager provideBrazeManager();

    BrazeNewRelicAnalytics provideBrazeNewRelicAnalytics();

    BrazeSettings provideBrazeSettings();

    NotificationUserHandler provideBrazeUserHandler();

    CacheControl provideCacheControl();

    CacheControlInterceptor provideCacheControlInterceptor();

    CommonDclRouter provideCommonDclRouter();

    ConsentTokenStorage provideConsentTokenStorage();

    CoroutineDispatcherProvider provideCoroutineDispatcherProvider();

    CryptoSecurityUtils provideCryptoSecurityUtils();

    DclDataStorage provideDclDataStorage();

    DclSettings provideDclSettings();

    DecryptionHandler provideDecryptionHandler();

    EntryPointPreferences provideEntryPointPreferences();

    Executor provideExecutor();

    FcmTokenData provideFcmTokenData();

    FcmTokenMigrationEncrypt provideFcmTokenMigrationEncrypt();

    GpsConnectionHelper provideGpsConnectionHelper();

    GtmConfig provideGtmConfig();

    GuestData provideGuestData();

    @Named("HelpFragment")
    Fragment provideHelpFragment();

    KeyStoreHelper provideKeyStoreHelper();

    Navigator.NavigationListener provideNavigationListener();

    NetworkConnectionHelper provideNetworkConnectionHelper();

    NetworkConnectivityLiveData provideNetworkConnectivityLiveData();

    NetworkPreferences provideNetworkPreferences();

    NewRelicDeepLinkHandler provideNewRelicDeepLinkHandler();

    NotificationsPermissionHelper provideNotificationsPermissionHelper();

    NotificationsPermissionStatusLiveData provideNotificationsPermissionStatusLiveData();

    OneTrustContextStorage provideOneTrustContextStorage();

    OneTrustHelper provideOneTrustHelper();

    OneTrustProfileSyncDelegateHolder provideOneTrustProfileSyncDelegateHolder();

    PaymentsComponent providePaymentsComponent();

    PerformanceMetricsAnalytics providePerformanceMetricsAnalytics();

    PerformancePreferences providePerformancePreferences();

    PowerSaveModeManager providePowerSaveModeManager();

    @Named("PrivacyFragment")
    Fragment providePrivacyFragment();

    ProxyConfigurations provideProxyConfigurations();

    RefreshSchedulerLiveData provideRefreshSchedulerLiveData();

    RemoteGtmKeysRepeatingStore provideRemoteGtmKeysRepeatingStore();

    ResourceProvider provideResourcesProvider();

    ResponseErrorHelper provideResponseErrorHelper();

    RetrofitHelper provideRetrofitHelper();

    SequenceDetector provideSequenceDetector();

    @Named(AtHomeExploreHomeViewModel.PREF_NAV_ITEMS)
    SharedPreferences provideSharedPreferences();

    ShipConnectivityLiveData provideShipConnectivityLiveData();

    ShipTimeCache provideShipTimeCache();

    UnauthorizedHelper provideUnauthorizedHelper();

    UniversalNotificationWrapper provideUniversalNotificationWrapper();

    @Named("Common")
    ViewModelProvider.Factory provideViewModelFactory();

    VoyageShipData provideVoyageShipData();
}
