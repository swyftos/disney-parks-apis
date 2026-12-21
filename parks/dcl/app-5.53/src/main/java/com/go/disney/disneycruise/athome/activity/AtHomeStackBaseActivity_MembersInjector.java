package com.go.disney.disneycruise.athome.activity;

import android.content.Intent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModelFactory;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeStackBaseActivity_MembersInjector implements MembersInjector<AtHomeStackBaseActivity> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Intent> landingPageIntentProvider;
    private final Provider<Intent> onBoardExperienceIntentProvider;
    private final Provider<ProfileConfiguration> profileConfigurationProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<AtHomeStackBaseActivityViewModelFactory> viewModelFactoryProvider;

    private AtHomeStackBaseActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<ProfileManager> profileManagerProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeStackBaseActivityViewModelFactory> viewModelFactoryProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.atHomeNavigationListenerProvider = atHomeNavigationListenerProvider;
        this.landingPageIntentProvider = landingPageIntentProvider;
        this.onBoardExperienceIntentProvider = onBoardExperienceIntentProvider;
        this.profileManagerProvider = profileManagerProvider;
        this.profileConfigurationProvider = profileConfigurationProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
    }

    public void injectMembers(AtHomeStackBaseActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        injectBus(instance, (StickyEventBus) this.busProvider.get());
        injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectShipConnectivityLiveData(instance, (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
        injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        injectApiHeaderProvider(instance, (ApiHeaderProvider) this.apiHeaderProvider.get());
        injectAtHomeConfigPreference(instance, (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get());
        injectAtHomeNavigationListener(instance, (AtHomeNavigationListener) this.atHomeNavigationListenerProvider.get());
        injectLandingPageIntent(instance, (Intent) this.landingPageIntentProvider.get());
        injectOnBoardExperienceIntent(instance, (Intent) this.onBoardExperienceIntentProvider.get());
        injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(instance, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectViewModelFactory(instance, (AtHomeStackBaseActivityViewModelFactory) this.viewModelFactoryProvider.get());
    }

    public static MembersInjector<AtHomeStackBaseActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<ProfileManager> profileManagerProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeStackBaseActivityViewModelFactory> viewModelFactoryProvider) {
        return new AtHomeStackBaseActivity_MembersInjector(bannerHelperProvider, busProvider, authenticationManagerProvider, shipConnectivityLiveDataProvider, atHomeAnalyticsProvider, apiHeaderProvider, atHomeConfigPreferenceProvider, atHomeNavigationListenerProvider, landingPageIntentProvider, onBoardExperienceIntentProvider, profileManagerProvider, profileConfigurationProvider, viewModelFactoryProvider);
    }

    public static void injectBus(AtHomeStackBaseActivity instance, StickyEventBus bus) {
        instance.bus = bus;
    }

    public static void injectAuthenticationManager(AtHomeStackBaseActivity instance, AuthenticationManager authenticationManager) {
        instance.authenticationManager = authenticationManager;
    }

    public static void injectShipConnectivityLiveData(AtHomeStackBaseActivity instance, ShipConnectivityLiveData shipConnectivityLiveData) {
        instance.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public static void injectAtHomeAnalytics(AtHomeStackBaseActivity instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }

    public static void injectApiHeaderProvider(AtHomeStackBaseActivity instance, ApiHeaderProvider apiHeaderProvider) {
        instance.apiHeaderProvider = apiHeaderProvider;
    }

    public static void injectAtHomeConfigPreference(AtHomeStackBaseActivity instance, AtHomeConfigPreference atHomeConfigPreference) {
        instance.atHomeConfigPreference = atHomeConfigPreference;
    }

    public static void injectAtHomeNavigationListener(AtHomeStackBaseActivity instance, AtHomeNavigationListener atHomeNavigationListener) {
        instance.atHomeNavigationListener = atHomeNavigationListener;
    }

    @Named("LandingPageIntent")
    public static void injectLandingPageIntent(AtHomeStackBaseActivity instance, Intent landingPageIntent) {
        instance.landingPageIntent = landingPageIntent;
    }

    @Named("OnboardExperienceIntent")
    public static void injectOnBoardExperienceIntent(AtHomeStackBaseActivity instance, Intent onBoardExperienceIntent) {
        instance.onBoardExperienceIntent = onBoardExperienceIntent;
    }

    public static void injectProfileManager(AtHomeStackBaseActivity instance, ProfileManager profileManager) {
        instance.profileManager = profileManager;
    }

    public static void injectProfileConfiguration(AtHomeStackBaseActivity instance, ProfileConfiguration profileConfiguration) {
        instance.profileConfiguration = profileConfiguration;
    }

    public static void injectViewModelFactory(AtHomeStackBaseActivity instance, AtHomeStackBaseActivityViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
