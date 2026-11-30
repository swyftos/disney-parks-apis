package com.disney.wdpro.park.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.park.tangram.CommonDynamicActivity_MembersInjector;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AboutAndRulesActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<HybridNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Settings<?>> settingsProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public AboutAndRulesActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<HybridNavigationEntriesProvider> provider7, Provider<FacialPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<OAuthApiClient> provider10, Provider<ShareEnvironment> provider11, Provider<Settings<?>> provider12) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.navigationEntriesProvider = provider7;
        this.facialPassEnvironmentProvider = provider8;
        this.acpUtilsProvider = provider9;
        this.httpApiClientProvider = provider10;
        this.shareEnvironmentProvider = provider11;
        this.settingsProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<HybridNavigationEntriesProvider> provider7, Provider<FacialPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<OAuthApiClient> provider10, Provider<ShareEnvironment> provider11, Provider<Settings<?>> provider12) {
        return new AboutAndRulesActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectSettings(AboutAndRulesActivity aboutAndRulesActivity, Settings<?> settings) {
        aboutAndRulesActivity.settings = settings;
    }

    public void injectMembers(AboutAndRulesActivity aboutAndRulesActivity) {
        BaseActivity_MembersInjector.injectBus(aboutAndRulesActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(aboutAndRulesActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(aboutAndRulesActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(aboutAndRulesActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(aboutAndRulesActivity, this.crashHelperProvider.get());
        CommonDynamicActivity_MembersInjector.injectViewModelFactory(aboutAndRulesActivity, this.viewModelFactoryProvider.get());
        CommonDynamicActivity_MembersInjector.injectNavigationEntriesProvider(aboutAndRulesActivity, this.navigationEntriesProvider.get());
        CommonDynamicActivity_MembersInjector.injectFacialPassEnvironment(aboutAndRulesActivity, this.facialPassEnvironmentProvider.get());
        CommonDynamicActivity_MembersInjector.injectAcpUtils(aboutAndRulesActivity, this.acpUtilsProvider.get());
        CommonDynamicActivity_MembersInjector.injectHttpApiClient(aboutAndRulesActivity, this.httpApiClientProvider.get());
        CommonDynamicActivity_MembersInjector.injectShareEnvironment(aboutAndRulesActivity, this.shareEnvironmentProvider.get());
        injectSettings(aboutAndRulesActivity, this.settingsProvider.get());
    }
}
