package com.disney.wdpro.hybrid_framework.ui.fragment;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import java.util.HashMap;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HybridCommonFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<HashMap<String, HybridAction>> actionHashMapProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HybridWebViewEnvironment> environmentProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;
    private final Provider<HybridNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<HybridZootopiaProvider> zootopiaProvider;

    public HybridCommonFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<GeoLocationUtil> provider6, Provider<HashMap<String, HybridAction>> provider7, Provider<HybridWebViewEnvironment> provider8, Provider<LoginAccountManager> provider9, Provider<HybridNavigationEntriesProvider> provider10, Provider<ACPUtils> provider11, Provider<ViewModelProvider.Factory> provider12, Provider<HybridZootopiaProvider> provider13, Provider<OAuthApiClient> provider14, Provider<ShareEnvironment> provider15) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.geoLocationUtilProvider = provider6;
        this.actionHashMapProvider = provider7;
        this.environmentProvider = provider8;
        this.loginAccountManagerProvider = provider9;
        this.navigationEntriesProvider = provider10;
        this.acpUtilsProvider = provider11;
        this.viewModelFactoryProvider = provider12;
        this.zootopiaProvider = provider13;
        this.httpApiClientProvider = provider14;
        this.shareEnvironmentProvider = provider15;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<GeoLocationUtil> provider6, Provider<HashMap<String, HybridAction>> provider7, Provider<HybridWebViewEnvironment> provider8, Provider<LoginAccountManager> provider9, Provider<HybridNavigationEntriesProvider> provider10, Provider<ACPUtils> provider11, Provider<ViewModelProvider.Factory> provider12, Provider<HybridZootopiaProvider> provider13, Provider<OAuthApiClient> provider14, Provider<ShareEnvironment> provider15) {
        return new HybridCommonFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public void injectMembers(HybridCommonFragment hybridCommonFragment) {
        BaseFragment_MembersInjector.injectBus(hybridCommonFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(hybridCommonFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(hybridCommonFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(hybridCommonFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(hybridCommonFragment, this.navigationListenerProvider.get());
        HybridWebViewFragment_MembersInjector.injectGeoLocationUtil(hybridCommonFragment, this.geoLocationUtilProvider.get());
        HybridWebViewFragment_MembersInjector.injectActionHashMap(hybridCommonFragment, this.actionHashMapProvider.get());
        HybridWebViewFragment_MembersInjector.injectEnvironment(hybridCommonFragment, this.environmentProvider.get());
        HybridWebViewFragment_MembersInjector.injectLoginAccountManager(hybridCommonFragment, this.loginAccountManagerProvider.get());
        HybridWebViewFragment_MembersInjector.injectNavigationEntriesProvider(hybridCommonFragment, this.navigationEntriesProvider.get());
        HybridWebViewFragment_MembersInjector.injectAcpUtils(hybridCommonFragment, this.acpUtilsProvider.get());
        HybridWebViewFragment_MembersInjector.injectViewModelFactory(hybridCommonFragment, this.viewModelFactoryProvider.get());
        HybridWebViewFragment_MembersInjector.injectZootopiaProvider(hybridCommonFragment, this.zootopiaProvider.get());
        HybridWebViewFragment_MembersInjector.injectHttpApiClient(hybridCommonFragment, this.httpApiClientProvider.get());
        HybridWebViewFragment_MembersInjector.injectShareEnvironment(hybridCommonFragment, this.shareEnvironmentProvider.get());
    }
}
