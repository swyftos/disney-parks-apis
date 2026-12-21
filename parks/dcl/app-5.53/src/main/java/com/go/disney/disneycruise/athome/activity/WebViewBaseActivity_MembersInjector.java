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
import com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModelFactory;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WebViewBaseActivity_MembersInjector implements MembersInjector<WebViewBaseActivity> {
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
    private final Provider<WebViewBaseViewModelFactory> webViewBaseViewModelFactoryProvider;

    private WebViewBaseActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<ProfileManager> profileManagerProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeStackBaseActivityViewModelFactory> viewModelFactoryProvider, Provider<WebViewBaseViewModelFactory> webViewBaseViewModelFactoryProvider) {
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
        this.webViewBaseViewModelFactoryProvider = webViewBaseViewModelFactoryProvider;
    }

    public void injectMembers(WebViewBaseActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectShipConnectivityLiveData(instance, (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectApiHeaderProvider(instance, (ApiHeaderProvider) this.apiHeaderProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectAtHomeConfigPreference(instance, (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectAtHomeNavigationListener(instance, (AtHomeNavigationListener) this.atHomeNavigationListenerProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectLandingPageIntent(instance, (Intent) this.landingPageIntentProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectOnBoardExperienceIntent(instance, (Intent) this.onBoardExperienceIntentProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectProfileManager(instance, (ProfileManager) this.profileManagerProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectProfileConfiguration(instance, (ProfileConfiguration) this.profileConfigurationProvider.get());
        AtHomeStackBaseActivity_MembersInjector.injectViewModelFactory(instance, (AtHomeStackBaseActivityViewModelFactory) this.viewModelFactoryProvider.get());
        injectWebViewBaseViewModelFactory(instance, (WebViewBaseViewModelFactory) this.webViewBaseViewModelFactoryProvider.get());
    }

    public static MembersInjector<WebViewBaseActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeNavigationListener> atHomeNavigationListenerProvider, Provider<Intent> landingPageIntentProvider, Provider<Intent> onBoardExperienceIntentProvider, Provider<ProfileManager> profileManagerProvider, Provider<ProfileConfiguration> profileConfigurationProvider, Provider<AtHomeStackBaseActivityViewModelFactory> viewModelFactoryProvider, Provider<WebViewBaseViewModelFactory> webViewBaseViewModelFactoryProvider) {
        return new WebViewBaseActivity_MembersInjector(bannerHelperProvider, busProvider, authenticationManagerProvider, shipConnectivityLiveDataProvider, atHomeAnalyticsProvider, apiHeaderProvider, atHomeConfigPreferenceProvider, atHomeNavigationListenerProvider, landingPageIntentProvider, onBoardExperienceIntentProvider, profileManagerProvider, profileConfigurationProvider, viewModelFactoryProvider, webViewBaseViewModelFactoryProvider);
    }

    public static void injectWebViewBaseViewModelFactory(WebViewBaseActivity instance, WebViewBaseViewModelFactory webViewBaseViewModelFactory) {
        instance.webViewBaseViewModelFactory = webViewBaseViewModelFactory;
    }
}
