package com.go.disney.disneycruise.athome;

import android.content.Intent;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIModule;
import com.disney.wdpro.support.SupportModule;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.activity.WebViewBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardGiftsDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate;
import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import com.go.disney.disneycruise.athome.di.AtHomeDCLDeepLinksModule;
import com.go.disney.disneycruise.athome.di.AtHomeMagicBandViewModelModule;
import com.go.disney.disneycruise.athome.di.AtHomeModule;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentSubComponent;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterFragmentSubComponent;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule;
import com.go.disney.disneycruise.athome.di.ReservationsRepositoryModule;
import com.go.disney.disneycruise.athome.di.VendomaticWorkerModule;
import com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment;
import com.go.disney.disneycruise.athome.fragment.AtHomeMagicBandGuideFragment;
import com.go.disney.disneycruise.athome.fragment.DashboardStateroomFragment;
import com.go.disney.disneycruise.athome.fragment.ExploreCategoryFragment;
import com.go.disney.disneycruise.athome.fragment.MyPlansEmptyStateFragment;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.athome.fragment.UserProfileFragment;
import com.go.disney.disneycruise.athome.fragment.ViewAllCardsFragment;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.presenter.CheckAuthPresenter;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.repository.AtHomeExploreRepository;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.um.AtHomeNotificationsManager;
import com.go.disney.disneycruise.athome.um.AtHomePNAnalyticsManager;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.vendomatic.factories.VendomaticWorkerFactory;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.di.ApplicationModule;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.DclNetworkModule;
import com.go.disney.disneycruise.di.modules.AnalyticsModule;
import com.go.disney.disneycruise.di.modules.NotificationModule;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.sdui.view.GalleryFragment;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.flutter.di.FlutterModule;
import dagger.Component;
import dagger.android.support.AndroidSupportInjectionModule;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Component(modules = {ApplicationModule.class, NavigationConfigModule.class, DCLProfileModule.class, CommonsModule.class, ProfileUIModule.class, SupportModule.class, NotificationModule.class, AtHomeDCLDeepLinksModule.class, AnalyticsModule.class, ReservationsRepositoryModule.class, AtHomeModule.class, FlutterModule.class, DclCommonsModule.class, VendomaticWorkerModule.class, AtHomeMagicBandViewModelModule.class, DclNetworkModule.class, AndroidSupportInjectionModule.class})
@Singleton
public interface AtHomeComponent {
    APIRepo getAPIRepo();

    ApiHeaderProvider getApiHeaderProvider();

    AtHomeConfigPreference getAtHomeConfigPreference();

    AuthenticationManager getAuthenticationManager();

    CheckAuthPresenter getCheckAuthPresenter();

    CommonsComponent getCommonsComponent();

    @Named("ShipConnectToNetworkIntent")
    Intent getConnectToShipNetworkIntent();

    @Named("LandingPageIntent")
    Intent getLandingPageIntent();

    @Named("OnboardExperienceIntent")
    Intent getOnboardExperienceIntent();

    ParkAppConfiguration getParkAppConfiguration();

    ProfileComponent getProfileComponent();

    ReservationInterface getReservationInterface();

    ReservationsRepository getReservationsRepository();

    ShipConnectivityLiveData getShipConnectivityLiveData();

    UMManager getUMManager();

    void inject(AtHomeFoundationBaseActivity baseActivity);

    void inject(AtHomeStackBaseActivity activity);

    void inject(DclFoundationAtHomeActivity activity);

    void inject(WebViewBaseActivity activity);

    void inject(AirCardDelegate airCardDelegate);

    void inject(DashboardGiftsDelegate dashboardGiftsDelegate);

    void inject(DashboardMyPlansDelegate dashboardMyPlansDelegate);

    void inject(AtHomeBaseFragment atHomeBaseFragment);

    void inject(AtHomeContentPageFragment fragment);

    void inject(AtHomeExploreHomeFragment fragment);

    void inject(AtHomeMagicBandGuideFragment fragment);

    void inject(DashboardStateroomFragment stateroomFragment);

    void inject(ExploreCategoryFragment fragment);

    void inject(MyPlansEmptyStateFragment fragment);

    void inject(ProhibitedItemsDetailsFragment fragment);

    void inject(ReservationListFragment reservationListFragment);

    void inject(UserProfileFragment userProfileFragment);

    void inject(ViewAllCardsFragment viewAllCardsFragment);

    void inject(Settings settings);

    void inject(FcmTokenData fcmTokenData);

    void inject(GalleryFragment fragment);

    void inject(GtmConfig gtmConfig);

    AtHomeMoreFragmentSubComponent plus(AtHomeMoreFragmentModule atHomeMoreFragmentModule);

    AtHomePreferenceCenterFragmentSubComponent plus(AtHomePreferenceCenterModule atHomePreferenceCenterModule);

    AdobeIdentityHelper provideAdobeIdentityHelper();

    AtHomeAnalytics provideAtHomeAnalytics();

    @Named(AtHomeExploreRepository.AT_HOME_EXPLORE_REPOSITORY_KEY)
    ExploreRepository provideAtHomeExploreRepository();

    AtHomeNavigationListener provideAtHomeNavigationListener();

    AtHomeNotificationsManager provideAtHomeNotificationsManager();

    AtHomePNAnalyticsManager provideAtHomePNAnalyticsManager();

    Settings provideAtHomeSettings();

    AtHomeToOnboardDataSource provideAtHomeToOnboardDataSource();

    DCLPresentationDelegate provideDCLPresentationDelegate();

    @Named(Constants.AT_HOME_DCL_ROUTER)
    DclRouter provideDclRouter();

    DecryptionHandler provideDecryptionHandler();

    @Named("NotificationAuthenticationListener")
    AuthenticationListener provideNotificationAuthenticationListener();

    RemoteConfig provideRemoteConfig();

    AtHomeShipSelectionAnalytics provideShipSelectionAnalytics();

    UMNotificationSyncHelper provideUMBrazeSyncHelper();

    AtHomeUrlsProvider provideUrlsProvider();

    VendomaticWorkerFactory provideVendomaticWorkerFactory();

    @Named("AtHomeMagicBand")
    ViewModelProvider.Factory provideViewModelFactory();
}
