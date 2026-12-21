package com.go.disney.disneycruise.athome;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.security.keystore.KeyGenParameterSpec;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.ListenableWorker;
import androidx.work.WorkManager;
import com.braze.IBraze;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper_Factory;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsModule_ProvideBusFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideDefaultCoroutineDispatcherFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideReachabilityMonitorFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideStickyBusFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideViewModelFactoryFactory;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider_Factory;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.security.AESDecryptionHandler;
import com.disney.wdpro.commons.security.AESDecryptionHandler_Factory;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper_Factory;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient_Factory;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient_Factory;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager_Factory;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl_Factory;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment_MembersInjector;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeAvatarSelectorFragment;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileFoundationActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileStackActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileViewActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileViewFragment;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileWalletIdActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeProfileWalletIdFragment;
import com.disney.wdpro.profile_ui.di.ProfileUIInjectorModule_ContributeResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.di.ProfileUIModule;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideAffiliationsCacheFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideAuthenticationDataProviderFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideCastAsGuestApiClientFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideCastAsGuestManagerFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideLightBoxSessionFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideLightBoxSessionManagerFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvidePaymentApiClientFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideProfileManagerFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideProfileNewRelicLoggerFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideProfileOneIdNewRelicLoggerFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideUserApiClientFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideUserDataStorageFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvideWalletWebAnalyticsFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvidesAvatarSorterFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvidesLightBoxNavigatorFactory;
import com.disney.wdpro.profile_ui.di.ProfileUIModule_ProvidesProfileNavigationListenerFactory;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl_Factory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCallsImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCallsImpl_Factory;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl_Factory;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.DefaultAvatarSorter_Factory;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity_MembersInjector;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity_MembersInjector;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig;
import com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment_MembersInjector;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment_MembersInjector;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment_MembersInjector;
import com.disney.wdpro.profile_ui.utils.LoginAnalytics;
import com.disney.wdpro.profile_ui.utils.LoginAnalytics_Factory;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileOneIdNewRelicLogger;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment_MembersInjector;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.profile_ui.wallet.rest.WalletIdApiClient;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider_Factory;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl_Factory;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.PaymentApiClientImpl;
import com.disney.wdpro.service.business.PaymentApiClientImpl_Factory;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.business.UserApiClientImpl_Factory;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.SupportModule;
import com.disney.wdpro.support.activities.StackActivity_MembersInjector;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper_Factory;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics_Factory;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity_MembersInjector;
import com.go.disney.disneycruise.athome.activity.WebViewBaseActivity;
import com.go.disney.disneycruise.athome.activity.WebViewBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.adapter.AtHomePreferenceCenterAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate_MembersInjector;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardGiftsDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate_MembersInjector;
import com.go.disney.disneycruise.athome.analytics.AtHomeMagicBandGuideAnalytics;
import com.go.disney.disneycruise.athome.analytics.AtHomeMagicBandGuideAnalytics_Factory;
import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import com.go.disney.disneycruise.athome.analytics.BottomNavigationAnalytics;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData_Factory;
import com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager;
import com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource;
import com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource_Factory;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource_Factory;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import com.go.disney.disneycruise.athome.di.AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory;
import com.go.disney.disneycruise.athome.di.AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeApiClientFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeContentRemoteSourceFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeContentRepositoryFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeExploreRepositoryFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideDCLPresentationDelegateFactory;
import com.go.disney.disneycruise.athome.di.AtHomeModule_ProvideDclRouterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideDclRouterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideMoreAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentSubComponent;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterFragmentSubComponent;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesLinkDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesResAssetDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesResProfileDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesReservationItemDaoFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesReservationListLabelsFactory;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder_Factory;
import com.go.disney.disneycruise.athome.ewcs.AtHomeOneTrustProfileSyncDelegate;
import com.go.disney.disneycruise.athome.ewcs.AtHomeOneTrustProfileSyncDelegate_Factory;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenErrorClassifier_Factory;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenProvider;
import com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher;
import com.go.disney.disneycruise.athome.ewcs.EwcsConsentTokenFetcher_Factory;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationAnalytics;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationAnalytics_Factory;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator_Factory;
import com.go.disney.disneycruise.athome.ewcs.di.EWCSModule;
import com.go.disney.disneycruise.athome.ewcs.di.EWCSModule_ProvideConsentTokenProviderFactory;
import com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment;
import com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.ExploreCategoryFragment;
import com.go.disney.disneycruise.athome.fragment.ExploreCategoryFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment;
import com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.UserProfileFragment;
import com.go.disney.disneycruise.athome.fragment.UserProfileFragment_MembersInjector;
import com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment;
import com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment_MembersInjector;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.messaging.ConfigurationManager;
import com.go.disney.disneycruise.athome.messaging.ConfigurationManager_Factory;
import com.go.disney.disneycruise.athome.messaging.DclGuestManager;
import com.go.disney.disneycruise.athome.messaging.DclGuestManager_Factory;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl;
import com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl_Factory;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper_Factory;
import com.go.disney.disneycruise.athome.presenter.APIRepoImplementation;
import com.go.disney.disneycruise.athome.presenter.CheckAuthPresenter;
import com.go.disney.disneycruise.athome.presenter.ReservationPresenter;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener_Factory;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper_Factory;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler_Factory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_CheckAuthPresenterFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideAPIRepoFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideAPIRepoImplementationFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideAnalyticsHelperFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideCommonsEnvironmentFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideDclUnifyMessagingFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideErrorConfigFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideIODispatcherFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideOAuthNotifierFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideProfilePluginProviderFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideReservationManagerFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideUMBrazeSyncHelperFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideUMManagerFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvideVendoConfigEnvironmentFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvidesProfileConfigurationFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ProvidesTimeFactory;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule_ReservationPresenterFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideAuthenticationConfigFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideAuthenticationEnvironmentFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideDecoderFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideDisneyLocaleFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideHttpApiClientFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideInvocationCacheFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideInvocationCallableFactoryFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvidePreferenceFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideProfileEnvironmentFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideProxyFactoryFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideSettingsFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideUmConfigurationFactory;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.AuthenticatorHandler;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.AuthenticatorHandler_Factory;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.ProfileAuthenticationManager;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.ProfileAuthenticationManager_Factory;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedAuthEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedAuthEnvironment_Factory;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedEnvironment_Factory;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase_Factory;
import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.athome.remote.AtHomeMagicBandGuideRemoteSource;
import com.go.disney.disneycruise.athome.remote.AtHomeMagicBandGuideRemoteSource_Factory;
import com.go.disney.disneycruise.athome.remote.FolioGjeRemoteSource;
import com.go.disney.disneycruise.athome.repository.AtHomeMagicBandGuideRepository;
import com.go.disney.disneycruise.athome.repository.AtHomeMagicBandGuideRepository_Factory;
import com.go.disney.disneycruise.athome.repository.FolioGjeRepository;
import com.go.disney.disneycruise.athome.repository.ItemStateroomsRepository;
import com.go.disney.disneycruise.athome.repository.ItemStateroomsRepository_Factory;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository_Factory;
import com.go.disney.disneycruise.athome.um.AtHomeNotificationsManager;
import com.go.disney.disneycruise.athome.um.AtHomeNotificationsManager_Factory;
import com.go.disney.disneycruise.athome.um.AtHomePNAnalyticsManager;
import com.go.disney.disneycruise.athome.um.DclSubscriptionListsListener;
import com.go.disney.disneycruise.athome.um.DclSubscriptionListsListener_Factory;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMManagerImpl;
import com.go.disney.disneycruise.athome.um.UMManagerImpl_Factory;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils_Factory;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics_Factory;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticErrorConfigEnvironment;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker_Factory_Factory;
import com.go.disney.disneycruise.athome.vendomatic.factories.VendomaticWorkerFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeCategoryViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeCategoryViewModel_Factory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel_Factory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel_Factory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel_Factory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.DashboardSharedViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.MagicBandHalfStackViewModel;
import com.go.disney.disneycruise.athome.viewmodel.MagicBandHalfStackViewModel_Factory;
import com.go.disney.disneycruise.athome.viewmodel.MyPlansEmptyStateViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.OlciViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModelFactory;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.braze.BrazeManager_Factory;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics_Factory;
import com.go.disney.disneycruise.cache.DclDataStorageImpl;
import com.go.disney.disneycruise.cache.DclDataStorageImpl_Factory;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.GuestData_Factory;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.cache.VoyageShipData_Factory;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.DclViewModelFactory_Factory;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher_Factory;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.manager.ActionManager;
import com.go.disney.disneycruise.deeplink.manager.ActionManager_Factory;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkActionManager_Factory;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl_Factory;
import com.go.disney.disneycruise.deeplink.manager.LocalActionManager_Factory;
import com.go.disney.disneycruise.di.ApplicationModule;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationConfigurationFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationContextFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideAtHomeUrlsProviderFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideConnectToShipNetworkIntentFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideLandingPageIntentFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideOnboardIntentFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideSharedPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideAppMetricsHelperFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideConnectivityManagerFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideConsentTokenStoragePreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideCoroutineDispatcherProviderFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideCryptoSecurityUtilsFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDclDataStoragePreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDclSettingsPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDebugProxyInstallerFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDecryptionHandlerFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGcmTokenPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGsonBuilderFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGsonFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGtmConfigFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGuestDataPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyGenParameterSpecFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyStoreFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideNetworkPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideNotificationManagerCompatFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideNotificationPermissionPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideOkHttpCacheFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideOneTrustHelperFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideRequestInterceptorsFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideResourceProviderFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideSecretConfigFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideTagManagerFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideVoyageShipDataPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideWifiManagerFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideWorkManagerFactory;
import com.go.disney.disneycruise.di.DclNetworkModule;
import com.go.disney.disneycruise.di.DclNetworkModule_ProvideUnauthorizedHelperFactory;
import com.go.disney.disneycruise.di.modules.AnalyticsModule;
import com.go.disney.disneycruise.di.modules.AnalyticsModule_ProvideAdobeAnalyticsHelperFactory;
import com.go.disney.disneycruise.di.modules.NotificationModule;
import com.go.disney.disneycruise.di.modules.NotificationModule_ProvideIBrazeFactory;
import com.go.disney.disneycruise.di.modules.NotificationModule_ProvideNotificationAuthenticationListenerFactory;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource_Factory;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.fcm.FcmTokenData_Factory;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper_Factory;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper_Factory;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.NetworkPreferences_Factory;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.network.ProxyConfigurations_Factory;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.RetrofitHelper_Factory;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.AddStateroomHeaderInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor;
import com.go.disney.disneycruise.network.interceptors.RequestIdentifiersInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor;
import com.go.disney.disneycruise.network.interceptors.ResponseErrorInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor;
import com.go.disney.disneycruise.network.interceptors.ShipValidationInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor;
import com.go.disney.disneycruise.network.interceptors.UnauthorizedInterceptor_Factory;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor;
import com.go.disney.disneycruise.network.interceptors.VoyageNumberHeaderInterceptor_Factory;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper;
import com.go.disney.disneycruise.notification.AdobeNotificationHelper_Factory;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper_Factory;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.sdui.view.GalleryFragment;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment_MembersInjector;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel_Factory;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.DclSettings_Factory;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore_Factory;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ApiHeaderProvider_Factory;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.ConsentTokenStorage_Factory;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.DebugProxyInstaller;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper_Factory;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ResourceProviderImpl;
import com.go.disney.disneycruise.util.ResourceProviderImpl_Factory;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.go.disney.disneycruise.util.ResponseErrorHelper_Factory;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl_Factory;
import com.go.disney.disneycruise.vendomatic.VendomaticApiClient_Factory;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.di.FlutterModule;
import com.go.disney.flutter.di.FlutterModule_ProvideFlutterJsonMapperFactory;
import com.go.disney.flutter.di.FlutterModule_ProvideFlutterUtilsFactory;
import com.go.disney.flutter.di.FlutterModule_ProvideGsonFactory;
import com.go.disney.flutter.di.FlutterModule_ProvidesAtHomeExploreEngineFactory;
import com.go.disney.flutter.di.FlutterModule_ProvidesDclFlutterEngineFactory;
import com.go.disney.flutter.di.FlutterModule_ProvidesFlutterEngineManagerFactory;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import com.google.android.gms.tagmanager.TagManager;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.DispatchingAndroidInjector_Factory;
import dagger.internal.DelegateFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.MapFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.security.KeyStore;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineDispatcher;
import okhttp3.Cache;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerAtHomeComponent {
    private static final Provider ABSENT_GUAVA_OPTIONAL_PROVIDER = InstanceFactory.create(Optional.absent());

    private DaggerAtHomeComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> Provider<Optional<T>> absentGuavaOptionalProvider() {
        return ABSENT_GUAVA_OPTIONAL_PROVIDER;
    }

    public static final class Builder {
        private AnalyticsModule analyticsModule;
        private ApplicationModule applicationModule;
        private AtHomeModule atHomeModule;
        private DCLProfileModule dCLProfileModule;
        private DclCommonsModule dclCommonsModule;
        private DclNetworkModule dclNetworkModule;
        private EWCSModule eWCSModule;
        private FlutterModule flutterModule;
        private NotificationModule notificationModule;
        private ProfileUIModule profileUIModule;
        private ReservationsRepositoryModule reservationsRepositoryModule;

        private Builder() {
        }

        public Builder applicationModule(ApplicationModule applicationModule) {
            this.applicationModule = (ApplicationModule) Preconditions.checkNotNull(applicationModule);
            return this;
        }

        public Builder dCLProfileModule(DCLProfileModule dCLProfileModule) {
            this.dCLProfileModule = (DCLProfileModule) Preconditions.checkNotNull(dCLProfileModule);
            return this;
        }

        public Builder dclCommonsModule(DclCommonsModule dclCommonsModule) {
            this.dclCommonsModule = (DclCommonsModule) Preconditions.checkNotNull(dclCommonsModule);
            return this;
        }

        public Builder profileUIModule(ProfileUIModule profileUIModule) {
            this.profileUIModule = (ProfileUIModule) Preconditions.checkNotNull(profileUIModule);
            return this;
        }

        @Deprecated
        public Builder supportModule(SupportModule supportModule) {
            Preconditions.checkNotNull(supportModule);
            return this;
        }

        public Builder notificationModule(NotificationModule notificationModule) {
            this.notificationModule = (NotificationModule) Preconditions.checkNotNull(notificationModule);
            return this;
        }

        public Builder analyticsModule(AnalyticsModule analyticsModule) {
            this.analyticsModule = (AnalyticsModule) Preconditions.checkNotNull(analyticsModule);
            return this;
        }

        public Builder reservationsRepositoryModule(ReservationsRepositoryModule reservationsRepositoryModule) {
            this.reservationsRepositoryModule = (ReservationsRepositoryModule) Preconditions.checkNotNull(reservationsRepositoryModule);
            return this;
        }

        public Builder atHomeModule(AtHomeModule atHomeModule) {
            this.atHomeModule = (AtHomeModule) Preconditions.checkNotNull(atHomeModule);
            return this;
        }

        public Builder flutterModule(FlutterModule flutterModule) {
            this.flutterModule = (FlutterModule) Preconditions.checkNotNull(flutterModule);
            return this;
        }

        public Builder dclNetworkModule(DclNetworkModule dclNetworkModule) {
            this.dclNetworkModule = (DclNetworkModule) Preconditions.checkNotNull(dclNetworkModule);
            return this;
        }

        public Builder eWCSModule(EWCSModule eWCSModule) {
            this.eWCSModule = (EWCSModule) Preconditions.checkNotNull(eWCSModule);
            return this;
        }

        public AtHomeComponent build() {
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            if (this.dCLProfileModule == null) {
                this.dCLProfileModule = new DCLProfileModule();
            }
            if (this.dclCommonsModule == null) {
                this.dclCommonsModule = new DclCommonsModule();
            }
            if (this.profileUIModule == null) {
                this.profileUIModule = new ProfileUIModule();
            }
            if (this.notificationModule == null) {
                this.notificationModule = new NotificationModule();
            }
            Preconditions.checkBuilderRequirement(this.analyticsModule, AnalyticsModule.class);
            if (this.reservationsRepositoryModule == null) {
                this.reservationsRepositoryModule = new ReservationsRepositoryModule();
            }
            if (this.atHomeModule == null) {
                this.atHomeModule = new AtHomeModule();
            }
            Preconditions.checkBuilderRequirement(this.flutterModule, FlutterModule.class);
            Preconditions.checkBuilderRequirement(this.dclNetworkModule, DclNetworkModule.class);
            if (this.eWCSModule == null) {
                this.eWCSModule = new EWCSModule();
            }
            return new AtHomeComponentImpl(this.applicationModule, this.dCLProfileModule, this.dclCommonsModule, this.profileUIModule, this.notificationModule, this.analyticsModule, this.reservationsRepositoryModule, this.atHomeModule, this.flutterModule, this.dclNetworkModule, this.eWCSModule);
        }
    }

    private static final class ProfileStackActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileStackActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent create(ProfileStackActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileStackActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileFoundationActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileFoundationActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent create(ProfileFoundationActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileFoundationActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileSecondLevelActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileSecondLevelActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent create(ProfileSecondLevelActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileSecondLevelActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileViewActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileViewActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent create(ProfileViewActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileViewActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ResidencyVerificationActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ResidencyVerificationActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent create(ResidencyVerificationActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ResidencyVerificationActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileWalletIdActivitySubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileWalletIdActivitySubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent create(ProfileWalletIdActivity instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileWalletIdActivitySubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class AvatarSelectorFragmentSubcomponentFactory implements ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private AvatarSelectorFragmentSubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent create(AvatarSelectorFragment instance) {
            Preconditions.checkNotNull(instance);
            return new AvatarSelectorFragmentSubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class MembershipsAndPassesFragmentSubcomponentFactory implements ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private MembershipsAndPassesFragmentSubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent create(MembershipsAndPassesFragment instance) {
            Preconditions.checkNotNull(instance);
            return new MembershipsAndPassesFragmentSubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileViewFragmentSubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileViewFragmentSubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent create(ProfileViewFragment instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileViewFragmentSubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileWalletIdFragmentSubcomponentFactory implements ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent.Factory {
        private final AtHomeComponentImpl atHomeComponentImpl;

        private ProfileWalletIdFragmentSubcomponentFactory(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent create(ProfileWalletIdFragment instance) {
            Preconditions.checkNotNull(instance);
            return new ProfileWalletIdFragmentSubcomponentImpl(this.atHomeComponentImpl, instance);
        }
    }

    private static final class ProfileStackActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileStackActivitySubcomponentImpl profileStackActivitySubcomponentImpl = this;

        ProfileStackActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileStackActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ProfileStackActivity instance) {
            injectProfileStackActivity(instance);
        }

        private ProfileStackActivity injectProfileStackActivity(ProfileStackActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            StackActivity_MembersInjector.injectTime(instance, (Time) this.atHomeComponentImpl.providesTimeProvider.get());
            return instance;
        }
    }

    private static final class ProfileFoundationActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileFoundationActivitySubcomponentImpl profileFoundationActivitySubcomponentImpl = this;

        ProfileFoundationActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileFoundationActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ProfileFoundationActivity instance) {
            injectProfileFoundationActivity(instance);
        }

        private ProfileFoundationActivity injectProfileFoundationActivity(ProfileFoundationActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            return instance;
        }
    }

    private static final class ProfileSecondLevelActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileSecondLevelActivitySubcomponentImpl profileSecondLevelActivitySubcomponentImpl = this;

        ProfileSecondLevelActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileSecondLevelActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ProfileSecondLevelActivity instance) {
            injectProfileSecondLevelActivity(instance);
        }

        private ProfileSecondLevelActivity injectProfileSecondLevelActivity(ProfileSecondLevelActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            return instance;
        }
    }

    private static final class ProfileViewActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileViewActivitySubcomponentImpl profileViewActivitySubcomponentImpl = this;

        ProfileViewActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileViewActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ProfileViewActivity instance) {
            injectProfileViewActivity(instance);
        }

        private ProfileViewActivity injectProfileViewActivity(ProfileViewActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            ProfileViewActivity_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance;
        }
    }

    private static final class ResidencyVerificationActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ResidencyVerificationActivitySubcomponentImpl residencyVerificationActivitySubcomponentImpl = this;

        ResidencyVerificationActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ResidencyVerificationActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ResidencyVerificationActivity instance) {
            injectResidencyVerificationActivity(instance);
        }

        private ResidencyVerificationActivity injectResidencyVerificationActivity(ResidencyVerificationActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            StackActivity_MembersInjector.injectTime(instance, (Time) this.atHomeComponentImpl.providesTimeProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectProfileManager(instance, (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectCommonsEnviromnent(instance, (CommonsEnvironment) this.atHomeComponentImpl.provideCommonsEnvironmentProvider.get());
            return instance;
        }
    }

    private static final class ProfileWalletIdActivitySubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileWalletIdActivitySubcomponentImpl profileWalletIdActivitySubcomponentImpl = this;

        ProfileWalletIdActivitySubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileWalletIdActivity instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        public void inject(ProfileWalletIdActivity instance) {
            injectProfileWalletIdActivity(instance);
        }

        private ProfileWalletIdActivity injectProfileWalletIdActivity(ProfileWalletIdActivity instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            return instance;
        }
    }

    private static final class AvatarSelectorFragmentSubcomponentImpl implements ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final AvatarSelectorFragmentSubcomponentImpl avatarSelectorFragmentSubcomponentImpl = this;

        AvatarSelectorFragmentSubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, AvatarSelectorFragment instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        AvatarSelectorPresenter avatarSelectorPresenter() {
            return new AvatarSelectorPresenter((Bus) this.atHomeComponentImpl.provideBusProvider.get(), (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get(), (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get(), (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
        }

        public void inject(AvatarSelectorFragment instance) {
            injectAvatarSelectorFragment(instance);
        }

        private AvatarSelectorFragment injectAvatarSelectorFragment(AvatarSelectorFragment instance) {
            BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseAvatarSelectorFragment_MembersInjector.injectAvatarSorter(instance, (AvatarSorter) this.atHomeComponentImpl.providesAvatarSorterProvider.get());
            BaseAvatarSelectorFragment_MembersInjector.injectReachabilityMonitor(instance, (ReachabilityMonitor) this.atHomeComponentImpl.provideReachabilityMonitorProvider.get());
            AvatarSelectorFragment_MembersInjector.injectPresenter(instance, avatarSelectorPresenter());
            return instance;
        }
    }

    private static final class MembershipsAndPassesFragmentSubcomponentImpl implements ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final MembershipsAndPassesFragmentSubcomponentImpl membershipsAndPassesFragmentSubcomponentImpl = this;

        MembershipsAndPassesFragmentSubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, MembershipsAndPassesFragment instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        public void inject(MembershipsAndPassesFragment instance) {
            injectMembershipsAndPassesFragment(instance);
        }

        private MembershipsAndPassesFragment injectMembershipsAndPassesFragment(MembershipsAndPassesFragment instance) {
            BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            MembershipsAndPassesFragment_MembersInjector.injectTime(instance, (Time) this.atHomeComponentImpl.providesTimeProvider.get());
            MembershipsAndPassesFragment_MembersInjector.injectProfilePluginProvider(instance, (ProfilePluginProvider) this.atHomeComponentImpl.provideProfilePluginProvider.get());
            MembershipsAndPassesFragment_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance;
        }
    }

    private static final class ProfileViewFragmentSubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileViewFragmentSubcomponentImpl profileViewFragmentSubcomponentImpl = this;

        ProfileViewFragmentSubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileViewFragment instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        public void inject(ProfileViewFragment instance) {
            injectProfileViewFragment(instance);
        }

        private ProfileViewFragment injectProfileViewFragment(ProfileViewFragment instance) {
            BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            ProfileViewFragment_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance;
        }
    }

    private static final class ProfileWalletIdFragmentSubcomponentImpl implements ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileWalletIdFragmentSubcomponentImpl profileWalletIdFragmentSubcomponentImpl = this;

        ProfileWalletIdFragmentSubcomponentImpl(AtHomeComponentImpl atHomeComponentImpl, ProfileWalletIdFragment instanceParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        WalletIdApiClient walletIdApiClient() {
            return new WalletIdApiClient(this.atHomeComponentImpl.oAuthApiClient(), (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get(), ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.atHomeComponentImpl.applicationModule));
        }

        WalletUIWebManager walletUIWebManager() {
            return new WalletUIWebManager(ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.atHomeComponentImpl.applicationModule), walletIdApiClient(), (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get(), (LightBoxSessionManager) this.atHomeComponentImpl.provideLightBoxSessionManagerProvider.get(), (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get(), (WalletWebAnalytics) this.atHomeComponentImpl.provideWalletWebAnalyticsProvider.get());
        }

        public void inject(ProfileWalletIdFragment instance) {
            injectProfileWalletIdFragment(instance);
        }

        private ProfileWalletIdFragment injectProfileWalletIdFragment(ProfileWalletIdFragment instance) {
            BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            ProfileWalletIdFragment_MembersInjector.injectWalletUIManager(instance, walletUIWebManager());
            ProfileWalletIdFragment_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance;
        }
    }

    private static final class CommonsComponentImpl implements CommonsComponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final CommonsComponentImpl commonsComponentImpl = this;

        CommonsComponentImpl(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        public StickyEventBus getStickyEventBus() {
            return (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get();
        }

        public AuthenticationManager getAuthenticationManager() {
            return (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get();
        }

        public Navigator.NavigationListener getNavigationListener() {
            return (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get();
        }

        public AnalyticsHelper getAnalyticsHelper() {
            return (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get();
        }

        public CrashHelper getCrashHelper() {
            return this.atHomeComponentImpl.dclCrashHelper();
        }

        public ReachabilityMonitor getReachabilityMonitor() {
            return (ReachabilityMonitor) this.atHomeComponentImpl.provideReachabilityMonitorProvider.get();
        }

        public ViewModelProvider.Factory getViewModelFactory() {
            return (ViewModelProvider.Factory) this.atHomeComponentImpl.provideViewModelFactoryProvider.get();
        }

        public AdobeNotificationTrackingHelper getAdobeNotificationTrackingHelper() {
            return (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get();
        }

        public java.util.Optional<ScreenReporter> getScreenReporter() {
            return java.util.Optional.empty();
        }

        public ScreenReporterLifecycleObserver getScreenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }
    }

    private static final class ProfileComponentImpl implements ProfileComponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final ProfileComponentImpl profileComponentImpl = this;

        ProfileComponentImpl(AtHomeComponentImpl atHomeComponentImpl) {
            this.atHomeComponentImpl = atHomeComponentImpl;
        }

        Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> mapOfClassOfAndProviderOfAndroidInjectorFactoryOf() {
            return ImmutableMap.builderWithExpectedSize(10).put(ProfileStackActivity.class, this.atHomeComponentImpl.profileStackActivitySubcomponentFactoryProvider).put(ProfileFoundationActivity.class, this.atHomeComponentImpl.profileFoundationActivitySubcomponentFactoryProvider).put(ProfileSecondLevelActivity.class, this.atHomeComponentImpl.profileSecondLevelActivitySubcomponentFactoryProvider).put(ProfileViewActivity.class, this.atHomeComponentImpl.profileViewActivitySubcomponentFactoryProvider).put(ResidencyVerificationActivity.class, this.atHomeComponentImpl.residencyVerificationActivitySubcomponentFactoryProvider).put(ProfileWalletIdActivity.class, this.atHomeComponentImpl.profileWalletIdActivitySubcomponentFactoryProvider).put(AvatarSelectorFragment.class, this.atHomeComponentImpl.avatarSelectorFragmentSubcomponentFactoryProvider).put(MembershipsAndPassesFragment.class, this.atHomeComponentImpl.membershipsAndPassesFragmentSubcomponentFactoryProvider).put(ProfileViewFragment.class, this.atHomeComponentImpl.profileViewFragmentSubcomponentFactoryProvider).put(ProfileWalletIdFragment.class, this.atHomeComponentImpl.profileWalletIdFragmentSubcomponentFactoryProvider).build();
        }

        DispatchingAndroidInjector<Object> dispatchingAndroidInjectorOfObject() {
            return DispatchingAndroidInjector_Factory.newInstance(mapOfClassOfAndProviderOfAndroidInjectorFactoryOf(), ImmutableMap.of());
        }

        ScreenReporterLifecycleObserver screenReporterLifecycleObserver() {
            return new ScreenReporterLifecycleObserver(java.util.Optional.empty());
        }

        AvatarSelectorPresenter avatarSelectorPresenter() {
            return new AvatarSelectorPresenter((Bus) this.atHomeComponentImpl.provideBusProvider.get(), (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get(), (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get(), (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
        }

        WalletIdApiClient walletIdApiClient() {
            return new WalletIdApiClient(this.atHomeComponentImpl.oAuthApiClient(), (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get(), ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.atHomeComponentImpl.applicationModule));
        }

        WalletUIWebManager walletUIWebManager() {
            return new WalletUIWebManager(ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.atHomeComponentImpl.applicationModule), walletIdApiClient(), (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get(), (LightBoxSessionManager) this.atHomeComponentImpl.provideLightBoxSessionManagerProvider.get(), (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get(), (WalletWebAnalytics) this.atHomeComponentImpl.provideWalletWebAnalyticsProvider.get());
        }

        public ProfileManager getProfileManager() {
            return (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get();
        }

        public ProfilePluginProvider getProfilePluginProvider() {
            return (ProfilePluginProvider) this.atHomeComponentImpl.provideProfilePluginProvider.get();
        }

        public LoginAnalytics getLoginAnalytics() {
            return (LoginAnalytics) this.atHomeComponentImpl.loginAnalyticsProvider.get();
        }

        public ProfileConfiguration getProfileConfiguration() {
            return (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get();
        }

        public CastAsGuestManager getCastAsGuestManager() {
            return (CastAsGuestManager) this.atHomeComponentImpl.provideCastAsGuestManagerProvider.get();
        }

        public LightBoxSessionManager getLightBoxSessionManager() {
            return (LightBoxSessionManager) this.atHomeComponentImpl.provideLightBoxSessionManagerProvider.get();
        }

        public void inject(ProfileFoundationBaseConfig baymaxActivity) {
            injectProfileFoundationBaseConfig(baymaxActivity);
        }

        public void inject(ProfileViewFragment fragment) {
            injectProfileViewFragment(fragment);
        }

        public void inject(AvatarSelectorFragment fragment) {
            injectAvatarSelectorFragment(fragment);
        }

        public void inject(MembershipsAndPassesFragment fragment) {
            injectMembershipsAndPassesFragment(fragment);
        }

        public void inject(ResidencyVerificationActivity activity) {
            injectResidencyVerificationActivity(activity);
        }

        public void inject(ProfileViewActivity activity) {
            injectProfileViewActivity(activity);
        }

        public void inject(ProfileWalletIdFragment fragment) {
            injectProfileWalletIdFragment(fragment);
        }

        private ProfileFoundationBaseConfig injectProfileFoundationBaseConfig(ProfileFoundationBaseConfig instance) {
            BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance, this.atHomeComponentImpl.secretConfig());
            return instance;
        }

        private ProfileViewFragment injectProfileViewFragment(ProfileViewFragment instance2) {
            BaseFragment_MembersInjector.injectBus(instance2, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance2, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance2, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance2, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance2, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance2, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance2, dispatchingAndroidInjectorOfObject());
            ProfileViewFragment_MembersInjector.injectProfileConfiguration(instance2, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance2;
        }

        private AvatarSelectorFragment injectAvatarSelectorFragment(AvatarSelectorFragment instance3) {
            BaseFragment_MembersInjector.injectBus(instance3, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance3, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance3, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance3, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance3, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance3, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance3, dispatchingAndroidInjectorOfObject());
            BaseAvatarSelectorFragment_MembersInjector.injectAvatarSorter(instance3, (AvatarSorter) this.atHomeComponentImpl.providesAvatarSorterProvider.get());
            BaseAvatarSelectorFragment_MembersInjector.injectReachabilityMonitor(instance3, (ReachabilityMonitor) this.atHomeComponentImpl.provideReachabilityMonitorProvider.get());
            AvatarSelectorFragment_MembersInjector.injectPresenter(instance3, avatarSelectorPresenter());
            return instance3;
        }

        private MembershipsAndPassesFragment injectMembershipsAndPassesFragment(MembershipsAndPassesFragment instance4) {
            BaseFragment_MembersInjector.injectBus(instance4, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance4, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance4, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance4, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance4, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance4, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance4, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance4, dispatchingAndroidInjectorOfObject());
            MembershipsAndPassesFragment_MembersInjector.injectTime(instance4, (Time) this.atHomeComponentImpl.providesTimeProvider.get());
            MembershipsAndPassesFragment_MembersInjector.injectProfilePluginProvider(instance4, (ProfilePluginProvider) this.atHomeComponentImpl.provideProfilePluginProvider.get());
            MembershipsAndPassesFragment_MembersInjector.injectProfileConfiguration(instance4, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance4;
        }

        private ResidencyVerificationActivity injectResidencyVerificationActivity(ResidencyVerificationActivity instance5) {
            BaseActivity_MembersInjector.injectBus(instance5, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance5, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance5, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance5, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance5, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance5, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance5, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance5, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance5, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance5, this.atHomeComponentImpl.secretConfig());
            StackActivity_MembersInjector.injectTime(instance5, (Time) this.atHomeComponentImpl.providesTimeProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectProfileManager(instance5, (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectProfileConfiguration(instance5, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            ResidencyVerificationActivity_MembersInjector.injectCommonsEnviromnent(instance5, (CommonsEnvironment) this.atHomeComponentImpl.provideCommonsEnvironmentProvider.get());
            return instance5;
        }

        private ProfileViewActivity injectProfileViewActivity(ProfileViewActivity instance6) {
            BaseActivity_MembersInjector.injectBus(instance6, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseActivity_MembersInjector.injectAuthenticationManager(instance6, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseActivity_MembersInjector.injectNavigationListener(instance6, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseActivity_MembersInjector.injectAnalyticsHelper(instance6, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseActivity_MembersInjector.injectCrashHelper(instance6, this.atHomeComponentImpl.dclCrashHelper());
            BaseActivity_MembersInjector.injectAdobeNotificationTrackingHelper(instance6, (AdobeNotificationTrackingHelper) this.atHomeComponentImpl.adobeNotificationTrackingHelperProvider.get());
            BaseActivity_MembersInjector.injectAndroidInjector(instance6, dispatchingAndroidInjectorOfObject());
            BaseActivity_MembersInjector.injectScreenReporter(instance6, java.util.Optional.empty());
            BaseActivity_MembersInjector.injectScreenReporterLifecycleObserver(instance6, screenReporterLifecycleObserver());
            BaseActivity_MembersInjector.injectSecretConfig(instance6, this.atHomeComponentImpl.secretConfig());
            ProfileViewActivity_MembersInjector.injectProfileConfiguration(instance6, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance6;
        }

        private ProfileWalletIdFragment injectProfileWalletIdFragment(ProfileWalletIdFragment instance7) {
            BaseFragment_MembersInjector.injectBus(instance7, (StickyEventBus) this.atHomeComponentImpl.provideStickyBusProvider.get());
            BaseFragment_MembersInjector.injectAnalyticsHelper(instance7, (AnalyticsHelper) this.atHomeComponentImpl.provideAnalyticsHelperProvider.get());
            BaseFragment_MembersInjector.injectAuthenticationManager(instance7, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            BaseFragment_MembersInjector.injectCrashHelper(instance7, this.atHomeComponentImpl.dclCrashHelper());
            BaseFragment_MembersInjector.injectNavigationListener(instance7, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            BaseFragment_MembersInjector.injectScreenReporter(instance7, java.util.Optional.empty());
            BaseFragment_MembersInjector.injectScreenReporterLifecycleObserver(instance7, screenReporterLifecycleObserver());
            BaseFragment_MembersInjector.injectAndroidInjector(instance7, dispatchingAndroidInjectorOfObject());
            ProfileWalletIdFragment_MembersInjector.injectWalletUIManager(instance7, walletUIWebManager());
            ProfileWalletIdFragment_MembersInjector.injectProfileConfiguration(instance7, (ProfileConfiguration) this.atHomeComponentImpl.providesProfileConfigurationProvider.get());
            return instance7;
        }
    }

    private static final class AtHomeMoreFragmentSubComponentImpl implements AtHomeMoreFragmentSubComponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final AtHomeMoreFragmentSubComponentImpl atHomeMoreFragmentSubComponentImpl = this;
        Provider<AtHomeMoreViewModel> atHomeMoreViewModelProvider;
        Provider<DclViewModelFactory<AtHomeMoreViewModel>> dclViewModelFactoryProvider;
        Provider<Map<Integer, DelegateAdapter<?, ?>>> namedMapOfIntegerAndDelegateAdapterOfAndProvider;
        Provider<AccountSettingListener> provideAccountSettingListenerProvider;
        Provider<DclRouter> provideDclRouterProvider;
        Provider<DelegateAdapter<?, ?>> provideFeaturedListItemCtaSectionDelegateAdapterProvider;
        Provider<FeaturedListItemCtaDA.ActionsListener> provideFeaturedListItemDelegateActionsListenerProvider;
        Provider<DelegateAdapter<?, ?>> provideInformationProfileSectionDelegateAdapterProvider;
        Provider<ListItemCtaDA.ActionsListener> provideListItemCtaDelegateAdapterActionListenerProvider;
        Provider<DelegateAdapter<?, ?>> provideListItemCtaDelegateAdapterProvider;
        Provider<DelegateAdapter<?, ?>> provideListItemDividerDelegateAdapterProvider;
        Provider<DclBaseAdapter> provideMoreAdapterProvider;
        Provider<MoreDataManager> provideMoreDataManagerProvider;
        Provider<NavigationExecutor> provideNavigationExecutorProvider;
        Provider<OnHyperlinkClickListener> provideOnHyperlinkClickListenerProvider;
        Provider<BorderedWhiteButtonDA.ActionsListener> provideSignOutItemDelegateActionsListenerProvider;
        Provider<DelegateAdapter<?, ?>> provideSignOutItemDelegateAdapterProvider;

        AtHomeMoreFragmentSubComponentImpl(AtHomeComponentImpl atHomeComponentImpl, AtHomeMoreFragmentModule atHomeMoreFragmentModuleParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
            initialize(atHomeMoreFragmentModuleParam);
        }

        DclViewModelFactory<AtHomeMoreViewModel> dclViewModelFactoryOfAtHomeMoreViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.atHomeMoreViewModelProvider));
        }

        private void initialize(final AtHomeMoreFragmentModule atHomeMoreFragmentModuleParam) {
            AtHomeComponentImpl atHomeComponentImpl = this.atHomeComponentImpl;
            this.provideMoreDataManagerProvider = AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory.create(atHomeMoreFragmentModuleParam, atHomeComponentImpl.providePreferenceProvider, atHomeComponentImpl.provideResourceProvider, atHomeComponentImpl.provideAuthenticationManagerProvider, atHomeComponentImpl.atHomeGuestDataProvider);
            this.provideOnHyperlinkClickListenerProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideOnHyperlinkClickListenerFactory.create(atHomeMoreFragmentModuleParam));
            this.provideDclRouterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideDclRouterFactory.create(atHomeMoreFragmentModuleParam, this.atHomeComponentImpl.providePreferenceProvider));
            this.provideNavigationExecutorProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideNavigationExecutorFactory.create(atHomeMoreFragmentModuleParam));
            Provider<AccountSettingListener> provider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory.create(atHomeMoreFragmentModuleParam));
            this.provideAccountSettingListenerProvider = provider;
            Provider<MoreDataManager> provider2 = this.provideMoreDataManagerProvider;
            AtHomeComponentImpl atHomeComponentImpl2 = this.atHomeComponentImpl;
            AtHomeMoreViewModel_Factory atHomeMoreViewModel_FactoryCreate = AtHomeMoreViewModel_Factory.create(provider2, atHomeComponentImpl2.provideAuthenticationManagerProvider, atHomeComponentImpl2.atHomeAnalyticsProvider, atHomeComponentImpl2.provideProfileManagerProvider, this.provideOnHyperlinkClickListenerProvider, atHomeComponentImpl2.provideResourceProvider, this.provideDclRouterProvider, this.provideNavigationExecutorProvider, provider, atHomeComponentImpl2.atHomeGuestDataProvider, atHomeComponentImpl2.provideGtmConfigProvider, atHomeComponentImpl2.providePreferenceProvider, AdobeIdentityHelper_Factory.create());
            this.atHomeMoreViewModelProvider = atHomeMoreViewModel_FactoryCreate;
            DclViewModelFactory_Factory dclViewModelFactory_FactoryCreate = DclViewModelFactory_Factory.create(atHomeMoreViewModel_FactoryCreate);
            this.dclViewModelFactoryProvider = dclViewModelFactory_FactoryCreate;
            Provider<ListItemCtaDA.ActionsListener> provider3 = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory.create(atHomeMoreFragmentModuleParam, dclViewModelFactory_FactoryCreate));
            this.provideListItemCtaDelegateAdapterActionListenerProvider = provider3;
            this.provideListItemCtaDelegateAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory.create(atHomeMoreFragmentModuleParam, provider3));
            Provider<FeaturedListItemCtaDA.ActionsListener> provider4 = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideFeaturedListItemDelegateActionsListenerFactory.create(atHomeMoreFragmentModuleParam));
            this.provideFeaturedListItemDelegateActionsListenerProvider = provider4;
            this.provideFeaturedListItemCtaSectionDelegateAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideFeaturedListItemCtaSectionDelegateAdapterFactory.create(atHomeMoreFragmentModuleParam, provider4));
            this.provideListItemDividerDelegateAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideListItemDividerDelegateAdapterFactory.create(atHomeMoreFragmentModuleParam));
            Provider<BorderedWhiteButtonDA.ActionsListener> provider5 = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory.create(atHomeMoreFragmentModuleParam));
            this.provideSignOutItemDelegateActionsListenerProvider = provider5;
            this.provideSignOutItemDelegateAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory.create(atHomeMoreFragmentModuleParam, provider5));
            this.provideInformationProfileSectionDelegateAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideInformationProfileSectionDelegateAdapterFactory.create(atHomeMoreFragmentModuleParam));
            MapFactory<Integer, DelegateAdapter<?, ?>> mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder = namedMapOfIntegerAndDelegateAdapterOfAndBuilder(atHomeMoreFragmentModuleParam);
            this.namedMapOfIntegerAndDelegateAdapterOfAndProvider = mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder;
            this.provideMoreAdapterProvider = DoubleCheck.provider(AtHomeMoreFragmentModule_ProvideMoreAdapterFactory.create(atHomeMoreFragmentModuleParam, mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder));
        }

        MapFactory<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAndBuilder(AtHomeMoreFragmentModule atHomeMoreFragmentModuleParam) {
            MapFactory.Builder builder = MapFactory.builder(5);
            builder.put(100, this.provideListItemCtaDelegateAdapterProvider);
            builder.put(102, this.provideFeaturedListItemCtaSectionDelegateAdapterProvider);
            builder.put(103, this.provideListItemDividerDelegateAdapterProvider);
            builder.put(104, this.provideSignOutItemDelegateAdapterProvider);
            builder.put(105, this.provideInformationProfileSectionDelegateAdapterProvider);
            return builder.build();
        }

        @Override // com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentSubComponent
        public void inject(AtHomeMoreFragment moreFragment) {
            injectAtHomeMoreFragment(moreFragment);
        }

        private AtHomeMoreFragment injectAtHomeMoreFragment(AtHomeMoreFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, this.atHomeComponentImpl.bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.atHomeComponentImpl.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.atHomeComponentImpl.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, this.atHomeComponentImpl.appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeComponentImpl.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance, (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.atHomeComponentImpl.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.atHomeComponentImpl.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance, this.atHomeComponentImpl.fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance, this.atHomeComponentImpl.reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance, this.atHomeComponentImpl.olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance, this.atHomeComponentImpl.workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance, this.atHomeComponentImpl.atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance, this.atHomeComponentImpl.atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance, (DCLPresentationDelegate) this.atHomeComponentImpl.provideDCLPresentationDelegateProvider.get());
            AtHomeMoreFragment_MembersInjector.injectMoreAdapter(instance, (DclBaseAdapter) this.provideMoreAdapterProvider.get());
            AtHomeMoreFragment_MembersInjector.injectMoreViewModelFactory(instance, dclViewModelFactoryOfAtHomeMoreViewModel());
            AtHomeMoreFragment_MembersInjector.injectEwcsFetchConsentTokenTriggerUseCase(instance, this.atHomeComponentImpl.provideEwcsFetchConsentTokenTriggerUseCase());
            return instance;
        }
    }

    private static final class AtHomePreferenceCenterFragmentSubComponentImpl implements AtHomePreferenceCenterFragmentSubComponent {
        private final AtHomeComponentImpl atHomeComponentImpl;
        private final AtHomePreferenceCenterFragmentSubComponentImpl atHomePreferenceCenterFragmentSubComponentImpl = this;
        Provider<AtHomePreferenceCenterViewModel> atHomePreferenceCenterViewModelProvider;
        Provider<Map<Integer, DelegateAdapter<?, ?>>> namedMapOfIntegerAndDelegateAdapterOfAndProvider;
        Provider<CommonLottieViewDA.CloseButtonListener> provideCloseButtonListenerProvider;
        Provider<DelegateAdapter<?, ?>> provideListItemDividerDelegateAdapterProvider;
        Provider<DelegateAdapter<?, ?>> provideLoaderViewDelegateAdapterProvider;
        Provider<AtHomePreferenceCenterAdapter> providePreferenceCenterAdapterProvider;
        Provider<PreferenceCenterDataManager> providePreferenceCenterDataManagerProvider;
        Provider<DelegateAdapter<?, ?>> providePreferenceCenterDescriptionDelegateAdapterProvider;
        Provider<DelegateAdapter<?, ?>> providePreferenceCenterHeaderDelegateAdapterProvider;
        Provider<DelegateAdapter<?, ?>> providePreferenceCenterTitleDelegateAdapterProvider;
        Provider<ToggleViewDA.ToggleListener> provideToggleViewDelegateActionsListenerProvider;
        Provider<DelegateAdapter<?, ?>> provideToggleViewDelegateAdapterProvider;

        AtHomePreferenceCenterFragmentSubComponentImpl(AtHomeComponentImpl atHomeComponentImpl, AtHomePreferenceCenterModule atHomePreferenceCenterModuleParam) {
            this.atHomeComponentImpl = atHomeComponentImpl;
            initialize(atHomePreferenceCenterModuleParam);
        }

        DclViewModelFactory<AtHomePreferenceCenterViewModel> dclViewModelFactoryOfAtHomePreferenceCenterViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.atHomePreferenceCenterViewModelProvider));
        }

        private void initialize(final AtHomePreferenceCenterModule atHomePreferenceCenterModuleParam) {
            Provider<CommonLottieViewDA.CloseButtonListener> provider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory.create(atHomePreferenceCenterModuleParam));
            this.provideCloseButtonListenerProvider = provider;
            this.providePreferenceCenterHeaderDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam, provider));
            this.providePreferenceCenterTitleDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvidePreferenceCenterTitleDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam));
            this.providePreferenceCenterDescriptionDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvidePreferenceCenterDescriptionDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam));
            Provider<ToggleViewDA.ToggleListener> provider2 = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory.create(atHomePreferenceCenterModuleParam));
            this.provideToggleViewDelegateActionsListenerProvider = provider2;
            this.provideToggleViewDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvideToggleViewDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam, provider2));
            this.provideLoaderViewDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvideLoaderViewDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam));
            this.provideListItemDividerDelegateAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvideListItemDividerDelegateAdapterFactory.create(atHomePreferenceCenterModuleParam));
            MapFactory<Integer, DelegateAdapter<?, ?>> mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder = namedMapOfIntegerAndDelegateAdapterOfAndBuilder(atHomePreferenceCenterModuleParam);
            this.namedMapOfIntegerAndDelegateAdapterOfAndProvider = mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder;
            this.providePreferenceCenterAdapterProvider = DoubleCheck.provider(AtHomePreferenceCenterModule_ProvidePreferenceCenterAdapterFactory.create(atHomePreferenceCenterModuleParam, mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder));
            AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory atHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactoryCreate = AtHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactory.create(atHomePreferenceCenterModuleParam, this.atHomeComponentImpl.provideResourceProvider);
            this.providePreferenceCenterDataManagerProvider = atHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactoryCreate;
            AtHomeComponentImpl atHomeComponentImpl = this.atHomeComponentImpl;
            this.atHomePreferenceCenterViewModelProvider = AtHomePreferenceCenterViewModel_Factory.create(atHomePreferenceCenterModule_ProvidePreferenceCenterDataManagerFactoryCreate, atHomeComponentImpl.universalNotificationWrapperProvider, atHomeComponentImpl.provideUMManagerProvider, atHomeComponentImpl.provideResourceProvider, atHomeComponentImpl.atHomeAnalyticsProvider);
        }

        MapFactory<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAndBuilder(AtHomePreferenceCenterModule atHomePreferenceCenterModuleParam) {
            MapFactory.Builder builder = MapFactory.builder(6);
            builder.put(106, this.providePreferenceCenterHeaderDelegateAdapterProvider);
            builder.put(108, this.providePreferenceCenterTitleDelegateAdapterProvider);
            builder.put(109, this.providePreferenceCenterDescriptionDelegateAdapterProvider);
            builder.put(107, this.provideToggleViewDelegateAdapterProvider);
            builder.put(110, this.provideLoaderViewDelegateAdapterProvider);
            builder.put(103, this.provideListItemDividerDelegateAdapterProvider);
            return builder.build();
        }

        @Override // com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterFragmentSubComponent
        public void inject(AtHomePreferenceCenterFragment preferenceCenterFragment) {
            injectAtHomePreferenceCenterFragment(preferenceCenterFragment);
        }

        private AtHomePreferenceCenterFragment injectAtHomePreferenceCenterFragment(AtHomePreferenceCenterFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, this.atHomeComponentImpl.bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.atHomeComponentImpl.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.atHomeComponentImpl.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.atHomeComponentImpl.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, this.atHomeComponentImpl.appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeComponentImpl.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance, (ProfileManager) this.atHomeComponentImpl.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.atHomeComponentImpl.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.atHomeComponentImpl.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance, this.atHomeComponentImpl.fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.atHomeComponentImpl.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance, this.atHomeComponentImpl.reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance, this.atHomeComponentImpl.olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance, this.atHomeComponentImpl.workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance, this.atHomeComponentImpl.atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance, this.atHomeComponentImpl.atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance, (DCLPresentationDelegate) this.atHomeComponentImpl.provideDCLPresentationDelegateProvider.get());
            AtHomePreferenceCenterFragment_MembersInjector.injectPreferenceCenterAdapter(instance, (AtHomePreferenceCenterAdapter) this.providePreferenceCenterAdapterProvider.get());
            AtHomePreferenceCenterFragment_MembersInjector.injectPreferenceCenterViewModelFactory(instance, dclViewModelFactoryOfAtHomePreferenceCenterViewModel());
            return instance;
        }
    }

    private static final class AtHomeComponentImpl implements AtHomeComponent {
        Provider<AESDecryptionHandler> aESDecryptionHandlerProvider;
        Provider<ActionManager> actionManagerProvider;
        Provider<AddStateroomHeaderInterceptor> addStateroomHeaderInterceptorProvider;
        Provider<AdobeNotificationHelper> adobeNotificationHelperProvider;
        Provider<AdobeNotificationTrackingHelper> adobeNotificationTrackingHelperProvider;
        private final AnalyticsModule analyticsModule;
        Provider<ApiHeaderProvider> apiHeaderProvider;
        private final ApplicationModule applicationModule;
        Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
        Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider;
        private final AtHomeComponentImpl atHomeComponentImpl = this;
        Provider<AtHomeGuestData> atHomeGuestDataProvider;
        Provider<AtHomeMagicBandGuideAnalytics> atHomeMagicBandGuideAnalyticsProvider;
        Provider<AtHomeMagicBandGuideRemoteSource> atHomeMagicBandGuideRemoteSourceProvider;
        Provider<AtHomeMagicBandGuideRepository> atHomeMagicBandGuideRepositoryProvider;
        Provider<AtHomeMagicBandGuideViewModel> atHomeMagicBandGuideViewModelProvider;
        private final AtHomeModule atHomeModule;
        Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider;
        Provider<AtHomeNotificationsManager> atHomeNotificationsManagerProvider;
        Provider<AtHomeOneTrustProfileSyncDelegate> atHomeOneTrustProfileSyncDelegateProvider;
        Provider<AtHomeToOnboardDataBinder> atHomeToOnboardDataBinderProvider;
        Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;
        Provider<AuthenticationAnalyticsHelper> authenticationAnalyticsHelperProvider;
        Provider<AuthenticationApiClient> authenticationApiClientProvider;
        Provider<AuthenticatorHandler> authenticatorHandlerProvider;
        Provider<ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent.Factory> avatarSelectorFragmentSubcomponentFactoryProvider;
        Provider<BrazeManager> brazeManagerProvider;
        Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
        Provider<CastAsGuestApiClientImpl> castAsGuestApiClientImplProvider;
        Provider<CastAsGuestManagerImpl> castAsGuestManagerImplProvider;
        Provider<CheckAuthPresenter> checkAuthPresenterProvider;
        Provider<ConfigurationManager> configurationManagerProvider;
        Provider<ConsentTokenStorage> consentTokenStorageProvider;
        private final DCLProfileModule dCLProfileModule;
        Provider<DclApiClientHelper> dclApiClientHelperProvider;
        private final DclCommonsModule dclCommonsModule;
        Provider<DclCrashHelper> dclCrashHelperProvider;
        Provider<DclDataStorageImpl> dclDataStorageImplProvider;
        Provider<DclGuestManager> dclGuestManagerProvider;
        Provider<DclSettings> dclSettingsProvider;
        Provider<DclSubscriptionListsListener> dclSubscriptionListsListenerProvider;
        Provider<DclUnifyMessagingImpl> dclUnifyMessagingImplProvider;
        Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;
        Provider<DeepLinkManagerImpl> deepLinkManagerImplProvider;
        Provider<DisneyAccountManager> disneyAccountManagerProvider;
        Provider<EwcsConsentTokenFetcher> ewcsConsentTokenFetcherProvider;
        Provider<EwcsIntegrationAnalytics> ewcsIntegrationAnalyticsProvider;
        Provider<EwcsIntegrationCoordinator> ewcsIntegrationCoordinatorProvider;
        Provider<VendomaticWorker.Factory> factoryProvider;
        Provider<FcmTokenData> fcmTokenDataProvider;
        private final FlutterModule flutterModule;
        Provider<GuestData> guestDataProvider;
        Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider;
        Provider<ItemStateroomsRepository> itemStateroomsRepositoryProvider;
        Provider<KeyStoreHelper> keyStoreHelperProvider;
        Provider<LoginAnalytics> loginAnalyticsProvider;
        Provider<MagicBandHalfStackViewModel> magicBandHalfStackViewModelProvider;
        Provider<ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent.Factory> membershipsAndPassesFragmentSubcomponentFactoryProvider;
        Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
        Provider<NetworkPreferences> networkPreferencesProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<OAuthApiClient> oAuthApiClientProvider;
        Provider<Optional<ReachabilityUrlSecretConfig>> optionalOfReachabilityUrlSecretConfigProvider;
        Provider<PaymentApiClientImpl> paymentApiClientImplProvider;
        Provider<ProfileAuthenticationManager> profileAuthenticationManagerProvider;
        Provider<ProfileEventHandler> profileEventHandlerProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent.Factory> profileFoundationActivitySubcomponentFactoryProvider;
        Provider<ProfileManagerAsyncApiCallsImpl> profileManagerAsyncApiCallsImplProvider;
        Provider<ProfileManagerImpl> profileManagerImplProvider;
        Provider<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProviderImplProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent.Factory> profileSecondLevelActivitySubcomponentFactoryProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent.Factory> profileStackActivitySubcomponentFactoryProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent.Factory> profileViewActivitySubcomponentFactoryProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent.Factory> profileViewFragmentSubcomponentFactoryProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent.Factory> profileWalletIdActivitySubcomponentFactoryProvider;
        Provider<ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent.Factory> profileWalletIdFragmentSubcomponentFactoryProvider;
        Provider<APIRepoImplementation> provideAPIRepoImplementationProvider;
        Provider<APIRepo> provideAPIRepoProvider;
        Provider<AdobeAnalyticsHelper> provideAdobeAnalyticsHelperProvider;
        Provider<AffiliationsCache> provideAffiliationsCacheProvider;
        Provider<AnalyticsHelper> provideAnalyticsHelperProvider;
        Provider<SharedPreferences> provideApiHeaderProviderPreferencesProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AtHomeApiClient> provideAtHomeApiClientProvider;
        Provider<ContentRemoteSource> provideAtHomeContentRemoteSourceProvider;
        Provider<ContentRepository> provideAtHomeContentRepositoryProvider;
        Provider<ExploreRemoteSource> provideAtHomeExploreRemoteSourceProvider;
        Provider<ExploreRepository> provideAtHomeExploreRepositoryProvider;
        Provider<SharedPreferences> provideAtHomeGuestDataPreferencesProvider;
        Provider<SharedPreferences> provideAtHomeToOnboardPreferencesProvider;
        Provider<AuthConfig> provideAuthenticationConfigProvider;
        Provider<AuthenticationDataProvider> provideAuthenticationDataProvider;
        Provider<AuthEnvironment> provideAuthenticationEnvironmentProvider;
        Provider<AuthenticationManager> provideAuthenticationManagerProvider;
        Provider<Bus> provideBusProvider;
        Provider<CastAsGuestApiClient> provideCastAsGuestApiClientProvider;
        Provider<CastAsGuestManager> provideCastAsGuestManagerProvider;
        Provider<CommonsEnvironment> provideCommonsEnvironmentProvider;
        Provider<ConnectivityManager> provideConnectivityManagerProvider;
        Provider<ConsentTokenProvider> provideConsentTokenProvider;
        Provider<SharedPreferences> provideConsentTokenStoragePreferencesProvider;
        Provider<CoroutineDispatcherProvider> provideCoroutineDispatcherProvider;
        Provider<CryptoSecurityUtils> provideCryptoSecurityUtilsProvider;
        Provider<DCLPresentationDelegate> provideDCLPresentationDelegateProvider;
        Provider<SharedPreferences> provideDclDataStoragePreferencesProvider;
        Provider<DclRouter> provideDclRouterProvider;
        Provider<SharedPreferences> provideDclSettingsPreferencesProvider;
        Provider<DclUnifyMessaging> provideDclUnifyMessagingProvider;
        Provider<DebugProxyInstaller> provideDebugProxyInstallerProvider;
        Provider<Decoder> provideDecoderProvider;
        Provider<DecryptionHandler> provideDecryptionHandlerProvider;
        Provider<DeepLinkConfig> provideDeepLinkConfigProvider;
        Provider<DeepLinkManager> provideDeepLinkManagerProvider;
        Provider<CoroutineDispatcher> provideDefaultCoroutineDispatcherProvider;
        Provider<DeepLinkNavigationProvider> provideDefaultNavigationProvider;
        Provider<DisneyLocale> provideDisneyLocaleProvider;
        Provider<VendomaticErrorConfigEnvironment> provideErrorConfigProvider;
        Provider<SharedPreferences> provideGcmTokenPreferencesProvider;
        Provider<GsonBuilder> provideGsonBuilderProvider;
        Provider<Gson> provideGsonProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<SharedPreferences> provideGtmConfigSharedPreferencesProvider;
        Provider<SharedPreferences> provideGuestDataPreferencesProvider;
        Provider<HttpApiClient> provideHttpApiClientProvider;
        Provider<IBraze> provideIBrazeProvider;
        Provider<CoroutineDispatcher> provideIODispatcherProvider;
        Provider<InvocationCache> provideInvocationCacheProvider;
        Provider<InvocationCallableFactory> provideInvocationCallableFactoryProvider;
        Provider<KeyGenParameterSpec> provideKeyGenParameterSpecProvider;
        Provider<KeyStore> provideKeyStoreProvider;
        Provider<LightBoxSessionManager> provideLightBoxSessionManagerProvider;
        Provider<LightBoxSession> provideLightBoxSessionProvider;
        Provider<SharedPreferences> provideNetworkPreferencesProvider;
        Provider<AuthenticationListener> provideNotificationAuthenticationListenerProvider;
        Provider<OAuthNotifier> provideOAuthNotifierProvider;
        Provider<Cache> provideOkHttpCacheProvider;
        Provider<OneTrustHelper> provideOneTrustHelperProvider;
        Provider<OneTrustProfileSyncDelegateHolder> provideOneTrustProfileSyncDelegateHolderProvider;
        Provider<PastVoyageItemDao> providePastReservationItemDaoProvider;
        Provider<PaymentApiClient> providePaymentApiClientProvider;
        Provider<AtHomeConfigPreference> providePreferenceProvider;
        Provider<ProfileEnvironment> provideProfileEnvironmentProvider;
        Provider<ProfileManagerAsyncApiCalls> provideProfileManagerAsyncApiCallsProvider;
        Provider<ProfileManager> provideProfileManagerProvider;
        Provider<ProfileNewRelicLogger> provideProfileNewRelicLoggerProvider;
        Provider<ProfileOneIdNewRelicLogger> provideProfileOneIdNewRelicLoggerProvider;
        Provider<ProfilePluginProvider> provideProfilePluginProvider;
        Provider<SharedPreferences> provideProxyConfigurationsPreferencesProvider;
        Provider<ProxyFactory> provideProxyFactoryProvider;
        Provider<ReachabilityMonitor> provideReachabilityMonitorProvider;
        Provider<List<Interceptor>> provideRequestInterceptorsProvider;
        Provider<ReservationInterface> provideReservationManagerProvider;
        Provider<ResourceProvider> provideResourceProvider;
        Provider<Settings> provideSettingsProvider;
        Provider<SharedPreferences> provideSharedPreferencesProvider;
        Provider<StickyEventBus> provideStickyBusProvider;
        Provider<TagManager> provideTagManagerProvider;
        Provider<UMNotificationSyncHelper> provideUMBrazeSyncHelperProvider;
        Provider<UmEnvironment> provideUMEnvironment$dcl_athome_releaseProvider;
        Provider<UMManager> provideUMManagerProvider;
        Provider<UmConfiguration> provideUmConfigurationProvider;
        Provider<UnauthorizedHelper> provideUnauthorizedHelperProvider;
        Provider<UserApiClient> provideUserApiClientProvider;
        Provider<UserDataStorage> provideUserDataStorageProvider;
        Provider<VendomaticConfigEnvironment> provideVendoConfigEnvironmentProvider;
        Provider<ViewModelProvider.Factory> provideViewModelFactoryProvider;
        Provider<SharedPreferences> provideVoyageShipDataPreferencesProvider;
        Provider<WalletWebAnalytics> provideWalletWebAnalyticsProvider;
        Provider<WifiManager> provideWifiManagerProvider;
        Provider<AvatarSorter> providesAvatarSorterProvider;
        Provider<FlutterEngineManager> providesFlutterEngineManagerProvider;
        Provider<ItemStateroomDao> providesItemStateroomDaoProvider;
        Provider<LightBoxNavigator> providesLightBoxNavigatorProvider;
        Provider<LinksDao> providesLinkDaoProvider;
        Provider<Navigator.NavigationListener> providesNavigationListenerProvider;
        Provider<ProfileConfiguration> providesProfileConfigurationProvider;
        Provider<ProfileNavigationListener> providesProfileNavigationListenerProvider;
        Provider<ResAssetDao> providesResAssetDaoProvider;
        Provider<ResProfileDao> providesResProfileDaoProvider;
        Provider<ReservationItemDao> providesReservationItemDaoProvider;
        Provider<LabelsDao> providesReservationListLabelsProvider;
        Provider<ReservationsDatabase> providesReservationsDatabaseProvider;
        Provider<Time> providesTimeProvider;
        Provider<ProxyConfigurations> proxyConfigurationsProvider;
        Provider<ReachabilityUrlProvider> reachabilityUrlProvider;
        Provider<ReinitOneTrustWithCountryUseCase> reinitOneTrustWithCountryUseCaseProvider;
        Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;
        Provider<RequestIdentifiersInterceptor> requestIdentifiersInterceptorProvider;
        Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;
        Provider<ReservationPresenter> reservationPresenterProvider;
        Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider;
        private final ReservationsRepositoryModule reservationsRepositoryModule;
        Provider<ReservationsRepository> reservationsRepositoryProvider;
        Provider<ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent.Factory> residencyVerificationActivitySubcomponentFactoryProvider;
        Provider<ResourceProviderImpl> resourceProviderImplProvider;
        Provider<ResponseErrorHelper> responseErrorHelperProvider;
        Provider<ResponseErrorInterceptor> responseErrorInterceptorProvider;
        Provider<RetrofitHelper> retrofitHelperProvider;
        Provider<SettingsBackedAuthEnvironment> settingsBackedAuthEnvironmentProvider;
        Provider<SettingsBackedEnvironment> settingsBackedEnvironmentProvider;
        Provider<ShipValidationInterceptor> shipValidationInterceptorProvider;
        Provider<Template45PageViewModel> template45PageViewModelProvider;
        Provider<UMManagerImpl> uMManagerImplProvider;
        Provider<UnauthorizedInterceptor> unauthorizedInterceptorProvider;
        Provider<UniversalNotificationWrapper> universalNotificationWrapperProvider;
        Provider<UserApiClientImpl> userApiClientImplProvider;
        Provider<UserMinimumProfileProvider> userMinimumProfileProvider;
        Provider<VoyageNumberHeaderInterceptor> voyageNumberHeaderInterceptorProvider;
        Provider<VoyageShipData> voyageShipDataProvider;

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(DashboardGiftsDelegate dashboardGiftsDelegate) {
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(Settings settings) {
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(FcmTokenData fcmTokenData) {
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(GtmConfig gtmConfig) {
        }

        AtHomeComponentImpl(ApplicationModule applicationModuleParam, DCLProfileModule dCLProfileModuleParam, DclCommonsModule dclCommonsModuleParam, ProfileUIModule profileUIModuleParam, NotificationModule notificationModuleParam, AnalyticsModule analyticsModuleParam, ReservationsRepositoryModule reservationsRepositoryModuleParam, AtHomeModule atHomeModuleParam, FlutterModule flutterModuleParam, DclNetworkModule dclNetworkModuleParam, EWCSModule eWCSModuleParam) {
            this.analyticsModule = analyticsModuleParam;
            this.dclCommonsModule = dclCommonsModuleParam;
            this.applicationModule = applicationModuleParam;
            this.atHomeModule = atHomeModuleParam;
            this.flutterModule = flutterModuleParam;
            this.dCLProfileModule = dCLProfileModuleParam;
            this.reservationsRepositoryModule = reservationsRepositoryModuleParam;
            initialize(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize2(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize3(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize4(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize5(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize6(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize7(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize8(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
            initialize9(applicationModuleParam, dCLProfileModuleParam, dclCommonsModuleParam, profileUIModuleParam, notificationModuleParam, analyticsModuleParam, reservationsRepositoryModuleParam, atHomeModuleParam, flutterModuleParam, dclNetworkModuleParam, eWCSModuleParam);
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(AtHomeMagicBandGuideViewModel.class, this.atHomeMagicBandGuideViewModelProvider, MagicBandHalfStackViewModel.class, this.magicBandHalfStackViewModelProvider);
        }

        AtHomeMagicBandViewModelFactory atHomeMagicBandViewModelFactory() {
            return new AtHomeMagicBandViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        NewRelicAnalyticsHelper newRelicAnalyticsHelper() {
            return new NewRelicAnalyticsHelper(ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
        }

        AppMetricsHelper appMetricsHelper() {
            return DclCommonsModule_ProvideAppMetricsHelperFactory.provideAppMetricsHelper(this.dclCommonsModule, newRelicAnalyticsHelper());
        }

        BannerHelper bannerHelper() {
            return new BannerHelper(AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.provideAdobeAnalyticsHelper(this.analyticsModule), appMetricsHelper(), getApiHeaderProvider(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
        }

        SharedPreferences namedSharedPreferences() {
            return DclCommonsModule_ProvideGcmTokenPreferencesFactory.provideGcmTokenPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule), (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get());
        }

        FcmTokenData fcmTokenData() {
            return new FcmTokenData(namedSharedPreferences());
        }

        SharedPreferences namedSharedPreferences2() {
            return AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory.provideAtHomeGuestDataPreferences(this.atHomeModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule), (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get());
        }

        AtHomeGuestData atHomeGuestData() {
            return new AtHomeGuestData(namedSharedPreferences2(), (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
        }

        ProfileEventHandler profileEventHandler() {
            return new ProfileEventHandler((ProfileManager) this.provideProfileManagerProvider.get(), (UserApiClient) this.provideUserApiClientProvider.get(), (UserDataStorage) this.provideUserDataStorageProvider.get());
        }

        AtHomeAnalyticsUtils atHomeAnalyticsUtils() {
            return new AtHomeAnalyticsUtils(getReservationsRepository());
        }

        AtHomeFoundationBaseActivityViewModelFactory atHomeFoundationBaseActivityViewModelFactory() {
            return new AtHomeFoundationBaseActivityViewModelFactory((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (AtHomeToOnboardDataBinder) this.atHomeToOnboardDataBinderProvider.get(), atHomeGuestData(), profileEventHandler(), (LightBoxSessionManager) this.provideLightBoxSessionManagerProvider.get(), atHomeAnalyticsUtils(), provideReinitOneTrustWithCountryUseCase());
        }

        AtHomeStackBaseActivityViewModelFactory atHomeStackBaseActivityViewModelFactory() {
            return new AtHomeStackBaseActivityViewModelFactory((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), atHomeGuestData(), profileEventHandler(), (LightBoxSessionManager) this.provideLightBoxSessionManagerProvider.get(), atHomeAnalyticsUtils());
        }

        NotificationManagerCompat notificationManagerCompat() {
            return DclCommonsModule_ProvideNotificationManagerCompatFactory.provideNotificationManagerCompat(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        SharedPreferences namedSharedPreferences3() {
            return DclCommonsModule_ProvideNotificationPermissionPreferencesFactory.provideNotificationPermissionPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        NotificationsPermissionHelper notificationsPermissionHelper() {
            return new NotificationsPermissionHelper(notificationManagerCompat(), namedSharedPreferences3());
        }

        ReservationListViewModelFactory reservationListViewModelFactory() {
            return new ReservationListViewModelFactory(getReservationsRepository(), notificationsPermissionHelper(), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get(), (AtHomeToOnboardDataBinder) this.atHomeToOnboardDataBinderProvider.get(), (GtmConfig) this.provideGtmConfigProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), new AdobeIdentityHelper(), atHomeGuestData(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        }

        BottomNavigationAnalytics bottomNavigationAnalytics() {
            return new BottomNavigationAnalytics((AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        }

        AuthTokenStore authTokenStore() {
            return new AuthTokenStore((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        }

        AtHomeFoundationActivityViewModelFactory atHomeFoundationActivityViewModelFactory() {
            return new AtHomeFoundationActivityViewModelFactory(bottomNavigationAnalytics(), authTokenStore(), (CoroutineDispatcher) this.provideDefaultCoroutineDispatcherProvider.get());
        }

        FolioGjeRemoteSource folioGjeRemoteSource() {
            return new FolioGjeRemoteSource((AtHomeApiClient) this.provideAtHomeApiClientProvider.get());
        }

        FolioGjeRepository folioGjeRepository() {
            return new FolioGjeRepository(folioGjeRemoteSource());
        }

        AtHomeFolioViewModelFactory atHomeFolioViewModelFactory() {
            return new AtHomeFolioViewModelFactory(folioGjeRepository(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (CoroutineDispatcher) this.provideDefaultCoroutineDispatcherProvider.get());
        }

        FlutterUtils flutterUtils() {
            return FlutterModule_ProvideFlutterUtilsFactory.provideFlutterUtils(this.flutterModule, provideRemoteConfig(), (GtmConfig) this.provideGtmConfigProvider.get(), (GuestData) this.guestDataProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule), getApiHeaderProvider(), (CryptoSecurityUtils) this.provideCryptoSecurityUtilsProvider.get());
        }

        FlutterJsonMapper flutterJsonMapper() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvideFlutterJsonMapperFactory.provideFlutterJsonMapper(flutterModule, FlutterModule_ProvideGsonFactory.provideGson(flutterModule), flutterUtils());
        }

        AtHomeExploreEngine atHomeExploreEngine() {
            return FlutterModule_ProvidesAtHomeExploreEngineFactory.providesAtHomeExploreEngine(this.flutterModule, flutterUtils(), flutterJsonMapper());
        }

        JourneyDashboardEngine journeyDashboardEngine() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvidesDclFlutterEngineFactory.providesDclFlutterEngine(flutterModule, FlutterModule_ProvidesFlutterEngineManagerFactory.providesFlutterEngineManager(flutterModule), flutterUtils(), flutterJsonMapper());
        }

        SharedPreferences namedSharedPreferences4() {
            return DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory.provideProxyConfigurationsPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        ProxyConfigurations proxyConfigurations() {
            return new ProxyConfigurations(namedSharedPreferences4());
        }

        UserMinimumProfileProvider userMinimumProfileProvider() {
            return new UserMinimumProfileProvider((HttpApiClient) this.provideHttpApiClientProvider.get(), (ProfileEnvironment) this.provideProfileEnvironmentProvider.get(), (DisneyLocale) this.provideDisneyLocaleProvider.get(), (DisneyAccountManager) this.disneyAccountManagerProvider.get(), (AnalyticsHelper) this.provideAnalyticsHelperProvider.get(), (UserDataStorage) this.provideUserDataStorageProvider.get());
        }

        WebViewBaseViewModelFactory webViewBaseViewModelFactory() {
            return new WebViewBaseViewModelFactory((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), userMinimumProfileProvider(), authTokenStore(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
        }

        OlciViewModelFactory olciViewModelFactory() {
            return new OlciViewModelFactory(getAPIRepo(), getReservationsRepository());
        }

        WorkManager workManager() {
            return DclCommonsModule_ProvideWorkManagerFactory.provideWorkManager(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        DashboardSharedViewModelFactory dashboardSharedViewModelFactory() {
            return new DashboardSharedViewModelFactory(atHomeGuestData());
        }

        DashboardStateroomViewModelFactory dashboardStateroomViewModelFactory() {
            return new DashboardStateroomViewModelFactory((AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), getReservationsRepository(), (CoroutineDispatcher) this.provideDefaultCoroutineDispatcherProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), atHomeGuestData(), getAPIRepo(), (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
        }

        AtHomeContentViewModelFactory atHomeContentViewModelFactory() {
            return new AtHomeContentViewModelFactory((AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ContentRepository) this.provideAtHomeContentRepositoryProvider.get());
        }

        AtHomeExploreHomeViewModelFactory atHomeExploreHomeViewModelFactory() {
            return new AtHomeExploreHomeViewModelFactory((AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ExploreRepository) this.provideAtHomeExploreRepositoryProvider.get());
        }

        DclViewModelFactory<Template45PageViewModel> dclViewModelFactoryOfTemplate45PageViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.template45PageViewModelProvider));
        }

        DclViewModelFactory<AtHomeCategoryViewModel> dclViewModelFactoryOfAtHomeCategoryViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(AtHomeCategoryViewModel_Factory.create()));
        }

        MyPlansEmptyStateViewModelFactory myPlansEmptyStateViewModelFactory() {
            return new MyPlansEmptyStateViewModelFactory(getAPIRepo(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), atHomeGuestData(), (AtHomeConfigPreference) this.providePreferenceProvider.get());
        }

        ConfigApiClient configApiClient() {
            return new ConfigApiClient((GtmConfig) this.provideGtmConfigProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
        }

        SharedPreferences namedSharedPreferences5() {
            return DclCommonsModule_ProvideNetworkPreferencesFactory.provideNetworkPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        NetworkPreferences networkPreferences() {
            return new NetworkPreferences(namedSharedPreferences5());
        }

        OAuthApiClient oAuthApiClient() {
            return new OAuthApiClient((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), (HttpApiClient) this.provideHttpApiClientProvider.get(), (AuthConfig) this.provideAuthenticationConfigProvider.get());
        }

        ItemStateroomDao itemStateroomDao() {
            return ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory.providesItemStateroomDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        ItemStateroomLocalDataSource itemStateroomLocalDataSource() {
            return new ItemStateroomLocalDataSource(itemStateroomDao());
        }

        ItemStateroomsRepository itemStateroomsRepository() {
            return new ItemStateroomsRepository(itemStateroomLocalDataSource());
        }

        DclApiClientHelper dclApiClientHelper() {
            return new DclApiClientHelper(oAuthApiClient(), (HttpApiClient) this.provideHttpApiClientProvider.get(), itemStateroomsRepository(), DCLProfileModule_ProvideIODispatcherFactory.provideIODispatcher(this.dCLProfileModule), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
        }

        RequestMetricsAnalytics requestMetricsAnalytics() {
            return new RequestMetricsAnalytics(appMetricsHelper());
        }

        APIRepoImplementation aPIRepoImplementation() {
            return DCLProfileModule_ProvideAPIRepoImplementationFactory.provideAPIRepoImplementation(this.dCLProfileModule, dclApiClientHelper(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), getApiHeaderProvider(), requestMetricsAnalytics(), (GtmConfig) this.provideGtmConfigProvider.get(), ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule), (ResponseErrorHelper) this.responseErrorHelperProvider.get(), atHomeGuestData());
        }

        SharedPreferences namedSharedPreferences6() {
            return DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory.provideApiHeaderProviderPreferences(this.dclCommonsModule, ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule));
        }

        ReservationItemDao reservationItemDao() {
            return ReservationsRepositoryModule_ProvidesReservationItemDaoFactory.providesReservationItemDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        PastVoyageItemDao pastVoyageItemDao() {
            return ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory.providePastReservationItemDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        ResAssetDao resAssetDao() {
            return ReservationsRepositoryModule_ProvidesResAssetDaoFactory.providesResAssetDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        ResProfileDao resProfileDao() {
            return ReservationsRepositoryModule_ProvidesResProfileDaoFactory.providesResProfileDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        LinksDao linksDao() {
            return ReservationsRepositoryModule_ProvidesLinkDaoFactory.providesLinkDao(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        LabelsDao labelsDao() {
            return ReservationsRepositoryModule_ProvidesReservationListLabelsFactory.providesReservationListLabels(this.reservationsRepositoryModule, (ReservationsDatabase) this.providesReservationsDatabaseProvider.get());
        }

        ReservationsLocalDataSource reservationsLocalDataSource() {
            return new ReservationsLocalDataSource(reservationItemDao(), pastVoyageItemDao(), resAssetDao(), resProfileDao(), linksDao(), labelsDao());
        }

        Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> mapOfClassOfAndProviderOfListenableWorkerFactory() {
            return ImmutableMap.of(VendomaticWorker.class, this.factoryProvider);
        }

        AESDecryptionHandler aESDecryptionHandler() {
            return new AESDecryptionHandler(ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        DclCrashHelper dclCrashHelper() {
            return new DclCrashHelper(appMetricsHelper());
        }

        SecretConfig secretConfig() {
            return DclCommonsModule_ProvideSecretConfigFactory.provideSecretConfig(this.dclCommonsModule, ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule));
        }

        private void initialize(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            this.provideApplicationContextProvider = ApplicationModule_ProvideApplicationContextFactory.create(applicationModuleParam);
            this.provideAuthenticationConfigProvider = SingleCheck.provider(NavigationConfigModule_ProvideAuthenticationConfigFactory.create());
            Provider<Bus> provider = DoubleCheck.provider(CommonsModule_ProvideBusFactory.create());
            this.provideBusProvider = provider;
            Provider<StickyEventBus> provider2 = DoubleCheck.provider(CommonsModule_ProvideStickyBusFactory.create(provider));
            this.provideStickyBusProvider = provider2;
            this.authenticatorHandlerProvider = AuthenticatorHandler_Factory.create(provider2);
            ApplicationModule_ProvideApplicationConfigurationFactory applicationModule_ProvideApplicationConfigurationFactoryCreate = ApplicationModule_ProvideApplicationConfigurationFactory.create(applicationModuleParam);
            this.provideApplicationConfigurationProvider = applicationModule_ProvideApplicationConfigurationFactoryCreate;
            NewRelicAnalyticsHelper_Factory newRelicAnalyticsHelper_FactoryCreate = NewRelicAnalyticsHelper_Factory.create(applicationModule_ProvideApplicationConfigurationFactoryCreate);
            this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelper_FactoryCreate;
            DclCommonsModule_ProvideAppMetricsHelperFactory dclCommonsModule_ProvideAppMetricsHelperFactoryCreate = DclCommonsModule_ProvideAppMetricsHelperFactory.create(dclCommonsModuleParam, newRelicAnalyticsHelper_FactoryCreate);
            this.provideAppMetricsHelperProvider = dclCommonsModule_ProvideAppMetricsHelperFactoryCreate;
            DclCrashHelper_Factory dclCrashHelper_FactoryCreate = DclCrashHelper_Factory.create(dclCommonsModule_ProvideAppMetricsHelperFactoryCreate);
            this.dclCrashHelperProvider = dclCrashHelper_FactoryCreate;
            this.authenticationAnalyticsHelperProvider = AuthenticationAnalyticsHelper_Factory.create(dclCrashHelper_FactoryCreate);
            Provider<UserDataStorage> provider3 = DoubleCheck.provider(ProfileUIModule_ProvideUserDataStorageFactory.create(profileUIModuleParam, this.provideApplicationContextProvider));
            this.provideUserDataStorageProvider = provider3;
            this.disneyAccountManagerProvider = DoubleCheck.provider(DisneyAccountManager_Factory.create(this.provideApplicationContextProvider, this.provideAuthenticationConfigProvider, this.authenticatorHandlerProvider, this.authenticationAnalyticsHelperProvider, provider3));
            this.provideApplicationProvider = ApplicationModule_ProvideApplicationFactory.create(applicationModuleParam);
            AESDecryptionHandler_Factory aESDecryptionHandler_FactoryCreate = AESDecryptionHandler_Factory.create(this.provideApplicationContextProvider);
            this.aESDecryptionHandlerProvider = aESDecryptionHandler_FactoryCreate;
            DclCommonsModule_ProvideDecryptionHandlerFactory dclCommonsModule_ProvideDecryptionHandlerFactoryCreate = DclCommonsModule_ProvideDecryptionHandlerFactory.create(dclCommonsModuleParam, aESDecryptionHandler_FactoryCreate);
            this.provideDecryptionHandlerProvider = dclCommonsModule_ProvideDecryptionHandlerFactoryCreate;
            Provider<Settings> provider4 = SingleCheck.provider(NavigationConfigModule_ProvideSettingsFactory.create(this.provideApplicationProvider, dclCommonsModule_ProvideDecryptionHandlerFactoryCreate, this.provideApplicationConfigurationProvider));
            this.provideSettingsProvider = provider4;
            Provider<SettingsBackedAuthEnvironment> provider5 = DoubleCheck.provider(SettingsBackedAuthEnvironment_Factory.create(provider4));
            this.settingsBackedAuthEnvironmentProvider = provider5;
            this.provideAuthenticationEnvironmentProvider = SingleCheck.provider(NavigationConfigModule_ProvideAuthenticationEnvironmentFactory.create(provider5));
            Provider<Decoder> provider6 = SingleCheck.provider(NavigationConfigModule_ProvideDecoderFactory.create());
            this.provideDecoderProvider = provider6;
            Provider<HttpApiClient> provider7 = SingleCheck.provider(NavigationConfigModule_ProvideHttpApiClientFactory.create(provider6));
            this.provideHttpApiClientProvider = provider7;
            this.authenticationApiClientProvider = AuthenticationApiClient_Factory.create(provider7, this.provideAuthenticationEnvironmentProvider, this.provideAuthenticationConfigProvider);
            Provider<SettingsBackedEnvironment> provider8 = DoubleCheck.provider(SettingsBackedEnvironment_Factory.create(this.provideSettingsProvider));
            this.settingsBackedEnvironmentProvider = provider8;
            Provider<ProfileEnvironment> provider9 = SingleCheck.provider(NavigationConfigModule_ProvideProfileEnvironmentFactory.create(provider8));
            this.provideProfileEnvironmentProvider = provider9;
            Provider<ProfileOneIdNewRelicLogger> provider10 = DoubleCheck.provider(ProfileUIModule_ProvideProfileOneIdNewRelicLoggerFactory.create(profileUIModuleParam, this.dclCrashHelperProvider, provider9));
            this.provideProfileOneIdNewRelicLoggerProvider = provider10;
            this.provideLightBoxSessionProvider = DoubleCheck.provider(ProfileUIModule_ProvideLightBoxSessionFactory.create(profileUIModuleParam, this.provideApplicationContextProvider, this.provideProfileEnvironmentProvider, provider10));
        }

        private void initialize2(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            this.provideAuthenticationDataProvider = DoubleCheck.provider(ProfileUIModule_ProvideAuthenticationDataProviderFactory.create(profileUIModuleParam, this.provideLightBoxSessionProvider));
            this.provideDisneyLocaleProvider = SingleCheck.provider(NavigationConfigModule_ProvideDisneyLocaleFactory.create());
            Provider<AnalyticsHelper> provider = DoubleCheck.provider(DCLProfileModule_ProvideAnalyticsHelperFactory.create(dCLProfileModuleParam));
            this.provideAnalyticsHelperProvider = provider;
            UserMinimumProfileProvider_Factory userMinimumProfileProvider_FactoryCreate = UserMinimumProfileProvider_Factory.create(this.provideHttpApiClientProvider, this.provideProfileEnvironmentProvider, this.provideDisneyLocaleProvider, this.disneyAccountManagerProvider, provider, this.provideUserDataStorageProvider);
            this.userMinimumProfileProvider = userMinimumProfileProvider_FactoryCreate;
            ProfileAuthenticationManager_Factory profileAuthenticationManager_FactoryCreate = ProfileAuthenticationManager_Factory.create(this.provideApplicationContextProvider, this.disneyAccountManagerProvider, this.provideAuthenticationEnvironmentProvider, this.authenticationApiClientProvider, this.authenticatorHandlerProvider, this.provideAuthenticationDataProvider, userMinimumProfileProvider_FactoryCreate, this.authenticationAnalyticsHelperProvider);
            this.profileAuthenticationManagerProvider = profileAuthenticationManager_FactoryCreate;
            this.provideAuthenticationManagerProvider = DoubleCheck.provider(profileAuthenticationManager_FactoryCreate);
            Provider<InvocationCache> provider2 = SingleCheck.provider(NavigationConfigModule_ProvideInvocationCacheFactory.create());
            this.provideInvocationCacheProvider = provider2;
            Provider<InvocationCallableFactory> provider3 = SingleCheck.provider(NavigationConfigModule_ProvideInvocationCallableFactoryFactory.create(this.provideStickyBusProvider, provider2));
            this.provideInvocationCallableFactoryProvider = provider3;
            this.provideProxyFactoryProvider = SingleCheck.provider(NavigationConfigModule_ProvideProxyFactoryFactory.create(provider3));
            Provider<UmEnvironment> provider4 = SingleCheck.provider(NavigationConfigModule_ProvideUMEnvironment$dcl_athome_releaseFactory.create(this.provideSettingsProvider, this.provideApplicationProvider));
            this.provideUMEnvironment$dcl_athome_releaseProvider = provider4;
            Provider<UmConfiguration> provider5 = SingleCheck.provider(NavigationConfigModule_ProvideUmConfigurationFactory.create(provider4, this.provideApplicationContextProvider, this.provideApplicationConfigurationProvider));
            this.provideUmConfigurationProvider = provider5;
            this.configurationManagerProvider = DoubleCheck.provider(ConfigurationManager_Factory.create(this.provideApplicationProvider, provider5));
            this.dclSubscriptionListsListenerProvider = DoubleCheck.provider(DclSubscriptionListsListener_Factory.create(this.provideStickyBusProvider));
            Provider<CryptoSecurityUtils> provider6 = DoubleCheck.provider(DclCommonsModule_ProvideCryptoSecurityUtilsFactory.create(dclCommonsModuleParam, CryptoSecurityUtilsImpl_Factory.create()));
            this.provideCryptoSecurityUtilsProvider = provider6;
            DclCommonsModule_ProvideGcmTokenPreferencesFactory dclCommonsModule_ProvideGcmTokenPreferencesFactoryCreate = DclCommonsModule_ProvideGcmTokenPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, provider6);
            this.provideGcmTokenPreferencesProvider = dclCommonsModule_ProvideGcmTokenPreferencesFactoryCreate;
            FcmTokenData_Factory fcmTokenData_FactoryCreate = FcmTokenData_Factory.create(dclCommonsModule_ProvideGcmTokenPreferencesFactoryCreate);
            this.fcmTokenDataProvider = fcmTokenData_FactoryCreate;
            Provider<DclGuestManager> provider7 = DoubleCheck.provider(DclGuestManager_Factory.create(this.provideApplicationContextProvider, this.dclSubscriptionListsListenerProvider, fcmTokenData_FactoryCreate));
            this.dclGuestManagerProvider = provider7;
            Provider<DclUnifyMessagingImpl> provider8 = DoubleCheck.provider(DclUnifyMessagingImpl_Factory.create(this.configurationManagerProvider, provider7, this.provideApplicationContextProvider));
            this.dclUnifyMessagingImplProvider = provider8;
            this.provideDclUnifyMessagingProvider = DoubleCheck.provider(DCLProfileModule_ProvideDclUnifyMessagingFactory.create(dCLProfileModuleParam, provider8));
            Provider<SharedPreferences> provider9 = SingleCheck.provider(DclCommonsModule_ProvideDclDataStoragePreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider));
            this.provideDclDataStoragePreferencesProvider = provider9;
            this.dclDataStorageImplProvider = DoubleCheck.provider(DclDataStorageImpl_Factory.create(provider9));
            BrazeNewRelicAnalytics_Factory brazeNewRelicAnalytics_FactoryCreate = BrazeNewRelicAnalytics_Factory.create(this.newRelicAnalyticsHelperProvider);
            this.brazeNewRelicAnalyticsProvider = brazeNewRelicAnalytics_FactoryCreate;
            UMManagerImpl_Factory uMManagerImpl_FactoryCreate = UMManagerImpl_Factory.create(this.provideAuthenticationManagerProvider, this.provideDclUnifyMessagingProvider, this.dclDataStorageImplProvider, brazeNewRelicAnalytics_FactoryCreate, this.provideStickyBusProvider);
            this.uMManagerImplProvider = uMManagerImpl_FactoryCreate;
            this.provideUMManagerProvider = DoubleCheck.provider(DCLProfileModule_ProvideUMManagerFactory.create(dCLProfileModuleParam, this.provideProxyFactoryProvider, uMManagerImpl_FactoryCreate));
            this.oAuthApiClientProvider = OAuthApiClient_Factory.create(this.provideAuthenticationManagerProvider, this.provideHttpApiClientProvider, this.provideAuthenticationConfigProvider);
        }

        private void initialize3(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            Provider<ReservationsDatabase> provider = DoubleCheck.provider(ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory.create(reservationsRepositoryModuleParam, this.provideApplicationProvider));
            this.providesReservationsDatabaseProvider = provider;
            ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory reservationsRepositoryModule_ProvidesItemStateroomDaoFactoryCreate = ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory.create(reservationsRepositoryModuleParam, provider);
            this.providesItemStateroomDaoProvider = reservationsRepositoryModule_ProvidesItemStateroomDaoFactoryCreate;
            ItemStateroomLocalDataSource_Factory itemStateroomLocalDataSource_FactoryCreate = ItemStateroomLocalDataSource_Factory.create(reservationsRepositoryModule_ProvidesItemStateroomDaoFactoryCreate);
            this.itemStateroomLocalDataSourceProvider = itemStateroomLocalDataSource_FactoryCreate;
            this.itemStateroomsRepositoryProvider = ItemStateroomsRepository_Factory.create(itemStateroomLocalDataSource_FactoryCreate);
            this.provideIODispatcherProvider = DCLProfileModule_ProvideIODispatcherFactory.create(dCLProfileModuleParam);
            Provider<AtHomeConfigPreference> provider2 = SingleCheck.provider(NavigationConfigModule_ProvidePreferenceFactory.create(this.provideApplicationProvider, this.provideApplicationConfigurationProvider, this.provideSettingsProvider));
            this.providePreferenceProvider = provider2;
            this.dclApiClientHelperProvider = DclApiClientHelper_Factory.create(this.oAuthApiClientProvider, this.provideHttpApiClientProvider, this.itemStateroomsRepositoryProvider, this.provideIODispatcherProvider, provider2, this.provideAuthenticationManagerProvider);
            DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate = DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            this.provideApiHeaderProviderPreferencesProvider = dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate;
            this.apiHeaderProvider = ApiHeaderProvider_Factory.create(dclCommonsModule_ProvideApiHeaderProviderPreferencesFactoryCreate);
            this.provideAdobeAnalyticsHelperProvider = AnalyticsModule_ProvideAdobeAnalyticsHelperFactory.create(analyticsModuleParam);
            this.providesReservationItemDaoProvider = ReservationsRepositoryModule_ProvidesReservationItemDaoFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            this.providePastReservationItemDaoProvider = ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            this.providesResAssetDaoProvider = ReservationsRepositoryModule_ProvidesResAssetDaoFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            this.providesResProfileDaoProvider = ReservationsRepositoryModule_ProvidesResProfileDaoFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            this.providesLinkDaoProvider = ReservationsRepositoryModule_ProvidesLinkDaoFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            ReservationsRepositoryModule_ProvidesReservationListLabelsFactory reservationsRepositoryModule_ProvidesReservationListLabelsFactoryCreate = ReservationsRepositoryModule_ProvidesReservationListLabelsFactory.create(reservationsRepositoryModuleParam, this.providesReservationsDatabaseProvider);
            this.providesReservationListLabelsProvider = reservationsRepositoryModule_ProvidesReservationListLabelsFactoryCreate;
            this.reservationsLocalDataSourceProvider = ReservationsLocalDataSource_Factory.create(this.providesReservationItemDaoProvider, this.providePastReservationItemDaoProvider, this.providesResAssetDaoProvider, this.providesResProfileDaoProvider, this.providesLinkDaoProvider, reservationsRepositoryModule_ProvidesReservationListLabelsFactoryCreate);
            this.requestMetricsAnalyticsProvider = RequestMetricsAnalytics_Factory.create(this.provideAppMetricsHelperProvider);
            this.provideTagManagerProvider = DclCommonsModule_ProvideTagManagerFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            this.provideDclSettingsPreferencesProvider = DoubleCheck.provider(DclCommonsModule_ProvideDclSettingsPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider));
            Provider<SharedPreferences> provider3 = DoubleCheck.provider(DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider));
            this.provideGtmConfigSharedPreferencesProvider = provider3;
            RemoteGtmKeysRepeatingStore_Factory remoteGtmKeysRepeatingStore_FactoryCreate = RemoteGtmKeysRepeatingStore_Factory.create(provider3);
            this.remoteGtmKeysRepeatingStoreProvider = remoteGtmKeysRepeatingStore_FactoryCreate;
            Provider<DclSettings> provider4 = DoubleCheck.provider(DclSettings_Factory.create(this.provideDclSettingsPreferencesProvider, remoteGtmKeysRepeatingStore_FactoryCreate));
            this.dclSettingsProvider = provider4;
            this.provideGtmConfigProvider = DoubleCheck.provider(DclCommonsModule_ProvideGtmConfigFactory.create(dclCommonsModuleParam, this.provideTagManagerProvider, provider4, this.provideApplicationContextProvider, this.provideDecryptionHandlerProvider, this.provideAppMetricsHelperProvider, this.remoteGtmKeysRepeatingStoreProvider));
            this.responseErrorHelperProvider = DoubleCheck.provider(ResponseErrorHelper_Factory.create());
        }

        private void initialize4(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory atHomeModule_ProvideAtHomeGuestDataPreferencesFactoryCreate = AtHomeModule_ProvideAtHomeGuestDataPreferencesFactory.create(atHomeModuleParam, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider);
            this.provideAtHomeGuestDataPreferencesProvider = atHomeModule_ProvideAtHomeGuestDataPreferencesFactoryCreate;
            AtHomeGuestData_Factory atHomeGuestData_FactoryCreate = AtHomeGuestData_Factory.create(atHomeModule_ProvideAtHomeGuestDataPreferencesFactoryCreate, this.provideAuthenticationManagerProvider);
            this.atHomeGuestDataProvider = atHomeGuestData_FactoryCreate;
            DCLProfileModule_ProvideAPIRepoImplementationFactory dCLProfileModule_ProvideAPIRepoImplementationFactoryCreate = DCLProfileModule_ProvideAPIRepoImplementationFactory.create(dCLProfileModuleParam, this.dclApiClientHelperProvider, this.providePreferenceProvider, this.apiHeaderProvider, this.requestMetricsAnalyticsProvider, this.provideGtmConfigProvider, this.provideApplicationConfigurationProvider, this.responseErrorHelperProvider, atHomeGuestData_FactoryCreate);
            this.provideAPIRepoImplementationProvider = dCLProfileModule_ProvideAPIRepoImplementationFactoryCreate;
            DCLProfileModule_ProvideAPIRepoFactory dCLProfileModule_ProvideAPIRepoFactoryCreate = DCLProfileModule_ProvideAPIRepoFactory.create(dCLProfileModuleParam, this.provideProxyFactoryProvider, dCLProfileModule_ProvideAPIRepoImplementationFactoryCreate);
            this.provideAPIRepoProvider = dCLProfileModule_ProvideAPIRepoFactoryCreate;
            ReservationsRepository_Factory reservationsRepository_FactoryCreate = ReservationsRepository_Factory.create(this.reservationsLocalDataSourceProvider, dCLProfileModule_ProvideAPIRepoFactoryCreate);
            this.reservationsRepositoryProvider = reservationsRepository_FactoryCreate;
            this.atHomeAnalyticsUtilsProvider = AtHomeAnalyticsUtils_Factory.create(reservationsRepository_FactoryCreate);
            DclCommonsModule_ProvideVoyageShipDataPreferencesFactory dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate = DclCommonsModule_ProvideVoyageShipDataPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider);
            this.provideVoyageShipDataPreferencesProvider = dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate;
            Provider<VoyageShipData> provider = DoubleCheck.provider(VoyageShipData_Factory.create(dclCommonsModule_ProvideVoyageShipDataPreferencesFactoryCreate));
            this.voyageShipDataProvider = provider;
            Provider<AtHomeAnalytics> provider2 = DoubleCheck.provider(AtHomeAnalytics_Factory.create(this.provideAdobeAnalyticsHelperProvider, this.provideAuthenticationManagerProvider, this.provideAppMetricsHelperProvider, this.atHomeAnalyticsUtilsProvider, this.atHomeGuestDataProvider, provider));
            this.atHomeAnalyticsProvider = provider2;
            Provider<ReservationPresenter> provider3 = DoubleCheck.provider(DCLProfileModule_ReservationPresenterFactory.create(dCLProfileModuleParam, this.dclApiClientHelperProvider, this.providePreferenceProvider, this.apiHeaderProvider, provider2, this.requestMetricsAnalyticsProvider, this.responseErrorHelperProvider));
            this.reservationPresenterProvider = provider3;
            this.provideReservationManagerProvider = DoubleCheck.provider(DCLProfileModule_ProvideReservationManagerFactory.create(dCLProfileModuleParam, this.provideProxyFactoryProvider, provider3));
            this.checkAuthPresenterProvider = DoubleCheck.provider(DCLProfileModule_CheckAuthPresenterFactory.create(dCLProfileModuleParam, this.dclApiClientHelperProvider, this.providePreferenceProvider, this.atHomeAnalyticsProvider, this.apiHeaderProvider, this.requestMetricsAnalyticsProvider, this.responseErrorHelperProvider));
            Provider<AtHomeApiClient> provider4 = DoubleCheck.provider(AtHomeModule_ProvideAtHomeApiClientFactory.create(atHomeModuleParam, this.dclApiClientHelperProvider, this.apiHeaderProvider, this.providePreferenceProvider, this.requestMetricsAnalyticsProvider, this.provideApplicationConfigurationProvider));
            this.provideAtHomeApiClientProvider = provider4;
            AtHomeMagicBandGuideRemoteSource_Factory atHomeMagicBandGuideRemoteSource_FactoryCreate = AtHomeMagicBandGuideRemoteSource_Factory.create(provider4);
            this.atHomeMagicBandGuideRemoteSourceProvider = atHomeMagicBandGuideRemoteSource_FactoryCreate;
            this.atHomeMagicBandGuideRepositoryProvider = AtHomeMagicBandGuideRepository_Factory.create(atHomeMagicBandGuideRemoteSource_FactoryCreate);
            ResourceProviderImpl_Factory resourceProviderImpl_FactoryCreate = ResourceProviderImpl_Factory.create(this.provideApplicationContextProvider);
            this.resourceProviderImplProvider = resourceProviderImpl_FactoryCreate;
            this.provideResourceProvider = DclCommonsModule_ProvideResourceProviderFactory.create(dclCommonsModuleParam, resourceProviderImpl_FactoryCreate);
            this.atHomeMagicBandGuideAnalyticsProvider = AtHomeMagicBandGuideAnalytics_Factory.create(this.atHomeAnalyticsProvider);
            this.actionManagerProvider = ActionManager_Factory.create(DeepLinkActionManager_Factory.create(), LocalActionManager_Factory.create());
            Provider<DclRouter> provider5 = DoubleCheck.provider(AtHomeModule_ProvideDclRouterFactory.create(atHomeModuleParam, this.provideApplicationContextProvider, this.reservationsRepositoryProvider, this.provideAuthenticationManagerProvider));
            this.provideDclRouterProvider = provider5;
            this.atHomeMagicBandGuideViewModelProvider = AtHomeMagicBandGuideViewModel_Factory.create(this.atHomeMagicBandGuideRepositoryProvider, this.provideResourceProvider, this.atHomeMagicBandGuideAnalyticsProvider, this.actionManagerProvider, provider5);
            this.magicBandHalfStackViewModelProvider = MagicBandHalfStackViewModel_Factory.create(this.atHomeAnalyticsProvider);
            Provider<Time> provider6 = DoubleCheck.provider(DCLProfileModule_ProvidesTimeFactory.create(dCLProfileModuleParam));
            this.providesTimeProvider = provider6;
            UserApiClientImpl_Factory userApiClientImpl_FactoryCreate = UserApiClientImpl_Factory.create(this.oAuthApiClientProvider, this.provideHttpApiClientProvider, this.provideProfileEnvironmentProvider, provider6, this.provideAuthenticationConfigProvider, this.provideDisneyLocaleProvider, this.provideAuthenticationManagerProvider, this.provideAnalyticsHelperProvider, this.provideUserDataStorageProvider);
            this.userApiClientImplProvider = userApiClientImpl_FactoryCreate;
            this.provideUserApiClientProvider = DoubleCheck.provider(ProfileUIModule_ProvideUserApiClientFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, userApiClientImpl_FactoryCreate));
        }

        private void initialize5(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            PaymentApiClientImpl_Factory paymentApiClientImpl_FactoryCreate = PaymentApiClientImpl_Factory.create(this.oAuthApiClientProvider, this.provideProfileEnvironmentProvider);
            this.paymentApiClientImplProvider = paymentApiClientImpl_FactoryCreate;
            Provider<PaymentApiClient> provider = DoubleCheck.provider(ProfileUIModule_ProvidePaymentApiClientFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, paymentApiClientImpl_FactoryCreate));
            this.providePaymentApiClientProvider = provider;
            ProfileManagerAsyncApiCallsImpl_Factory profileManagerAsyncApiCallsImpl_FactoryCreate = ProfileManagerAsyncApiCallsImpl_Factory.create(this.provideApplicationConfigurationProvider, this.provideUserApiClientProvider, provider);
            this.profileManagerAsyncApiCallsImplProvider = profileManagerAsyncApiCallsImpl_FactoryCreate;
            this.provideProfileManagerAsyncApiCallsProvider = DoubleCheck.provider(ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, profileManagerAsyncApiCallsImpl_FactoryCreate));
            Provider<IBraze> provider2 = DoubleCheck.provider(NotificationModule_ProvideIBrazeFactory.create(notificationModuleParam, this.provideApplicationContextProvider));
            this.provideIBrazeProvider = provider2;
            this.brazeManagerProvider = DoubleCheck.provider(BrazeManager_Factory.create(provider2, this.brazeNewRelicAnalyticsProvider));
            Provider<AdobeNotificationHelper> provider3 = DoubleCheck.provider(AdobeNotificationHelper_Factory.create());
            this.adobeNotificationHelperProvider = provider3;
            this.universalNotificationWrapperProvider = DoubleCheck.provider(UniversalNotificationWrapper_Factory.create(this.provideApplicationProvider, this.brazeManagerProvider, provider3));
            Provider<CoroutineDispatcher> provider4 = DoubleCheck.provider(CommonsModule_ProvideDefaultCoroutineDispatcherFactory.create());
            this.provideDefaultCoroutineDispatcherProvider = provider4;
            this.provideUMBrazeSyncHelperProvider = DoubleCheck.provider(DCLProfileModule_ProvideUMBrazeSyncHelperFactory.create(dCLProfileModuleParam, this.uMManagerImplProvider, this.provideResourceProvider, this.universalNotificationWrapperProvider, this.dclDataStorageImplProvider, provider4));
            DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate = DclCommonsModule_ProvideAtHomeToOnboardPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider);
            this.provideAtHomeToOnboardPreferencesProvider = dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate;
            this.atHomeToOnboardDataSourceProvider = DoubleCheck.provider(AtHomeToOnboardDataSource_Factory.create(dclCommonsModule_ProvideAtHomeToOnboardPreferencesFactoryCreate));
            DelegateFactory delegateFactory = new DelegateFactory();
            this.provideProfileManagerProvider = delegateFactory;
            this.profileEventHandlerProvider = ProfileEventHandler_Factory.create(delegateFactory, this.provideUserApiClientProvider, this.provideUserDataStorageProvider);
            DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate = DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            this.provideProxyConfigurationsPreferencesProvider = dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate;
            ProxyConfigurations_Factory proxyConfigurations_FactoryCreate = ProxyConfigurations_Factory.create(dclCommonsModule_ProvideProxyConfigurationsPreferencesFactoryCreate);
            this.proxyConfigurationsProvider = proxyConfigurations_FactoryCreate;
            this.provideDebugProxyInstallerProvider = DoubleCheck.provider(DclCommonsModule_ProvideDebugProxyInstallerFactory.create(dclCommonsModuleParam, this.provideApplicationConfigurationProvider, proxyConfigurations_FactoryCreate));
            Provider<OneTrustProfileSyncDelegateHolder> provider5 = DoubleCheck.provider(DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory.create(dclCommonsModuleParam));
            this.provideOneTrustProfileSyncDelegateHolderProvider = provider5;
            this.provideOneTrustHelperProvider = DoubleCheck.provider(DclCommonsModule_ProvideOneTrustHelperFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, this.provideApplicationConfigurationProvider, this.provideDebugProxyInstallerProvider, provider5));
            DclCommonsModule_ProvideGsonBuilderFactory dclCommonsModule_ProvideGsonBuilderFactoryCreate = DclCommonsModule_ProvideGsonBuilderFactory.create(dclCommonsModuleParam);
            this.provideGsonBuilderProvider = dclCommonsModule_ProvideGsonBuilderFactoryCreate;
            this.provideGsonProvider = DclCommonsModule_ProvideGsonFactory.create(dclCommonsModuleParam, dclCommonsModule_ProvideGsonBuilderFactoryCreate);
            Provider<CoroutineDispatcherProvider> provider6 = DoubleCheck.provider(DclCommonsModule_ProvideCoroutineDispatcherProviderFactory.create(dclCommonsModuleParam));
            this.provideCoroutineDispatcherProvider = provider6;
            this.provideConsentTokenProvider = DoubleCheck.provider(EWCSModule_ProvideConsentTokenProviderFactory.create(eWCSModuleParam, this.provideGsonProvider, provider6, this.provideApplicationConfigurationProvider, this.providePreferenceProvider));
            EwcsIntegrationAnalytics_Factory ewcsIntegrationAnalytics_FactoryCreate = EwcsIntegrationAnalytics_Factory.create(this.provideAppMetricsHelperProvider, this.provideApplicationConfigurationProvider, ConsentTokenErrorClassifier_Factory.create());
            this.ewcsIntegrationAnalyticsProvider = ewcsIntegrationAnalytics_FactoryCreate;
            this.ewcsConsentTokenFetcherProvider = DoubleCheck.provider(EwcsConsentTokenFetcher_Factory.create(this.provideConsentTokenProvider, ewcsIntegrationAnalytics_FactoryCreate, ConsentTokenErrorClassifier_Factory.create()));
        }

        private void initialize6(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            this.provideConsentTokenStoragePreferencesProvider = DclCommonsModule_ProvideConsentTokenStoragePreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider);
            this.provideKeyStoreProvider = DclCommonsModule_ProvideKeyStoreFactory.create(dclCommonsModuleParam);
            DclCommonsModule_ProvideKeyGenParameterSpecFactory dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate = DclCommonsModule_ProvideKeyGenParameterSpecFactory.create(dclCommonsModuleParam);
            this.provideKeyGenParameterSpecProvider = dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate;
            KeyStoreHelper_Factory keyStoreHelper_FactoryCreate = KeyStoreHelper_Factory.create(this.provideKeyStoreProvider, dclCommonsModule_ProvideKeyGenParameterSpecFactoryCreate, this.provideAppMetricsHelperProvider);
            this.keyStoreHelperProvider = keyStoreHelper_FactoryCreate;
            Provider<ConsentTokenStorage> provider = DoubleCheck.provider(ConsentTokenStorage_Factory.create(this.provideConsentTokenStoragePreferencesProvider, keyStoreHelper_FactoryCreate, this.provideAppMetricsHelperProvider));
            this.consentTokenStorageProvider = provider;
            Provider<EwcsIntegrationCoordinator> provider2 = DoubleCheck.provider(EwcsIntegrationCoordinator_Factory.create(this.ewcsConsentTokenFetcherProvider, this.provideOneTrustHelperProvider, this.providePreferenceProvider, provider));
            this.ewcsIntegrationCoordinatorProvider = provider2;
            this.reinitOneTrustWithCountryUseCaseProvider = ReinitOneTrustWithCountryUseCase_Factory.create(this.provideAuthenticationManagerProvider, this.profileEventHandlerProvider, this.provideOneTrustHelperProvider, this.providePreferenceProvider, provider2);
            Provider<AuthenticationListener> provider3 = DoubleCheck.provider(NotificationModule_ProvideNotificationAuthenticationListenerFactory.create(notificationModuleParam, this.universalNotificationWrapperProvider));
            this.provideNotificationAuthenticationListenerProvider = provider3;
            this.provideOAuthNotifierProvider = DoubleCheck.provider(DCLProfileModule_ProvideOAuthNotifierFactory.create(dCLProfileModuleParam, this.provideAuthenticationManagerProvider, this.provideUMManagerProvider, this.provideUMBrazeSyncHelperProvider, this.apiHeaderProvider, this.atHomeAnalyticsProvider, this.reservationsRepositoryProvider, this.atHomeToOnboardDataSourceProvider, this.providePreferenceProvider, this.reinitOneTrustWithCountryUseCaseProvider, this.ewcsIntegrationCoordinatorProvider, this.provideOneTrustHelperProvider, provider3));
            this.provideAffiliationsCacheProvider = DoubleCheck.provider(ProfileUIModule_ProvideAffiliationsCacheFactory.create(profileUIModuleParam, this.provideApplicationContextProvider));
            Provider<ProfileNewRelicLogger> provider4 = DoubleCheck.provider(ProfileUIModule_ProvideProfileNewRelicLoggerFactory.create(profileUIModuleParam, this.dclCrashHelperProvider, this.provideProfileEnvironmentProvider));
            this.provideProfileNewRelicLoggerProvider = provider4;
            Provider<LightBoxSessionManager> provider5 = DoubleCheck.provider(ProfileUIModule_ProvideLightBoxSessionManagerFactory.create(profileUIModuleParam, this.provideLightBoxSessionProvider, this.provideAuthenticationManagerProvider, this.provideStickyBusProvider, this.provideOAuthNotifierProvider, this.provideAffiliationsCacheProvider, this.provideInvocationCacheProvider, this.provideUserDataStorageProvider, this.provideAnalyticsHelperProvider, provider4));
            this.provideLightBoxSessionManagerProvider = provider5;
            ProfileManagerImpl_Factory profileManagerImpl_FactoryCreate = ProfileManagerImpl_Factory.create(this.provideProfileManagerAsyncApiCallsProvider, this.provideUserApiClientProvider, this.providePaymentApiClientProvider, this.provideAuthenticationManagerProvider, provider5, provider5, this.provideInvocationCacheProvider, this.provideAffiliationsCacheProvider, this.provideApplicationConfigurationProvider, this.provideUserDataStorageProvider, this.provideAnalyticsHelperProvider, this.provideProfileEnvironmentProvider);
            this.profileManagerImplProvider = profileManagerImpl_FactoryCreate;
            DelegateFactory.setDelegate(this.provideProfileManagerProvider, DoubleCheck.provider(ProfileUIModule_ProvideProfileManagerFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, profileManagerImpl_FactoryCreate)));
            Provider<ProfilePluginProvider> provider6 = DoubleCheck.provider(DCLProfileModule_ProvideProfilePluginProviderFactory.create(dCLProfileModuleParam));
            this.provideProfilePluginProvider = provider6;
            ProfileNavEntriesBuilderProviderImpl_Factory profileNavEntriesBuilderProviderImpl_FactoryCreate = ProfileNavEntriesBuilderProviderImpl_Factory.create(provider6);
            this.profileNavEntriesBuilderProviderImplProvider = profileNavEntriesBuilderProviderImpl_FactoryCreate;
            this.providesProfileConfigurationProvider = DoubleCheck.provider(DCLProfileModule_ProvidesProfileConfigurationFactory.create(dCLProfileModuleParam, this.provideSettingsProvider, profileNavEntriesBuilderProviderImpl_FactoryCreate));
            this.atHomeToOnboardDataBinderProvider = DoubleCheck.provider(AtHomeToOnboardDataBinder_Factory.create(this.atHomeToOnboardDataSourceProvider));
            this.provideConnectivityManagerProvider = DclCommonsModule_ProvideConnectivityManagerFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            DclCommonsModule_ProvideWifiManagerFactory dclCommonsModule_ProvideWifiManagerFactoryCreate = DclCommonsModule_ProvideWifiManagerFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            this.provideWifiManagerProvider = dclCommonsModule_ProvideWifiManagerFactoryCreate;
            this.networkConnectionHelperProvider = DoubleCheck.provider(NetworkConnectionHelper_Factory.create(this.provideConnectivityManagerProvider, dclCommonsModule_ProvideWifiManagerFactoryCreate, this.provideGtmConfigProvider));
            DclCommonsModule_ProvideGuestDataPreferencesFactory dclCommonsModule_ProvideGuestDataPreferencesFactoryCreate = DclCommonsModule_ProvideGuestDataPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider);
            this.provideGuestDataPreferencesProvider = dclCommonsModule_ProvideGuestDataPreferencesFactoryCreate;
            this.guestDataProvider = DoubleCheck.provider(GuestData_Factory.create(dclCommonsModule_ProvideGuestDataPreferencesFactoryCreate, this.keyStoreHelperProvider, this.provideAppMetricsHelperProvider));
            Provider<DeepLinkNavigationProvider> provider7 = DoubleCheck.provider(AtHomeDCLDeepLinksModule_ProvideDefaultNavigationProviderFactory.create(this.provideApplicationContextProvider, this.provideAuthenticationManagerProvider));
            this.provideDefaultNavigationProvider = provider7;
            this.provideDeepLinkConfigProvider = SingleCheck.provider(AtHomeDCLDeepLinksModule_ProvideDeepLinkConfigFactory.create(provider7));
        }

        private void initialize7(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            Provider<DeepLinkManagerImpl> provider = DoubleCheck.provider(DeepLinkManagerImpl_Factory.create(this.provideDeepLinkConfigProvider, this.brazeNewRelicAnalyticsProvider));
            this.deepLinkManagerImplProvider = provider;
            Provider<DeepLinkManager> provider2 = SingleCheck.provider(AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory.create(this.provideProxyFactoryProvider, provider));
            this.provideDeepLinkManagerProvider = provider2;
            this.deepLinkDispatcherProvider = DoubleCheck.provider(DeepLinkDispatcher_Factory.create(provider2, this.newRelicAnalyticsHelperProvider));
            Provider<LightBoxNavigator> provider3 = DoubleCheck.provider(ProfileUIModule_ProvidesLightBoxNavigatorFactory.create(profileUIModuleParam, this.provideLightBoxSessionManagerProvider, this.provideAuthenticationManagerProvider));
            this.providesLightBoxNavigatorProvider = provider3;
            Provider<ProfileNavigationListener> provider4 = DoubleCheck.provider(ProfileUIModule_ProvidesProfileNavigationListenerFactory.create(profileUIModuleParam, provider3));
            this.providesProfileNavigationListenerProvider = provider4;
            AtHomeNavigationListener_Factory atHomeNavigationListener_FactoryCreate = AtHomeNavigationListener_Factory.create(this.deepLinkDispatcherProvider, provider4);
            this.atHomeNavigationListenerProvider = atHomeNavigationListener_FactoryCreate;
            this.providesNavigationListenerProvider = SingleCheck.provider(atHomeNavigationListener_FactoryCreate);
            this.provideDCLPresentationDelegateProvider = DoubleCheck.provider(AtHomeModule_ProvideDCLPresentationDelegateFactory.create(atHomeModuleParam));
            Provider<ContentRemoteSource> provider5 = DoubleCheck.provider(AtHomeModule_ProvideAtHomeContentRemoteSourceFactory.create(atHomeModuleParam, this.provideAtHomeApiClientProvider));
            this.provideAtHomeContentRemoteSourceProvider = provider5;
            this.provideAtHomeContentRepositoryProvider = DoubleCheck.provider(AtHomeModule_ProvideAtHomeContentRepositoryFactory.create(atHomeModuleParam, provider5, this.reservationsLocalDataSourceProvider, this.provideCoroutineDispatcherProvider, this.provideResourceProvider, this.provideSettingsProvider));
            Provider<ExploreRemoteSource> provider6 = DoubleCheck.provider(AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory.create(atHomeModuleParam, this.provideAtHomeApiClientProvider));
            this.provideAtHomeExploreRemoteSourceProvider = provider6;
            this.provideAtHomeExploreRepositoryProvider = DoubleCheck.provider(AtHomeModule_ProvideAtHomeExploreRepositoryFactory.create(atHomeModuleParam, provider6, this.reservationsLocalDataSourceProvider, this.provideCoroutineDispatcherProvider, this.provideResourceProvider, this.provideSettingsProvider));
            ApplicationModule_ProvideSharedPreferencesFactory applicationModule_ProvideSharedPreferencesFactoryCreate = ApplicationModule_ProvideSharedPreferencesFactory.create(applicationModuleParam, this.provideApplicationContextProvider);
            this.provideSharedPreferencesProvider = applicationModule_ProvideSharedPreferencesFactoryCreate;
            this.template45PageViewModelProvider = Template45PageViewModel_Factory.create(applicationModule_ProvideSharedPreferencesFactoryCreate);
            this.provideOkHttpCacheProvider = DclCommonsModule_ProvideOkHttpCacheFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            DclCommonsModule_ProvideNetworkPreferencesFactory dclCommonsModule_ProvideNetworkPreferencesFactoryCreate = DclCommonsModule_ProvideNetworkPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationProvider);
            this.provideNetworkPreferencesProvider = dclCommonsModule_ProvideNetworkPreferencesFactoryCreate;
            this.networkPreferencesProvider = NetworkPreferences_Factory.create(dclCommonsModule_ProvideNetworkPreferencesFactoryCreate);
            this.requestIdentifiersInterceptorProvider = RequestIdentifiersInterceptor_Factory.create(this.apiHeaderProvider, this.requestMetricsAnalyticsProvider, this.provideGtmConfigProvider);
            this.addStateroomHeaderInterceptorProvider = AddStateroomHeaderInterceptor_Factory.create(this.guestDataProvider);
            this.voyageNumberHeaderInterceptorProvider = VoyageNumberHeaderInterceptor_Factory.create(this.voyageShipDataProvider);
            DclNetworkModule_ProvideUnauthorizedHelperFactory dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate = DclNetworkModule_ProvideUnauthorizedHelperFactory.create(dclNetworkModuleParam);
            this.provideUnauthorizedHelperProvider = dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate;
            UnauthorizedInterceptor_Factory unauthorizedInterceptor_FactoryCreate = UnauthorizedInterceptor_Factory.create(dclNetworkModule_ProvideUnauthorizedHelperFactoryCreate);
            this.unauthorizedInterceptorProvider = unauthorizedInterceptor_FactoryCreate;
            this.provideRequestInterceptorsProvider = DclCommonsModule_ProvideRequestInterceptorsFactory.create(dclCommonsModuleParam, this.requestIdentifiersInterceptorProvider, this.addStateroomHeaderInterceptorProvider, this.voyageNumberHeaderInterceptorProvider, unauthorizedInterceptor_FactoryCreate);
            this.responseErrorInterceptorProvider = ResponseErrorInterceptor_Factory.create(this.responseErrorHelperProvider);
            this.shipValidationInterceptorProvider = ShipValidationInterceptor_Factory.create(this.networkConnectionHelperProvider, this.guestDataProvider);
        }

        private void initialize8(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            this.retrofitHelperProvider = DoubleCheck.provider(RetrofitHelper_Factory.create(this.provideApplicationConfigurationProvider, this.provideGtmConfigProvider, this.provideOkHttpCacheProvider, this.networkConnectionHelperProvider, this.proxyConfigurationsProvider, this.networkPreferencesProvider, this.provideRequestInterceptorsProvider, this.responseErrorInterceptorProvider, this.shipValidationInterceptorProvider));
            this.atHomeNotificationsManagerProvider = DoubleCheck.provider(AtHomeNotificationsManager_Factory.create(this.provideApplicationProvider, this.providePreferenceProvider, this.provideAuthenticationManagerProvider));
            this.provideVendoConfigEnvironmentProvider = DCLProfileModule_ProvideVendoConfigEnvironmentFactory.create(dCLProfileModuleParam, this.provideSettingsProvider);
            this.provideErrorConfigProvider = DCLProfileModule_ProvideErrorConfigFactory.create(dCLProfileModuleParam, this.provideSettingsProvider);
            this.providesFlutterEngineManagerProvider = FlutterModule_ProvidesFlutterEngineManagerFactory.create(flutterModuleParam);
            this.factoryProvider = VendomaticWorker_Factory_Factory.create(VendomaticApiClient_Factory.create(), this.provideVendoConfigEnvironmentProvider, this.provideErrorConfigProvider, this.providePreferenceProvider, this.providesFlutterEngineManagerProvider);
            this.atHomeOneTrustProfileSyncDelegateProvider = DoubleCheck.provider(AtHomeOneTrustProfileSyncDelegate_Factory.create(this.ewcsIntegrationCoordinatorProvider, this.providePreferenceProvider, this.consentTokenStorageProvider, this.provideOneTrustProfileSyncDelegateHolderProvider));
            this.adobeNotificationTrackingHelperProvider = DoubleCheck.provider(AdobeNotificationTrackingHelper_Factory.create(this.provideAnalyticsHelperProvider));
            this.profileStackActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.1
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileStackActivity.ProfileStackActivitySubcomponent.Factory m50get() {
                    return new ProfileStackActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileFoundationActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.2
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileFoundationActivity.ProfileFoundationActivitySubcomponent.Factory m52get() {
                    return new ProfileFoundationActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileSecondLevelActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.3
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileSecondLevelActivity.ProfileSecondLevelActivitySubcomponent.Factory m53get() {
                    return new ProfileSecondLevelActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileViewActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.4
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileViewActivity.ProfileViewActivitySubcomponent.Factory m54get() {
                    return new ProfileViewActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.residencyVerificationActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.5
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeResidencyVerificationActivity.ResidencyVerificationActivitySubcomponent.Factory m55get() {
                    return new ResidencyVerificationActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileWalletIdActivitySubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.6
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileWalletIdActivity.ProfileWalletIdActivitySubcomponent.Factory m56get() {
                    return new ProfileWalletIdActivitySubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.avatarSelectorFragmentSubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.7
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeAvatarSelectorFragment.AvatarSelectorFragmentSubcomponent.Factory m57get() {
                    return new AvatarSelectorFragmentSubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.membershipsAndPassesFragmentSubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.8
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment.MembershipsAndPassesFragmentSubcomponent.Factory m58get() {
                    return new MembershipsAndPassesFragmentSubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileViewFragmentSubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.9
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileViewFragment.ProfileViewFragmentSubcomponent.Factory m59get() {
                    return new ProfileViewFragmentSubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.profileWalletIdFragmentSubcomponentFactoryProvider = new Provider<ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent.Factory>() { // from class: com.go.disney.disneycruise.athome.DaggerAtHomeComponent.AtHomeComponentImpl.10
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public ProfileUIInjectorModule_ContributeProfileWalletIdFragment.ProfileWalletIdFragmentSubcomponent.Factory m51get() {
                    return new ProfileWalletIdFragmentSubcomponentFactory(AtHomeComponentImpl.this.atHomeComponentImpl);
                }
            };
            this.provideCommonsEnvironmentProvider = DoubleCheck.provider(DCLProfileModule_ProvideCommonsEnvironmentFactory.create(dCLProfileModuleParam, this.provideSettingsProvider));
            this.providesAvatarSorterProvider = DoubleCheck.provider(ProfileUIModule_ProvidesAvatarSorterFactory.create(profileUIModuleParam, DefaultAvatarSorter_Factory.create()));
            Provider<Optional<ReachabilityUrlSecretConfig>> providerAbsentGuavaOptionalProvider = DaggerAtHomeComponent.absentGuavaOptionalProvider();
            this.optionalOfReachabilityUrlSecretConfigProvider = providerAbsentGuavaOptionalProvider;
            ReachabilityUrlProvider_Factory reachabilityUrlProvider_FactoryCreate = ReachabilityUrlProvider_Factory.create(providerAbsentGuavaOptionalProvider, this.provideCommonsEnvironmentProvider);
            this.reachabilityUrlProvider = reachabilityUrlProvider_FactoryCreate;
            this.provideReachabilityMonitorProvider = DoubleCheck.provider(CommonsModule_ProvideReachabilityMonitorFactory.create(this.provideApplicationContextProvider, this.provideBusProvider, this.provideCommonsEnvironmentProvider, reachabilityUrlProvider_FactoryCreate));
            this.provideWalletWebAnalyticsProvider = DoubleCheck.provider(ProfileUIModule_ProvideWalletWebAnalyticsFactory.create(profileUIModuleParam, this.provideAnalyticsHelperProvider));
            this.provideViewModelFactoryProvider = DoubleCheck.provider(CommonsModule_ProvideViewModelFactoryFactory.create(MapFactory.emptyMapProvider()));
        }

        private void initialize9(final ApplicationModule applicationModuleParam, final DCLProfileModule dCLProfileModuleParam, final DclCommonsModule dclCommonsModuleParam, final ProfileUIModule profileUIModuleParam, final NotificationModule notificationModuleParam, final AnalyticsModule analyticsModuleParam, final ReservationsRepositoryModule reservationsRepositoryModuleParam, final AtHomeModule atHomeModuleParam, final FlutterModule flutterModuleParam, final DclNetworkModule dclNetworkModuleParam, final EWCSModule eWCSModuleParam) {
            this.loginAnalyticsProvider = DoubleCheck.provider(LoginAnalytics_Factory.create(this.provideAnalyticsHelperProvider, this.provideAuthenticationManagerProvider, this.provideApplicationContextProvider));
            CastAsGuestApiClientImpl_Factory castAsGuestApiClientImpl_FactoryCreate = CastAsGuestApiClientImpl_Factory.create(this.oAuthApiClientProvider, this.provideProfileEnvironmentProvider);
            this.castAsGuestApiClientImplProvider = castAsGuestApiClientImpl_FactoryCreate;
            Provider<CastAsGuestApiClient> provider = DoubleCheck.provider(ProfileUIModule_ProvideCastAsGuestApiClientFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, castAsGuestApiClientImpl_FactoryCreate));
            this.provideCastAsGuestApiClientProvider = provider;
            CastAsGuestManagerImpl_Factory castAsGuestManagerImpl_FactoryCreate = CastAsGuestManagerImpl_Factory.create(provider);
            this.castAsGuestManagerImplProvider = castAsGuestManagerImpl_FactoryCreate;
            this.provideCastAsGuestManagerProvider = DoubleCheck.provider(ProfileUIModule_ProvideCastAsGuestManagerFactory.create(profileUIModuleParam, this.provideProxyFactoryProvider, castAsGuestManagerImpl_FactoryCreate));
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AuthenticationManager getAuthenticationManager() {
            return (AuthenticationManager) this.provideAuthenticationManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public UMManager getUMManager() {
            return (UMManager) this.provideUMManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ReservationInterface getReservationInterface() {
            return (ReservationInterface) this.provideReservationManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public CheckAuthPresenter getCheckAuthPresenter() {
            return (CheckAuthPresenter) this.checkAuthPresenterProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ViewModelProvider.Factory provideViewModelFactory() {
            return atHomeMagicBandViewModelFactory();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AdobeIdentityHelper provideAdobeIdentityHelper() {
            return new AdobeIdentityHelper();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeFoundationBaseActivity baseActivity) {
            injectAtHomeFoundationBaseActivity(baseActivity);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeStackBaseActivity activity) {
            injectAtHomeStackBaseActivity(activity);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(DclFoundationAtHomeActivity activity) {
            injectDclFoundationAtHomeActivity(activity);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(WebViewBaseActivity activity) {
            injectWebViewBaseActivity(activity);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeBaseFragment atHomeBaseFragment) {
            injectAtHomeBaseFragment(atHomeBaseFragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(PrivacyHelpFragment fragment) {
            injectPrivacyHelpFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(DashboardStateroomFragment stateroomFragment) {
            injectDashboardStateroomFragment(stateroomFragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(ViewAllCardsFragment viewAllCardsFragment) {
            injectViewAllCardsFragment(viewAllCardsFragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AirCardDelegate airCardDelegate) {
            injectAirCardDelegate(airCardDelegate);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(UserProfileFragment userProfileFragment) {
            injectUserProfileFragment(userProfileFragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(ReservationListFragment reservationListFragment) {
            injectReservationListFragment(reservationListFragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(DashboardMyPlansDelegate dashboardMyPlansDelegate) {
            injectDashboardMyPlansDelegate(dashboardMyPlansDelegate);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeContentPageFragment fragment) {
            injectAtHomeContentPageFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeExploreHomeFragment fragment) {
            injectAtHomeExploreHomeFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(ExploreCategoryFragment fragment) {
            injectExploreCategoryFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(GalleryFragment fragment) {
            injectGalleryFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(AtHomeMagicBandGuideFragment fragment) {
            injectAtHomeMagicBandGuideFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(MyPlansEmptyStateFragment fragment) {
            injectMyPlansEmptyStateFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public void inject(ProhibitedItemsDetailsFragment fragment) {
            injectProhibitedItemsDetailsFragment(fragment);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public Settings provideAtHomeSettings() {
            return (Settings) this.provideSettingsProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public RemoteConfig provideRemoteConfig() {
            return new RemoteConfig(configApiClient(), (DclSettings) this.dclSettingsProvider.get(), ApplicationModule_ProvideApplicationContextFactory.provideApplicationContext(this.applicationModule), ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule), appMetricsHelper(), networkPreferences());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public APIRepo getAPIRepo() {
            return DCLProfileModule_ProvideAPIRepoFactory.provideAPIRepo(this.dCLProfileModule, (ProxyFactory) this.provideProxyFactoryProvider.get(), aPIRepoImplementation());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeNotificationsManager provideAtHomeNotificationsManager() {
            return (AtHomeNotificationsManager) this.atHomeNotificationsManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomePNAnalyticsManager provideAtHomePNAnalyticsManager() {
            return new AtHomePNAnalyticsManager((AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeAnalytics provideAtHomeAnalytics() {
            return (AtHomeAnalytics) this.atHomeAnalyticsProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeShipSelectionAnalytics provideShipSelectionAnalytics() {
            return new AtHomeShipSelectionAnalytics((AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeConfigPreference getAtHomeConfigPreference() {
            return (AtHomeConfigPreference) this.providePreferenceProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ShipConnectivityLiveData getShipConnectivityLiveData() {
            return new ShipConnectivityLiveData(ApplicationModule_ProvideApplicationFactory.provideApplication(this.applicationModule), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ApiHeaderProvider getApiHeaderProvider() {
            return new ApiHeaderProvider(namedSharedPreferences6());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeUrlsProvider provideUrlsProvider() {
            return ApplicationModule_ProvideAtHomeUrlsProviderFactory.provideAtHomeUrlsProvider(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ParkAppConfiguration getParkAppConfiguration() {
            return ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AuthenticationListener provideNotificationAuthenticationListener() {
            return (AuthenticationListener) this.provideNotificationAuthenticationListenerProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public Intent getLandingPageIntent() {
            return ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public Intent getOnboardExperienceIntent() {
            return ApplicationModule_ProvideOnboardIntentFactory.provideOnboardIntent(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public Intent getConnectToShipNetworkIntent() {
            return ApplicationModule_ProvideConnectToShipNetworkIntentFactory.provideConnectToShipNetworkIntent(this.applicationModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public UMNotificationSyncHelper provideUMBrazeSyncHelper() {
            return (UMNotificationSyncHelper) this.provideUMBrazeSyncHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeNavigationListener provideAtHomeNavigationListener() {
            return new AtHomeNavigationListener((DeepLinkDispatcher) this.deepLinkDispatcherProvider.get(), (ProfileNavigationListener) this.providesProfileNavigationListenerProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ReservationsRepository getReservationsRepository() {
            return new ReservationsRepository(reservationsLocalDataSource(), getAPIRepo());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public DclRouter provideDclRouter() {
            return (DclRouter) this.provideDclRouterProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ExploreRepository provideAtHomeExploreRepository() {
            return (ExploreRepository) this.provideAtHomeExploreRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public VendomaticWorkerFactory provideVendomaticWorkerFactory() {
            return new VendomaticWorkerFactory(mapOfClassOfAndProviderOfListenableWorkerFactory());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public DecryptionHandler provideDecryptionHandler() {
            return DclCommonsModule_ProvideDecryptionHandlerFactory.provideDecryptionHandler(this.dclCommonsModule, aESDecryptionHandler());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public DCLPresentationDelegate provideDCLPresentationDelegate() {
            return (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource() {
            return (AtHomeToOnboardDataSource) this.atHomeToOnboardDataSourceProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public OneTrustHelper getOneTrustHelper() {
            return (OneTrustHelper) this.provideOneTrustHelperProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ReinitOneTrustWithCountryUseCase provideReinitOneTrustWithCountryUseCase() {
            return new ReinitOneTrustWithCountryUseCase((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), this.profileEventHandlerProvider, (OneTrustHelper) this.provideOneTrustHelperProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (EwcsIntegrationCoordinator) this.ewcsIntegrationCoordinatorProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public EwcsFetchConsentTokenTriggerUseCase provideEwcsFetchConsentTokenTriggerUseCase() {
            return new EwcsFetchConsentTokenTriggerUseCase((AuthenticationManager) this.provideAuthenticationManagerProvider.get(), (AtHomeConfigPreference) this.providePreferenceProvider.get(), (EwcsIntegrationCoordinator) this.ewcsIntegrationCoordinatorProvider.get(), (ConsentTokenStorage) this.consentTokenStorageProvider.get());
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeOneTrustProfileSyncDelegate provideAtHomeOneTrustProfileSyncDelegate() {
            return (AtHomeOneTrustProfileSyncDelegate) this.atHomeOneTrustProfileSyncDelegateProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public EwcsIntegrationCoordinator provideEwcsIntegrationCoordinator() {
            return (EwcsIntegrationCoordinator) this.ewcsIntegrationCoordinatorProvider.get();
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public CommonsComponent getCommonsComponent() {
            return new CommonsComponentImpl(this.atHomeComponentImpl);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public ProfileComponent getProfileComponent() {
            return new ProfileComponentImpl(this.atHomeComponentImpl);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomeMoreFragmentSubComponent plus(AtHomeMoreFragmentModule atHomeMoreFragmentModule) {
            Preconditions.checkNotNull(atHomeMoreFragmentModule);
            return new AtHomeMoreFragmentSubComponentImpl(this.atHomeComponentImpl, atHomeMoreFragmentModule);
        }

        @Override // com.go.disney.disneycruise.athome.AtHomeComponent
        public AtHomePreferenceCenterFragmentSubComponent plus(AtHomePreferenceCenterModule atHomePreferenceCenterModule) {
            Preconditions.checkNotNull(atHomePreferenceCenterModule);
            return new AtHomePreferenceCenterFragmentSubComponentImpl(this.atHomeComponentImpl, atHomePreferenceCenterModule);
        }

        private AtHomeFoundationBaseActivity injectAtHomeFoundationBaseActivity(AtHomeFoundationBaseActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, bannerHelper());
            AtHomeFoundationBaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.provideStickyBusProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance, getShipConnectivityLiveData());
            AtHomeFoundationBaseActivity_MembersInjector.injectLandingPageIntent(instance, ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule));
            AtHomeFoundationBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance, ApplicationModule_ProvideOnboardIntentFactory.provideOnboardIntent(this.applicationModule));
            AtHomeFoundationBaseActivity_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectProfileManager(instance, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectApiHeaderProvider(instance, getApiHeaderProvider());
            AtHomeFoundationBaseActivity_MembersInjector.injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectFcmTokenData(instance, fcmTokenData());
            AtHomeFoundationBaseActivity_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.providesProfileConfigurationProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectViewModelFactory(instance, atHomeFoundationBaseActivityViewModelFactory());
            return instance;
        }

        private AtHomeStackBaseActivity injectAtHomeStackBaseActivity(AtHomeStackBaseActivity instance2) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance2, bannerHelper());
            AtHomeStackBaseActivity_MembersInjector.injectBus(instance2, (StickyEventBus) this.provideStickyBusProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectAuthenticationManager(instance2, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance2, getShipConnectivityLiveData());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeAnalytics(instance2, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectApiHeaderProvider(instance2, getApiHeaderProvider());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeConfigPreference(instance2, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeNavigationListener(instance2, provideAtHomeNavigationListener());
            AtHomeStackBaseActivity_MembersInjector.injectLandingPageIntent(instance2, ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule));
            AtHomeStackBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance2, ApplicationModule_ProvideOnboardIntentFactory.provideOnboardIntent(this.applicationModule));
            AtHomeStackBaseActivity_MembersInjector.injectProfileManager(instance2, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectProfileConfiguration(instance2, (ProfileConfiguration) this.providesProfileConfigurationProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectViewModelFactory(instance2, atHomeStackBaseActivityViewModelFactory());
            return instance2;
        }

        private DclFoundationAtHomeActivity injectDclFoundationAtHomeActivity(DclFoundationAtHomeActivity instance3) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance3, bannerHelper());
            AtHomeFoundationBaseActivity_MembersInjector.injectBus(instance3, (StickyEventBus) this.provideStickyBusProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectAuthenticationManager(instance3, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance3, getShipConnectivityLiveData());
            AtHomeFoundationBaseActivity_MembersInjector.injectLandingPageIntent(instance3, ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule));
            AtHomeFoundationBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance3, ApplicationModule_ProvideOnboardIntentFactory.provideOnboardIntent(this.applicationModule));
            AtHomeFoundationBaseActivity_MembersInjector.injectAtHomeAnalytics(instance3, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectProfileManager(instance3, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectApiHeaderProvider(instance3, getApiHeaderProvider());
            AtHomeFoundationBaseActivity_MembersInjector.injectAthomeConfigPreference(instance3, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectFcmTokenData(instance3, fcmTokenData());
            AtHomeFoundationBaseActivity_MembersInjector.injectProfileConfiguration(instance3, (ProfileConfiguration) this.providesProfileConfigurationProvider.get());
            AtHomeFoundationBaseActivity_MembersInjector.injectViewModelFactory(instance3, atHomeFoundationBaseActivityViewModelFactory());
            DclFoundationAtHomeActivity_MembersInjector.injectReservationListViewModelFactory(instance3, reservationListViewModelFactory());
            DclFoundationAtHomeActivity_MembersInjector.injectViewModelFactory(instance3, atHomeFoundationActivityViewModelFactory());
            DclFoundationAtHomeActivity_MembersInjector.injectFolioViewModelFactory(instance3, atHomeFolioViewModelFactory());
            DclFoundationAtHomeActivity_MembersInjector.injectFlutterAtHomeManager(instance3, atHomeExploreEngine());
            DclFoundationAtHomeActivity_MembersInjector.injectFlutterJourneyDashboardManager(instance3, journeyDashboardEngine());
            DclFoundationAtHomeActivity_MembersInjector.injectSettings(instance3, (Settings) this.provideSettingsProvider.get());
            DclFoundationAtHomeActivity_MembersInjector.injectApiHeaderProvider(instance3, getApiHeaderProvider());
            DclFoundationAtHomeActivity_MembersInjector.injectProxyConfigurations(instance3, proxyConfigurations());
            DclFoundationAtHomeActivity_MembersInjector.injectLandingPageIntent(instance3, ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule));
            DclFoundationAtHomeActivity_MembersInjector.injectAtHomeGuestData(instance3, atHomeGuestData());
            DclFoundationAtHomeActivity_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) this.voyageShipDataProvider.get());
            return instance3;
        }

        private WebViewBaseActivity injectWebViewBaseActivity(WebViewBaseActivity instance4) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance4, bannerHelper());
            AtHomeStackBaseActivity_MembersInjector.injectBus(instance4, (StickyEventBus) this.provideStickyBusProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectAuthenticationManager(instance4, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance4, getShipConnectivityLiveData());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeAnalytics(instance4, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectApiHeaderProvider(instance4, getApiHeaderProvider());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeConfigPreference(instance4, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectAtHomeNavigationListener(instance4, provideAtHomeNavigationListener());
            AtHomeStackBaseActivity_MembersInjector.injectLandingPageIntent(instance4, ApplicationModule_ProvideLandingPageIntentFactory.provideLandingPageIntent(this.applicationModule));
            AtHomeStackBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance4, ApplicationModule_ProvideOnboardIntentFactory.provideOnboardIntent(this.applicationModule));
            AtHomeStackBaseActivity_MembersInjector.injectProfileManager(instance4, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectProfileConfiguration(instance4, (ProfileConfiguration) this.providesProfileConfigurationProvider.get());
            AtHomeStackBaseActivity_MembersInjector.injectViewModelFactory(instance4, atHomeStackBaseActivityViewModelFactory());
            WebViewBaseActivity_MembersInjector.injectWebViewBaseViewModelFactory(instance4, webViewBaseViewModelFactory());
            return instance4;
        }

        private AtHomeBaseFragment injectAtHomeBaseFragment(AtHomeBaseFragment instance5) {
            DclFragment_MembersInjector.injectBannerHelper(instance5, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance5, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance5, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance5, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance5, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance5, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance5, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance5, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance5, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance5, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance5, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance5, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance5, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance5, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance5, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance5, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance5, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            return instance5;
        }

        private PrivacyHelpFragment injectPrivacyHelpFragment(PrivacyHelpFragment instance6) {
            DclFragment_MembersInjector.injectBannerHelper(instance6, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance6, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance6, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance6, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance6, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance6, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance6, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance6, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance6, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance6, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance6, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance6, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance6, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance6, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance6, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance6, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance6, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            return instance6;
        }

        private DashboardStateroomFragment injectDashboardStateroomFragment(DashboardStateroomFragment instance7) {
            DclFragment_MembersInjector.injectBannerHelper(instance7, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance7, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance7, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance7, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance7, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance7, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance7, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance7, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance7, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance7, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance7, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance7, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance7, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance7, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance7, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance7, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance7, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            DashboardStateroomFragment_MembersInjector.injectDclRouter(instance7, (DclRouter) this.provideDclRouterProvider.get());
            DashboardStateroomFragment_MembersInjector.injectOnboardExperienceIntent(instance7, ApplicationModule_ProvideConnectToShipNetworkIntentFactory.provideConnectToShipNetworkIntent(this.applicationModule));
            DashboardStateroomFragment_MembersInjector.injectDashboardSharedViewModelFactory(instance7, dashboardSharedViewModelFactory());
            DashboardStateroomFragment_MembersInjector.injectDashboardStateroomViewModelFactory(instance7, dashboardStateroomViewModelFactory());
            return instance7;
        }

        private ViewAllCardsFragment injectViewAllCardsFragment(ViewAllCardsFragment instance8) {
            DclFragment_MembersInjector.injectBannerHelper(instance8, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance8, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance8, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance8, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance8, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance8, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance8, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance8, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance8, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance8, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance8, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance8, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance8, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance8, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance8, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance8, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance8, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            ViewAllCardsFragment_MembersInjector.injectDclRouter(instance8, (DclRouter) this.provideDclRouterProvider.get());
            ViewAllCardsFragment_MembersInjector.injectDashboardSharedViewModelFactory(instance8, dashboardSharedViewModelFactory());
            return instance8;
        }

        private AirCardDelegate injectAirCardDelegate(AirCardDelegate instance9) {
            AirCardDelegate_MembersInjector.injectAtHomeAnalytics(instance9, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            return instance9;
        }

        private UserProfileFragment injectUserProfileFragment(UserProfileFragment instance10) {
            DclFragment_MembersInjector.injectBannerHelper(instance10, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance10, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance10, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance10, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance10, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance10, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance10, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance10, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance10, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance10, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance10, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance10, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance10, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance10, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance10, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance10, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance10, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            UserProfileFragment_MembersInjector.injectApiHeaderProvider(instance10, getApiHeaderProvider());
            return instance10;
        }

        private ReservationListFragment injectReservationListFragment(ReservationListFragment instance11) {
            DclFragment_MembersInjector.injectBannerHelper(instance11, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance11, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance11, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance11, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance11, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance11, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance11, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance11, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance11, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance11, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance11, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance11, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance11, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance11, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance11, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance11, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance11, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            ReservationListFragment_MembersInjector.injectDclPresentationDelegate(instance11, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            return instance11;
        }

        private DashboardMyPlansDelegate injectDashboardMyPlansDelegate(DashboardMyPlansDelegate instance12) {
            DashboardMyPlansDelegate_MembersInjector.injectAtHomeAnalytics(instance12, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            return instance12;
        }

        private AtHomeContentPageFragment injectAtHomeContentPageFragment(AtHomeContentPageFragment instance13) {
            DclFragment_MembersInjector.injectBannerHelper(instance13, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance13, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance13, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance13, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance13, appMetricsHelper());
            AtHomeContentPageFragment_MembersInjector.injectViewModelFactory(instance13, atHomeContentViewModelFactory());
            return instance13;
        }

        private AtHomeExploreHomeFragment injectAtHomeExploreHomeFragment(AtHomeExploreHomeFragment instance14) {
            DclFragment_MembersInjector.injectBannerHelper(instance14, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance14, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance14, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance14, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance14, appMetricsHelper());
            AtHomeExploreHomeFragment_MembersInjector.injectViewModelFactory(instance14, atHomeExploreHomeViewModelFactory());
            return instance14;
        }

        private ExploreCategoryFragment injectExploreCategoryFragment(ExploreCategoryFragment instance15) {
            DclFragment_MembersInjector.injectBannerHelper(instance15, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance15, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance15, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance15, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance15, appMetricsHelper());
            Template45PageFragment_MembersInjector.injectTemplate45ViewModelFactory(instance15, dclViewModelFactoryOfTemplate45PageViewModel());
            ExploreCategoryFragment_MembersInjector.injectCategoryPageViewModelFactory(instance15, dclViewModelFactoryOfAtHomeCategoryViewModel());
            return instance15;
        }

        private GalleryFragment injectGalleryFragment(GalleryFragment instance16) {
            DclFragment_MembersInjector.injectBannerHelper(instance16, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance16, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance16, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance16, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance16, appMetricsHelper());
            return instance16;
        }

        private AtHomeMagicBandGuideFragment injectAtHomeMagicBandGuideFragment(AtHomeMagicBandGuideFragment instance17) {
            DclFragment_MembersInjector.injectBannerHelper(instance17, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance17, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance17, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance17, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance17, appMetricsHelper());
            AtHomeMagicBandGuideFragment_MembersInjector.injectViewModelFactory(instance17, atHomeMagicBandViewModelFactory());
            return instance17;
        }

        private MyPlansEmptyStateFragment injectMyPlansEmptyStateFragment(MyPlansEmptyStateFragment instance18) {
            DclFragment_MembersInjector.injectBannerHelper(instance18, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance18, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance18, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance18, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance18, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance18, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance18, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance18, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance18, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance18, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance18, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance18, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance18, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance18, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance18, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance18, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance18, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            MyPlansEmptyStateFragment_MembersInjector.injectViewModelFactory(instance18, myPlansEmptyStateViewModelFactory());
            return instance18;
        }

        private ProhibitedItemsDetailsFragment injectProhibitedItemsDetailsFragment(ProhibitedItemsDetailsFragment instance19) {
            DclFragment_MembersInjector.injectBannerHelper(instance19, bannerHelper());
            DclFragment_MembersInjector.injectNavigationListener(instance19, (Navigator.NavigationListener) this.providesNavigationListenerProvider.get());
            DclFragment_MembersInjector.injectVoyageShipData(instance19, (VoyageShipData) this.voyageShipDataProvider.get());
            DclFragment_MembersInjector.injectGuestData(instance19, (GuestData) this.guestDataProvider.get());
            DclFragment_MembersInjector.injectAppMetricsHelper(instance19, appMetricsHelper());
            AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance19, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
            AtHomeBaseFragment_MembersInjector.injectProfileManager(instance19, (ProfileManager) this.provideProfileManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance19, (AtHomeConfigPreference) this.providePreferenceProvider.get());
            AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance19, ApplicationModule_ProvideApplicationConfigurationFactory.provideApplicationConfiguration(this.applicationModule));
            AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance19, fcmTokenData());
            AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance19, (AuthenticationManager) this.provideAuthenticationManagerProvider.get());
            AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance19, reservationListViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance19, olciViewModelFactory());
            AtHomeBaseFragment_MembersInjector.injectWorkManager(instance19, workManager());
            AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance19, atHomeExploreEngine());
            AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance19, atHomeGuestData());
            AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance19, (DCLPresentationDelegate) this.provideDCLPresentationDelegateProvider.get());
            return instance19;
        }
    }
}
