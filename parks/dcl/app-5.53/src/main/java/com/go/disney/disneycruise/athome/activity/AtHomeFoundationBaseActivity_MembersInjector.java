package com.go.disney.disneycruise.athome.activity;

import android.content.Intent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModelFactory;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeFoundationBaseActivity_MembersInjector implements MembersInjector<AtHomeFoundationBaseActivity> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<Intent> landingPageIntentProvider;
    private final Provider<Intent> onBoardExperienceIntentProvider;
    private final Provider<ProfileConfiguration> profileConfigurationProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider;

    private AtHomeFoundationBaseActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider) {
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
    }

    public void injectMembers(AtHomeFoundationBaseActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        injectBus(instance, (StickyEventBus) this.busProvider.get());
        injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectShipConnectivityLiveData(instance, (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
        injectLandingPageIntent(instance, (Intent) this.landingPageIntentProvider.get());
        injectOnBoardExperienceIntent(instance, (Intent) this.onBoardExperienceIntentProvider.get());
        injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        injectApiHeaderProvider(instance, (ApiHeaderProvider) this.apiHeaderProvider.get());
        injectAthomeConfigPreference(instance, (AtHomeConfigPreference) this.athomeConfigPreferenceProvider.get());
        injectFcmTokenData(instance, (FcmTokenData) this.fcmTokenDataProvider.get());
        injectProfileConfiguration(instance, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectViewModelFactory(instance, (AtHomeFoundationBaseActivityViewModelFactory) this.viewModelFactoryProvider.get());
    }

    public static MembersInjector<AtHomeFoundationBaseActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ProfileManager> profileManagerProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> athomeConfigPreferenceProvider, Provider<FcmTokenData> fcmTokenDataProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeFoundationBaseActivityViewModelFactory> viewModelFactoryProvider) {
        return new AtHomeFoundationBaseActivity_MembersInjector(bannerHelperProvider, busProvider, authenticationManagerProvider, shipConnectivityLiveDataProvider, landingPageIntentProvider, onBoardExperienceIntentProvider, atHomeAnalyticsProvider, profileManagerProvider, apiHeaderProvider, athomeConfigPreferenceProvider, fcmTokenDataProvider, profileConfigurationProvider, viewModelFactoryProvider);
    }

    public static void injectBus(AtHomeFoundationBaseActivity instance, StickyEventBus bus) {
        instance.bus = bus;
    }

    public static void injectAuthenticationManager(AtHomeFoundationBaseActivity instance, AuthenticationManager authenticationManager) {
        instance.authenticationManager = authenticationManager;
    }

    public static void injectShipConnectivityLiveData(AtHomeFoundationBaseActivity instance, ShipConnectivityLiveData shipConnectivityLiveData) {
        instance.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    @Named("LandingPageIntent")
    public static void injectLandingPageIntent(AtHomeFoundationBaseActivity instance, Intent landingPageIntent) {
        instance.landingPageIntent = landingPageIntent;
    }

    @Named("OnboardExperienceIntent")
    public static void injectOnBoardExperienceIntent(AtHomeFoundationBaseActivity instance, Intent onBoardExperienceIntent) {
        instance.onBoardExperienceIntent = onBoardExperienceIntent;
    }

    public static void injectAtHomeAnalytics(AtHomeFoundationBaseActivity instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }

    public static void injectProfileManager(AtHomeFoundationBaseActivity instance, ProfileManager profileManager) {
        instance.profileManager = profileManager;
    }

    public static void injectApiHeaderProvider(AtHomeFoundationBaseActivity instance, ApiHeaderProvider apiHeaderProvider) {
        instance.apiHeaderProvider = apiHeaderProvider;
    }

    public static void injectAthomeConfigPreference(AtHomeFoundationBaseActivity instance, AtHomeConfigPreference athomeConfigPreference) {
        instance.athomeConfigPreference = athomeConfigPreference;
    }

    public static void injectFcmTokenData(AtHomeFoundationBaseActivity instance, FcmTokenData fcmTokenData) {
        instance.fcmTokenData = fcmTokenData;
    }

    public static void injectProfileConfiguration(AtHomeFoundationBaseActivity instance, ProfileConfiguration profileConfiguration) {
        instance.profileConfiguration = profileConfiguration;
    }

    public static void injectViewModelFactory(AtHomeFoundationBaseActivity instance, AtHomeFoundationBaseActivityViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
