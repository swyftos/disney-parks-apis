package com.disney.wdpro.commons;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaseFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public BaseFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5) {
        return new BaseFragment_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectAnalyticsHelper(BaseFragment baseFragment, AnalyticsHelper analyticsHelper) {
        baseFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectAuthenticationManager(BaseFragment baseFragment, AuthenticationManager authenticationManager) {
        baseFragment.authenticationManager = authenticationManager;
    }

    public static void injectBus(BaseFragment baseFragment, StickyEventBus stickyEventBus) {
        baseFragment.bus = stickyEventBus;
    }

    public static void injectCrashHelper(BaseFragment baseFragment, CrashHelper crashHelper) {
        baseFragment.crashHelper = crashHelper;
    }

    public static void injectNavigationListener(BaseFragment baseFragment, Navigator.NavigationListener navigationListener) {
        baseFragment.navigationListener = navigationListener;
    }

    public void injectMembers(BaseFragment baseFragment) {
        injectBus(baseFragment, this.busProvider.get());
        injectAnalyticsHelper(baseFragment, this.analyticsHelperProvider.get());
        injectAuthenticationManager(baseFragment, this.authenticationManagerProvider.get());
        injectCrashHelper(baseFragment, this.crashHelperProvider.get());
        injectNavigationListener(baseFragment, this.navigationListenerProvider.get());
    }
}
