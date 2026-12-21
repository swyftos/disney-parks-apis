package com.go.disney.disneycruise.athome.fragment;

import androidx.work.WorkManager;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.OlciViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeBaseFragment_MembersInjector implements MembersInjector<AtHomeBaseFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<DCLPresentationDelegate> dclPresentationDelegateProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<AtHomeExploreEngine> flutterManagerProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<OlciViewModelFactory> olciViewModelFactoryProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;
    private final Provider<WorkManager> workManagerProvider;

    private AtHomeBaseFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<OlciViewModelFactory> olciViewModelFactoryProvider, Provider<WorkManager> workManagerProvider, Provider<AtHomeExploreEngine> flutterManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<DCLPresentationDelegate> dclPresentationDelegateProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.profileManagerProvider = profileManagerProvider;
        this.athomeConfigPreferenceProvider = athomeConfigPreferenceProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.reservationListViewModelFactoryProvider = reservationListViewModelFactoryProvider;
        this.olciViewModelFactoryProvider = olciViewModelFactoryProvider;
        this.workManagerProvider = workManagerProvider;
        this.flutterManagerProvider = flutterManagerProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.dclPresentationDelegateProvider = dclPresentationDelegateProvider;
    }

    public void injectMembers(AtHomeBaseFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.athomeConfigPreferenceProvider.get());
        injectParkAppConfiguration(instance, (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
        injectFcmTokenData(instance, (FcmTokenData) this.fcmTokenDataProvider.get());
        injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectReservationListViewModelFactory(instance, (ReservationListViewModelFactory) this.reservationListViewModelFactoryProvider.get());
        injectOlciViewModelFactory(instance, (OlciViewModelFactory) this.olciViewModelFactoryProvider.get());
        injectWorkManager(instance, (WorkManager) this.workManagerProvider.get());
        injectFlutterManager(instance, (AtHomeExploreEngine) this.flutterManagerProvider.get());
        injectAtHomeGuestData(instance, (AtHomeGuestData) this.atHomeGuestDataProvider.get());
        injectDclPresentationDelegate(instance, (DCLPresentationDelegate) this.dclPresentationDelegateProvider.get());
    }

    public static MembersInjector<AtHomeBaseFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<OlciViewModelFactory> olciViewModelFactoryProvider, Provider<WorkManager> workManagerProvider, Provider<AtHomeExploreEngine> flutterManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<DCLPresentationDelegate> dclPresentationDelegateProvider) {
        return new AtHomeBaseFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, atHomeAnalyticsProvider, profileManagerProvider, athomeConfigPreferenceProvider, parkAppConfigurationProvider, fcmTokenDataProvider, authenticationManagerProvider, reservationListViewModelFactoryProvider, olciViewModelFactoryProvider, workManagerProvider, flutterManagerProvider, atHomeGuestDataProvider, dclPresentationDelegateProvider);
    }

    public static void injectAtHomeAnalytics(AtHomeBaseFragment instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }

    public static void injectProfileManager(AtHomeBaseFragment instance, ProfileManager profileManager) {
        instance.profileManager = profileManager;
    }

    public static void injectAthomeConfigPreference(AtHomeBaseFragment instance, AtHomeConfigPreference athomeConfigPreference) {
        instance.athomeConfigPreference = athomeConfigPreference;
    }

    public static void injectParkAppConfiguration(AtHomeBaseFragment instance, ParkAppConfiguration parkAppConfiguration) {
        instance.parkAppConfiguration = parkAppConfiguration;
    }

    public static void injectFcmTokenData(AtHomeBaseFragment instance, FcmTokenData fcmTokenData) {
        instance.fcmTokenData = fcmTokenData;
    }

    public static void injectAuthenticationManager(AtHomeBaseFragment instance, AuthenticationManager authenticationManager) {
        instance.authenticationManager = authenticationManager;
    }

    public static void injectReservationListViewModelFactory(AtHomeBaseFragment instance, ReservationListViewModelFactory reservationListViewModelFactory) {
        instance.reservationListViewModelFactory = reservationListViewModelFactory;
    }

    public static void injectOlciViewModelFactory(AtHomeBaseFragment instance, OlciViewModelFactory olciViewModelFactory) {
        instance.olciViewModelFactory = olciViewModelFactory;
    }

    public static void injectWorkManager(AtHomeBaseFragment instance, WorkManager workManager) {
        instance.workManager = workManager;
    }

    public static void injectFlutterManager(AtHomeBaseFragment instance, AtHomeExploreEngine flutterManager) {
        instance.flutterManager = flutterManager;
    }

    public static void injectAtHomeGuestData(AtHomeBaseFragment instance, AtHomeGuestData atHomeGuestData) {
        instance.atHomeGuestData = atHomeGuestData;
    }

    public static void injectDclPresentationDelegate(AtHomeBaseFragment instance, DCLPresentationDelegate dclPresentationDelegate) {
        instance.dclPresentationDelegate = dclPresentationDelegate;
    }
}
