package com.disney.wdpro.hybrid_framework.ui.activity;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.hybrid_framework.ui.HybridProvider;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HybridWebViewActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HybridWebViewEnvironment> environmentProvider;
    private final Provider<HybridProvider> hybridProvider;
    private final Provider<HybridWebViewApiClient> hybridWebViewApiClientProvider;
    private final Provider<HybridWebViewManager> hybridWebViewManagerProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;
    private final Provider<HybridNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<UserApiClient> userApiClientProvider;
    private final Provider<HybridZootopiaProvider> zootopiaProvider;

    public HybridWebViewActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<HybridNavigationEntriesProvider> provider6, Provider<HybridProvider> provider7, Provider<ACPUtils> provider8, Provider<HybridWebViewEnvironment> provider9, Provider<ProfileEnvironment> provider10, Provider<OAuthApiClient> provider11, Provider<HybridWebViewManager> provider12, Provider<ProfileManager> provider13, Provider<LoginAccountManager> provider14, Provider<HybridZootopiaProvider> provider15, Provider<UserApiClient> provider16, Provider<HybridWebViewApiClient> provider17) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.navigationEntriesProvider = provider6;
        this.hybridProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.environmentProvider = provider9;
        this.profileEnvironmentProvider = provider10;
        this.oAuthApiClientProvider = provider11;
        this.hybridWebViewManagerProvider = provider12;
        this.profileManagerProvider = provider13;
        this.loginAccountManagerProvider = provider14;
        this.zootopiaProvider = provider15;
        this.userApiClientProvider = provider16;
        this.hybridWebViewApiClientProvider = provider17;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<HybridNavigationEntriesProvider> provider6, Provider<HybridProvider> provider7, Provider<ACPUtils> provider8, Provider<HybridWebViewEnvironment> provider9, Provider<ProfileEnvironment> provider10, Provider<OAuthApiClient> provider11, Provider<HybridWebViewManager> provider12, Provider<ProfileManager> provider13, Provider<LoginAccountManager> provider14, Provider<HybridZootopiaProvider> provider15, Provider<UserApiClient> provider16, Provider<HybridWebViewApiClient> provider17) {
        return new HybridWebViewActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public static void injectAcpUtils(HybridWebViewActivity hybridWebViewActivity, ACPUtils aCPUtils) {
        hybridWebViewActivity.acpUtils = aCPUtils;
    }

    public static void injectEnvironment(HybridWebViewActivity hybridWebViewActivity, HybridWebViewEnvironment hybridWebViewEnvironment) {
        hybridWebViewActivity.environment = hybridWebViewEnvironment;
    }

    public static void injectHybridProvider(HybridWebViewActivity hybridWebViewActivity, HybridProvider hybridProvider) {
        hybridWebViewActivity.hybridProvider = hybridProvider;
    }

    public static void injectHybridWebViewApiClient(HybridWebViewActivity hybridWebViewActivity, HybridWebViewApiClient hybridWebViewApiClient) {
        hybridWebViewActivity.hybridWebViewApiClient = hybridWebViewApiClient;
    }

    public static void injectHybridWebViewManager(HybridWebViewActivity hybridWebViewActivity, HybridWebViewManager hybridWebViewManager) {
        hybridWebViewActivity.hybridWebViewManager = hybridWebViewManager;
    }

    public static void injectLoginAccountManager(HybridWebViewActivity hybridWebViewActivity, LoginAccountManager loginAccountManager) {
        hybridWebViewActivity.loginAccountManager = loginAccountManager;
    }

    public static void injectNavigationEntriesProvider(HybridWebViewActivity hybridWebViewActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        hybridWebViewActivity.navigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public static void injectOAuthApiClient(HybridWebViewActivity hybridWebViewActivity, OAuthApiClient oAuthApiClient) {
        hybridWebViewActivity.oAuthApiClient = oAuthApiClient;
    }

    public static void injectProfileEnvironment(HybridWebViewActivity hybridWebViewActivity, ProfileEnvironment profileEnvironment) {
        hybridWebViewActivity.profileEnvironment = profileEnvironment;
    }

    public static void injectProfileManager(HybridWebViewActivity hybridWebViewActivity, ProfileManager profileManager) {
        hybridWebViewActivity.profileManager = profileManager;
    }

    public static void injectUserApiClient(HybridWebViewActivity hybridWebViewActivity, UserApiClient userApiClient) {
        hybridWebViewActivity.userApiClient = userApiClient;
    }

    public static void injectZootopiaProvider(HybridWebViewActivity hybridWebViewActivity, HybridZootopiaProvider hybridZootopiaProvider) {
        hybridWebViewActivity.zootopiaProvider = hybridZootopiaProvider;
    }

    public void injectMembers(HybridWebViewActivity hybridWebViewActivity) {
        BaseActivity_MembersInjector.injectBus(hybridWebViewActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(hybridWebViewActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(hybridWebViewActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(hybridWebViewActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(hybridWebViewActivity, this.crashHelperProvider.get());
        injectNavigationEntriesProvider(hybridWebViewActivity, this.navigationEntriesProvider.get());
        injectHybridProvider(hybridWebViewActivity, this.hybridProvider.get());
        injectAcpUtils(hybridWebViewActivity, this.acpUtilsProvider.get());
        injectEnvironment(hybridWebViewActivity, this.environmentProvider.get());
        injectProfileEnvironment(hybridWebViewActivity, this.profileEnvironmentProvider.get());
        injectOAuthApiClient(hybridWebViewActivity, this.oAuthApiClientProvider.get());
        injectHybridWebViewManager(hybridWebViewActivity, this.hybridWebViewManagerProvider.get());
        injectProfileManager(hybridWebViewActivity, this.profileManagerProvider.get());
        injectLoginAccountManager(hybridWebViewActivity, this.loginAccountManagerProvider.get());
        injectZootopiaProvider(hybridWebViewActivity, this.zootopiaProvider.get());
        injectUserApiClient(hybridWebViewActivity, this.userApiClientProvider.get());
        injectHybridWebViewApiClient(hybridWebViewActivity, this.hybridWebViewApiClientProvider.get());
    }
}
