package com.disney.wdpro.facilityui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaymaxFinderListFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityUIManager> facilityManagerProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;
    private final Provider<FinderListAdapter> finderListAdapterProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public BaymaxFinderListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityUIManager> provider7, Provider<FinderListAdapter> provider8, Provider<FacilityTypeContainer> provider9, Provider<FacilityConfig> provider10, Provider<ACPUtils> provider11) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.facilityManagerProvider = provider7;
        this.finderListAdapterProvider = provider8;
        this.facilityTypeContainerProvider = provider9;
        this.facilityConfigProvider = provider10;
        this.acpUtilsProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityUIManager> provider7, Provider<FinderListAdapter> provider8, Provider<FacilityTypeContainer> provider9, Provider<FacilityConfig> provider10, Provider<ACPUtils> provider11) {
        return new BaymaxFinderListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(BaymaxFinderListFragment baymaxFinderListFragment, ACPUtils aCPUtils) {
        baymaxFinderListFragment.acpUtils = aCPUtils;
    }

    public static void injectAuthenticationManager(BaymaxFinderListFragment baymaxFinderListFragment, AuthenticationManager authenticationManager) {
        baymaxFinderListFragment.authenticationManager = authenticationManager;
    }

    public static void injectFacilityConfig(BaymaxFinderListFragment baymaxFinderListFragment, FacilityConfig facilityConfig) {
        baymaxFinderListFragment.facilityConfig = facilityConfig;
    }

    public static void injectFacilityManager(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager facilityUIManager) {
        baymaxFinderListFragment.facilityManager = facilityUIManager;
    }

    public static void injectFacilityTypeContainer(BaymaxFinderListFragment baymaxFinderListFragment, FacilityTypeContainer facilityTypeContainer) {
        baymaxFinderListFragment.facilityTypeContainer = facilityTypeContainer;
    }

    public static void injectFinderListAdapter(BaymaxFinderListFragment baymaxFinderListFragment, FinderListAdapter finderListAdapter) {
        baymaxFinderListFragment.finderListAdapter = finderListAdapter;
    }

    public static void injectViewModelFactory(BaymaxFinderListFragment baymaxFinderListFragment, ViewModelProvider.Factory factory) {
        baymaxFinderListFragment.viewModelFactory = factory;
    }

    public void injectMembers(BaymaxFinderListFragment baymaxFinderListFragment) {
        BaseFragment_MembersInjector.injectBus(baymaxFinderListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(baymaxFinderListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(baymaxFinderListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(baymaxFinderListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(baymaxFinderListFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(baymaxFinderListFragment, this.viewModelFactoryProvider.get());
        injectFacilityManager(baymaxFinderListFragment, this.facilityManagerProvider.get());
        injectFinderListAdapter(baymaxFinderListFragment, this.finderListAdapterProvider.get());
        injectFacilityTypeContainer(baymaxFinderListFragment, this.facilityTypeContainerProvider.get());
        injectFacilityConfig(baymaxFinderListFragment, this.facilityConfigProvider.get());
        injectAuthenticationManager(baymaxFinderListFragment, this.authenticationManagerProvider.get());
        injectAcpUtils(baymaxFinderListFragment, this.acpUtilsProvider.get());
    }
}
