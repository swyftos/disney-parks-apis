package com.go.disney.disneycruise.athome.fragment;

import androidx.work.WorkManager;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.athome.adapter.AtHomePreferenceCenterAdapter;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel;
import com.go.disney.disneycruise.athome.viewmodel.OlciViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterFragment_MembersInjector implements MembersInjector<AtHomePreferenceCenterFragment> {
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
    private final Provider<AtHomePreferenceCenterAdapter> preferenceCenterAdapterProvider;
    private final Provider<DclViewModelFactory<AtHomePreferenceCenterViewModel>> preferenceCenterViewModelFactoryProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;
    private final Provider<WorkManager> workManagerProvider;

    private AtHomePreferenceCenterFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<OlciViewModelFactory> olciViewModelFactoryProvider, Provider<WorkManager> workManagerProvider, Provider<AtHomeExploreEngine> flutterManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<DCLPresentationDelegate> dclPresentationDelegateProvider, Provider<AtHomePreferenceCenterAdapter> preferenceCenterAdapterProvider, Provider<DclViewModelFactory<AtHomePreferenceCenterViewModel>> preferenceCenterViewModelFactoryProvider) {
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
        this.preferenceCenterAdapterProvider = preferenceCenterAdapterProvider;
        this.preferenceCenterViewModelFactoryProvider = preferenceCenterViewModelFactoryProvider;
    }

    public void injectMembers(AtHomePreferenceCenterFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        AtHomeBaseFragment_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        AtHomeBaseFragment_MembersInjector.injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        AtHomeBaseFragment_MembersInjector.injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.athomeConfigPreferenceProvider.get());
        AtHomeBaseFragment_MembersInjector.injectParkAppConfiguration(instance, (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
        AtHomeBaseFragment_MembersInjector.injectFcmTokenData(instance, (FcmTokenData) this.fcmTokenDataProvider.get());
        AtHomeBaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        AtHomeBaseFragment_MembersInjector.injectReservationListViewModelFactory(instance, (ReservationListViewModelFactory) this.reservationListViewModelFactoryProvider.get());
        AtHomeBaseFragment_MembersInjector.injectOlciViewModelFactory(instance, (OlciViewModelFactory) this.olciViewModelFactoryProvider.get());
        AtHomeBaseFragment_MembersInjector.injectWorkManager(instance, (WorkManager) this.workManagerProvider.get());
        AtHomeBaseFragment_MembersInjector.injectFlutterManager(instance, (AtHomeExploreEngine) this.flutterManagerProvider.get());
        AtHomeBaseFragment_MembersInjector.injectAtHomeGuestData(instance, (AtHomeGuestData) this.atHomeGuestDataProvider.get());
        AtHomeBaseFragment_MembersInjector.injectDclPresentationDelegate(instance, (DCLPresentationDelegate) this.dclPresentationDelegateProvider.get());
        injectPreferenceCenterAdapter(instance, (AtHomePreferenceCenterAdapter) this.preferenceCenterAdapterProvider.get());
        injectPreferenceCenterViewModelFactory(instance, (DclViewModelFactory) this.preferenceCenterViewModelFactoryProvider.get());
    }

    public static MembersInjector<AtHomePreferenceCenterFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<OlciViewModelFactory> olciViewModelFactoryProvider, Provider<WorkManager> workManagerProvider, Provider<AtHomeExploreEngine> flutterManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<DCLPresentationDelegate> dclPresentationDelegateProvider, Provider<AtHomePreferenceCenterAdapter> preferenceCenterAdapterProvider, Provider<DclViewModelFactory<AtHomePreferenceCenterViewModel>> preferenceCenterViewModelFactoryProvider) {
        return new AtHomePreferenceCenterFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, atHomeAnalyticsProvider, profileManagerProvider, athomeConfigPreferenceProvider, parkAppConfigurationProvider, fcmTokenDataProvider, authenticationManagerProvider, reservationListViewModelFactoryProvider, olciViewModelFactoryProvider, workManagerProvider, flutterManagerProvider, atHomeGuestDataProvider, dclPresentationDelegateProvider, preferenceCenterAdapterProvider, preferenceCenterViewModelFactoryProvider);
    }

    public static void injectPreferenceCenterAdapter(AtHomePreferenceCenterFragment instance, AtHomePreferenceCenterAdapter preferenceCenterAdapter) {
        instance.preferenceCenterAdapter = preferenceCenterAdapter;
    }

    public static void injectPreferenceCenterViewModelFactory(AtHomePreferenceCenterFragment instance, DclViewModelFactory<AtHomePreferenceCenterViewModel> preferenceCenterViewModelFactory) {
        instance.preferenceCenterViewModelFactory = preferenceCenterViewModelFactory;
    }
}
