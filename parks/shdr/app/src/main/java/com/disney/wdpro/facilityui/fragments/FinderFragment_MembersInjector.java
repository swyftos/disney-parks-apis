package com.disney.wdpro.facilityui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilitySearchManager> facilitySearchManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public FinderFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityConfig> provider7, Provider<FacilitySearchManager> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.facilityConfigProvider = provider7;
        this.facilitySearchManagerProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityConfig> provider7, Provider<FacilitySearchManager> provider8) {
        return new FinderFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAnalyticsHelper(FinderFragment finderFragment, AnalyticsHelper analyticsHelper) {
        finderFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectFacilityConfig(FinderFragment finderFragment, FacilityConfig facilityConfig) {
        finderFragment.facilityConfig = facilityConfig;
    }

    public static void injectFacilitySearchManager(FinderFragment finderFragment, FacilitySearchManager facilitySearchManager) {
        finderFragment.facilitySearchManager = facilitySearchManager;
    }

    public static void injectViewModelFactory(FinderFragment finderFragment, ViewModelProvider.Factory factory) {
        finderFragment.viewModelFactory = factory;
    }

    public void injectMembers(FinderFragment finderFragment) {
        BaseFragment_MembersInjector.injectBus(finderFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(finderFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(finderFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(finderFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(finderFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(finderFragment, this.viewModelFactoryProvider.get());
        injectFacilityConfig(finderFragment, this.facilityConfigProvider.get());
        injectAnalyticsHelper(finderFragment, this.analyticsHelperProvider.get());
        injectFacilitySearchManager(finderFragment, this.facilitySearchManagerProvider.get());
    }
}
