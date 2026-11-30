package com.disney.wdpro.park.tangram;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CommonDynamicActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<HybridNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public CommonDynamicActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<HybridNavigationEntriesProvider> provider7, Provider<FacialPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<OAuthApiClient> provider10, Provider<ShareEnvironment> provider11) {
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
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<HybridNavigationEntriesProvider> provider7, Provider<FacialPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<OAuthApiClient> provider10, Provider<ShareEnvironment> provider11) {
        return new CommonDynamicActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(CommonDynamicActivity commonDynamicActivity, ACPUtils aCPUtils) {
        commonDynamicActivity.acpUtils = aCPUtils;
    }

    public static void injectFacialPassEnvironment(CommonDynamicActivity commonDynamicActivity, FacialPassEnvironment facialPassEnvironment) {
        commonDynamicActivity.facialPassEnvironment = facialPassEnvironment;
    }

    public static void injectHttpApiClient(CommonDynamicActivity commonDynamicActivity, OAuthApiClient oAuthApiClient) {
        commonDynamicActivity.httpApiClient = oAuthApiClient;
    }

    public static void injectNavigationEntriesProvider(CommonDynamicActivity commonDynamicActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        commonDynamicActivity.navigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public static void injectShareEnvironment(CommonDynamicActivity commonDynamicActivity, ShareEnvironment shareEnvironment) {
        commonDynamicActivity.shareEnvironment = shareEnvironment;
    }

    public static void injectViewModelFactory(CommonDynamicActivity commonDynamicActivity, ViewModelProvider.Factory factory) {
        commonDynamicActivity.viewModelFactory = factory;
    }

    public void injectMembers(CommonDynamicActivity commonDynamicActivity) {
        BaseActivity_MembersInjector.injectBus(commonDynamicActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(commonDynamicActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(commonDynamicActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(commonDynamicActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(commonDynamicActivity, this.crashHelperProvider.get());
        injectViewModelFactory(commonDynamicActivity, this.viewModelFactoryProvider.get());
        injectNavigationEntriesProvider(commonDynamicActivity, this.navigationEntriesProvider.get());
        injectFacialPassEnvironment(commonDynamicActivity, this.facialPassEnvironmentProvider.get());
        injectAcpUtils(commonDynamicActivity, this.acpUtilsProvider.get());
        injectHttpApiClient(commonDynamicActivity, this.httpApiClientProvider.get());
        injectShareEnvironment(commonDynamicActivity, this.shareEnvironmentProvider.get());
    }
}
