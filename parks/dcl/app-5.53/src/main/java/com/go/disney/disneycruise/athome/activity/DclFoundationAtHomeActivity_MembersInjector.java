package com.go.disney.disneycruise.athome.activity;

import android.content.Intent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclFoundationAtHomeActivity_MembersInjector implements MembersInjector<DclFoundationAtHomeActivity> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<ApiHeaderProvider> apiHeaderProvider2;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<AtHomeExploreEngine> flutterAtHomeManagerProvider;
    private final Provider<JourneyDashboardEngine> flutterJourneyDashboardManagerProvider;
    private final Provider<AtHomeFolioViewModelFactory> folioViewModelFactoryProvider;
    private final Provider<Intent> landingPageIntentProvider;
    private final Provider<Intent> landingPageIntentProvider2;
    private final Provider<Intent> onBoardExperienceIntentProvider;
    private final Provider<ProfileConfiguration> profileConfigurationProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ProxyConfigurations> proxyConfigurationsProvider;
    private final Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider;
    private final Provider<Settings> settingsProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider;
    private final Provider<AtHomeFoundationActivityViewModelFactory> viewModelFactoryProvider2;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclFoundationAtHomeActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<AtHomeFoundationActivityViewModelFactory> viewModelFactoryProvider2, Provider<AtHomeFolioViewModelFactory> folioViewModelFactoryProvider, Provider<AtHomeExploreEngine> flutterAtHomeManagerProvider, Provider<JourneyDashboardEngine> flutterJourneyDashboardManagerProvider, Provider<Settings> settingsProvider, Provider<ApiHeaderProvider> apiHeaderProvider2, Provider<ProxyConfigurations> proxyConfigurationsProvider, Provider<Intent> landingPageIntentProvider2, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.landingPageIntentProvider = landingPageIntentProvider;
        this.onBoardExperienceIntentProvider = onBoardExperienceIntentProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.profileManagerProvider = profileManagerProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.athomeConfigPreferenceProvider = athomeConfigPreferenceProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
        this.profileConfigurationProvider = profileConfigurationProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.reservationListViewModelFactoryProvider = reservationListViewModelFactoryProvider;
        this.viewModelFactoryProvider2 = viewModelFactoryProvider2;
        this.folioViewModelFactoryProvider = folioViewModelFactoryProvider;
        this.flutterAtHomeManagerProvider = flutterAtHomeManagerProvider;
        this.flutterJourneyDashboardManagerProvider = flutterJourneyDashboardManagerProvider;
        this.settingsProvider = settingsProvider;
        this.apiHeaderProvider2 = apiHeaderProvider2;
        this.proxyConfigurationsProvider = proxyConfigurationsProvider;
        this.landingPageIntentProvider2 = landingPageIntentProvider2;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    public void injectMembers(DclFoundationAtHomeActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance, (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectLandingPageIntent(instance, (Intent) this.landingPageIntentProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance, (Intent) this.onBoardExperienceIntentProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectApiHeaderProvider(instance, (ApiHeaderProvider) this.apiHeaderProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.athomeConfigPreferenceProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectFcmTokenData(instance, (FcmTokenData) this.fcmTokenDataProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.profileConfigurationProvider.get());
        AtHomeFoundationBaseActivity_MembersInjector.injectViewModelFactory(instance, (AtHomeFoundationBaseActivityViewModelFactory) this.viewModelFactoryProvider.get());
        injectReservationListViewModelFactory(instance, (ReservationListViewModelFactory) this.reservationListViewModelFactoryProvider.get());
        injectViewModelFactory(instance, (AtHomeFoundationActivityViewModelFactory) this.viewModelFactoryProvider2.get());
        injectFolioViewModelFactory(instance, (AtHomeFolioViewModelFactory) this.folioViewModelFactoryProvider.get());
        injectFlutterAtHomeManager(instance, (AtHomeExploreEngine) this.flutterAtHomeManagerProvider.get());
        injectFlutterJourneyDashboardManager(instance, (JourneyDashboardEngine) this.flutterJourneyDashboardManagerProvider.get());
        injectSettings(instance, (Settings) this.settingsProvider.get());
        injectApiHeaderProvider(instance, (ApiHeaderProvider) this.apiHeaderProvider2.get());
        injectProxyConfigurations(instance, (ProxyConfigurations) this.proxyConfigurationsProvider.get());
        injectLandingPageIntent(instance, (Intent) this.landingPageIntentProvider2.get());
        injectAtHomeGuestData(instance, (AtHomeGuestData) this.atHomeGuestDataProvider.get());
        injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
    }

    public static MembersInjector<DclFoundationAtHomeActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider, Provider<ReservationListViewModelFactory> reservationListViewModelFactoryProvider, Provider<AtHomeFoundationActivityViewModelFactory> viewModelFactoryProvider2, Provider<AtHomeFolioViewModelFactory> folioViewModelFactoryProvider, Provider<AtHomeExploreEngine> flutterAtHomeManagerProvider, Provider<JourneyDashboardEngine> flutterJourneyDashboardManagerProvider, Provider<Settings> settingsProvider, Provider<ApiHeaderProvider> apiHeaderProvider2, Provider<ProxyConfigurations> proxyConfigurationsProvider, Provider<Intent> landingPageIntentProvider2, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        return new DclFoundationAtHomeActivity_MembersInjector(bannerHelperProvider, busProvider, authenticationManagerProvider, shipConnectivityLiveDataProvider, landingPageIntentProvider, onBoardExperienceIntentProvider, atHomeAnalyticsProvider, profileManagerProvider, apiHeaderProvider, athomeConfigPreferenceProvider, fcmTokenDataProvider, profileConfigurationProvider, viewModelFactoryProvider, reservationListViewModelFactoryProvider, viewModelFactoryProvider2, folioViewModelFactoryProvider, flutterAtHomeManagerProvider, flutterJourneyDashboardManagerProvider, settingsProvider, apiHeaderProvider2, proxyConfigurationsProvider, landingPageIntentProvider2, atHomeGuestDataProvider, voyageShipDataProvider);
    }

    public static void injectReservationListViewModelFactory(DclFoundationAtHomeActivity instance, ReservationListViewModelFactory reservationListViewModelFactory) {
        instance.reservationListViewModelFactory = reservationListViewModelFactory;
    }

    public static void injectViewModelFactory(DclFoundationAtHomeActivity instance, AtHomeFoundationActivityViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectFolioViewModelFactory(DclFoundationAtHomeActivity instance, AtHomeFolioViewModelFactory folioViewModelFactory) {
        instance.folioViewModelFactory = folioViewModelFactory;
    }

    public static void injectFlutterAtHomeManager(DclFoundationAtHomeActivity instance, AtHomeExploreEngine flutterAtHomeManager) {
        instance.flutterAtHomeManager = flutterAtHomeManager;
    }

    public static void injectFlutterJourneyDashboardManager(DclFoundationAtHomeActivity instance, JourneyDashboardEngine flutterJourneyDashboardManager) {
        instance.flutterJourneyDashboardManager = flutterJourneyDashboardManager;
    }

    public static void injectSettings(DclFoundationAtHomeActivity instance, Settings settings) {
        instance.settings = settings;
    }

    public static void injectApiHeaderProvider(DclFoundationAtHomeActivity instance, ApiHeaderProvider apiHeaderProvider) {
        instance.apiHeaderProvider = apiHeaderProvider;
    }

    public static void injectProxyConfigurations(DclFoundationAtHomeActivity instance, ProxyConfigurations proxyConfigurations) {
        instance.proxyConfigurations = proxyConfigurations;
    }

    @Named("LandingPageIntent")
    public static void injectLandingPageIntent(DclFoundationAtHomeActivity instance, Intent landingPageIntent) {
        instance.landingPageIntent = landingPageIntent;
    }

    public static void injectAtHomeGuestData(DclFoundationAtHomeActivity instance, AtHomeGuestData atHomeGuestData) {
        instance.atHomeGuestData = atHomeGuestData;
    }

    public static void injectVoyageShipData(DclFoundationAtHomeActivity instance, VoyageShipData voyageShipData) {
        instance.voyageShipData = voyageShipData;
    }
}
