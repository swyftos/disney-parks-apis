package com.disney.wdpro.facilityui.maps;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DisneyMapFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityNavigationManager> facilityNavigationManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public DisneyMapFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacilityNavigationManager> provider7, Provider<ViewModelProvider.Factory> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.facilityNavigationManagerProvider = provider7;
        this.viewModelFactoryProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacilityNavigationManager> provider7, Provider<ViewModelProvider.Factory> provider8) {
        return new DisneyMapFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAcpUtils(DisneyMapFragment disneyMapFragment, ACPUtils aCPUtils) {
        disneyMapFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityNavigationManager(DisneyMapFragment disneyMapFragment, FacilityNavigationManager facilityNavigationManager) {
        disneyMapFragment.facilityNavigationManager = facilityNavigationManager;
    }

    public static void injectViewModelFactory(DisneyMapFragment disneyMapFragment, ViewModelProvider.Factory factory) {
        disneyMapFragment.viewModelFactory = factory;
    }

    public void injectMembers(DisneyMapFragment disneyMapFragment) {
        BaseFragment_MembersInjector.injectBus(disneyMapFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(disneyMapFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(disneyMapFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(disneyMapFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(disneyMapFragment, this.navigationListenerProvider.get());
        injectAcpUtils(disneyMapFragment, this.acpUtilsProvider.get());
        injectFacilityNavigationManager(disneyMapFragment, this.facilityNavigationManagerProvider.get());
        injectViewModelFactory(disneyMapFragment, this.viewModelFactoryProvider.get());
    }
}
