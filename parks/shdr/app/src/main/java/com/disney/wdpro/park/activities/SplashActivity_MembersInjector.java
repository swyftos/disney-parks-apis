package com.disney.wdpro.park.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.monitor.AnalyticsTimeTracker;
import com.disney.wdpro.facilityui.sync.SyncFacilityViewModel;
import com.disney.wdpro.focus.IPopup;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SplashActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ACPAPIClient> acpapiClientProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AppConfiguration> appConfigProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<IncognitoModeApiClient> incognitoModeApiClientProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<IPopup> popupImplProvider;
    private final Provider<Settings<?>> settingsProvider;
    private final Provider<ShareServiceManager> shareServiceManagerProvider;
    private final Provider<SyncFacilityViewModel> syncFacilityViewModelProvider;
    private final Provider<AnalyticsTimeTracker> timeTrackerProvider;

    public SplashActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<AnalyticsTimeTracker> provider6, Provider<AppConfiguration> provider7, Provider<Settings<?>> provider8, Provider<ACPAPIClient> provider9, Provider<ACPUtils> provider10, Provider<IPopup> provider11, Provider<IncognitoModeApiClient> provider12, Provider<ShareServiceManager> provider13, Provider<SyncFacilityViewModel> provider14) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.timeTrackerProvider = provider6;
        this.appConfigProvider = provider7;
        this.settingsProvider = provider8;
        this.acpapiClientProvider = provider9;
        this.acpUtilsProvider = provider10;
        this.popupImplProvider = provider11;
        this.incognitoModeApiClientProvider = provider12;
        this.shareServiceManagerProvider = provider13;
        this.syncFacilityViewModelProvider = provider14;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<AnalyticsTimeTracker> provider6, Provider<AppConfiguration> provider7, Provider<Settings<?>> provider8, Provider<ACPAPIClient> provider9, Provider<ACPUtils> provider10, Provider<IPopup> provider11, Provider<IncognitoModeApiClient> provider12, Provider<ShareServiceManager> provider13, Provider<SyncFacilityViewModel> provider14) {
        return new SplashActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
    }

    public static void injectAcpUtils(SplashActivity splashActivity, ACPUtils aCPUtils) {
        splashActivity.acpUtils = aCPUtils;
    }

    public static void injectAcpapiClient(SplashActivity splashActivity, ACPAPIClient aCPAPIClient) {
        splashActivity.acpapiClient = aCPAPIClient;
    }

    public static void injectAppConfig(SplashActivity splashActivity, AppConfiguration appConfiguration) {
        splashActivity.appConfig = appConfiguration;
    }

    public static void injectIncognitoModeApiClient(SplashActivity splashActivity, IncognitoModeApiClient incognitoModeApiClient) {
        splashActivity.incognitoModeApiClient = incognitoModeApiClient;
    }

    public static void injectPopupImpl(SplashActivity splashActivity, IPopup iPopup) {
        splashActivity.popupImpl = iPopup;
    }

    public static void injectSettings(SplashActivity splashActivity, Settings<?> settings) {
        splashActivity.settings = settings;
    }

    public static void injectShareServiceManager(SplashActivity splashActivity, ShareServiceManager shareServiceManager) {
        splashActivity.shareServiceManager = shareServiceManager;
    }

    public static void injectSyncFacilityViewModel(SplashActivity splashActivity, SyncFacilityViewModel syncFacilityViewModel) {
        splashActivity.syncFacilityViewModel = syncFacilityViewModel;
    }

    public static void injectTimeTracker(SplashActivity splashActivity, AnalyticsTimeTracker analyticsTimeTracker) {
        splashActivity.timeTracker = analyticsTimeTracker;
    }

    public void injectMembers(SplashActivity splashActivity) {
        BaseActivity_MembersInjector.injectBus(splashActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(splashActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(splashActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(splashActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(splashActivity, this.crashHelperProvider.get());
        injectTimeTracker(splashActivity, this.timeTrackerProvider.get());
        injectAppConfig(splashActivity, this.appConfigProvider.get());
        injectSettings(splashActivity, this.settingsProvider.get());
        injectAcpapiClient(splashActivity, this.acpapiClientProvider.get());
        injectAcpUtils(splashActivity, this.acpUtilsProvider.get());
        injectPopupImpl(splashActivity, this.popupImplProvider.get());
        injectIncognitoModeApiClient(splashActivity, this.incognitoModeApiClientProvider.get());
        injectShareServiceManager(splashActivity, this.shareServiceManagerProvider.get());
        injectSyncFacilityViewModel(splashActivity, this.syncFacilityViewModelProvider.get());
    }
}
