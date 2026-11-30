package com.disney.wdpro.facilityui.fragments.navigation;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationSelectListFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FinderNaviAnalyticsTracker> naviAnalyticsTrackerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public NavigationSelectListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FinderNaviAnalyticsTracker> provider7) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.naviAnalyticsTrackerProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FinderNaviAnalyticsTracker> provider7) {
        return new NavigationSelectListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectNaviAnalyticsTracker(NavigationSelectListFragment navigationSelectListFragment, FinderNaviAnalyticsTracker finderNaviAnalyticsTracker) {
        navigationSelectListFragment.naviAnalyticsTracker = finderNaviAnalyticsTracker;
    }

    public static void injectViewModelFactory(NavigationSelectListFragment navigationSelectListFragment, ViewModelProvider.Factory factory) {
        navigationSelectListFragment.viewModelFactory = factory;
    }

    public void injectMembers(NavigationSelectListFragment navigationSelectListFragment) {
        BaseFragment_MembersInjector.injectBus(navigationSelectListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(navigationSelectListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(navigationSelectListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(navigationSelectListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(navigationSelectListFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(navigationSelectListFragment, this.viewModelFactoryProvider.get());
        injectNaviAnalyticsTracker(navigationSelectListFragment, this.naviAnalyticsTrackerProvider.get());
    }
}
