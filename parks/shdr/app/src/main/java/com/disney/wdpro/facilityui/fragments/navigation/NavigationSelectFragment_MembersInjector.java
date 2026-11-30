package com.disney.wdpro.facilityui.fragments.navigation;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationSelectFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityNavigationManager> facilityNavigationManagerProvider;
    private final Provider<FinderNaviAnalyticsTracker> naviAnalyticsTrackerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public NavigationSelectFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<FinderNaviAnalyticsTracker> provider8, Provider<FacilityNavigationManager> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.viewModelFactoryProvider = provider7;
        this.naviAnalyticsTrackerProvider = provider8;
        this.facilityNavigationManagerProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<FinderNaviAnalyticsTracker> provider8, Provider<FacilityNavigationManager> provider9) {
        return new NavigationSelectFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(NavigationSelectFragment navigationSelectFragment, ACPUtils aCPUtils) {
        navigationSelectFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityNavigationManager(NavigationSelectFragment navigationSelectFragment, FacilityNavigationManager facilityNavigationManager) {
        navigationSelectFragment.facilityNavigationManager = facilityNavigationManager;
    }

    public static void injectNaviAnalyticsTracker(NavigationSelectFragment navigationSelectFragment, FinderNaviAnalyticsTracker finderNaviAnalyticsTracker) {
        navigationSelectFragment.naviAnalyticsTracker = finderNaviAnalyticsTracker;
    }

    public static void injectViewModelFactory(NavigationSelectFragment navigationSelectFragment, ViewModelProvider.Factory factory) {
        navigationSelectFragment.viewModelFactory = factory;
    }

    public void injectMembers(NavigationSelectFragment navigationSelectFragment) {
        BaseFragment_MembersInjector.injectBus(navigationSelectFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(navigationSelectFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(navigationSelectFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(navigationSelectFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(navigationSelectFragment, this.navigationListenerProvider.get());
        injectAcpUtils(navigationSelectFragment, this.acpUtilsProvider.get());
        injectViewModelFactory(navigationSelectFragment, this.viewModelFactoryProvider.get());
        injectNaviAnalyticsTracker(navigationSelectFragment, this.naviAnalyticsTrackerProvider.get());
        injectFacilityNavigationManager(navigationSelectFragment, this.facilityNavigationManagerProvider.get());
    }
}
