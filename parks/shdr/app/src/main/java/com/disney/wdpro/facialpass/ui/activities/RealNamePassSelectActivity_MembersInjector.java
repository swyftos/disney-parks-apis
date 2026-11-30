package com.disney.wdpro.facialpass.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealNamePassSelectActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassConfiguration> facialPassConfigurationProvider;
    private final Provider<HybridNavigationEntriesProvider> hybridNavigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public RealNamePassSelectActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassConfiguration> provider6, Provider<HybridNavigationEntriesProvider> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.facialPassConfigurationProvider = provider6;
        this.hybridNavigationEntriesProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassConfiguration> provider6, Provider<HybridNavigationEntriesProvider> provider7) {
        return new RealNamePassSelectActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectFacialPassConfiguration(RealNamePassSelectActivity realNamePassSelectActivity, FacialPassConfiguration facialPassConfiguration) {
        realNamePassSelectActivity.facialPassConfiguration = facialPassConfiguration;
    }

    public static void injectHybridNavigationEntriesProvider(RealNamePassSelectActivity realNamePassSelectActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        realNamePassSelectActivity.hybridNavigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public void injectMembers(RealNamePassSelectActivity realNamePassSelectActivity) {
        BaseActivity_MembersInjector.injectBus(realNamePassSelectActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(realNamePassSelectActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(realNamePassSelectActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(realNamePassSelectActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(realNamePassSelectActivity, this.crashHelperProvider.get());
        injectFacialPassConfiguration(realNamePassSelectActivity, this.facialPassConfigurationProvider.get());
        injectHybridNavigationEntriesProvider(realNamePassSelectActivity, this.hybridNavigationEntriesProvider.get());
    }
}
