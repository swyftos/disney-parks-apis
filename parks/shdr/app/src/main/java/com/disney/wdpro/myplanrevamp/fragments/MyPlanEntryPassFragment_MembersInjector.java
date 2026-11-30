package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanEntryPassViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanEntryPassFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MyPlanEntryPassViewModel> myPlanEntryPassViewModelProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanEntryPassFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<MyPlanEntryPassViewModel> provider8, Provider<ViewModelProvider.Factory> provider9, Provider<MyPlanTrackingHelper> provider10) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.myPlanRevampNavigationEntriesProvider = provider7;
        this.myPlanEntryPassViewModelProvider = provider8;
        this.viewModelFactoryProvider = provider9;
        this.myPlanTrackingHelperProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<MyPlanEntryPassViewModel> provider8, Provider<ViewModelProvider.Factory> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new MyPlanEntryPassFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(MyPlanEntryPassFragment myPlanEntryPassFragment, ACPUtils aCPUtils) {
        myPlanEntryPassFragment.acpUtils = aCPUtils;
    }

    public static void injectMyPlanEntryPassViewModel(MyPlanEntryPassFragment myPlanEntryPassFragment, MyPlanEntryPassViewModel myPlanEntryPassViewModel) {
        myPlanEntryPassFragment.myPlanEntryPassViewModel = myPlanEntryPassViewModel;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(MyPlanEntryPassFragment myPlanEntryPassFragment, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        myPlanEntryPassFragment.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(MyPlanEntryPassFragment myPlanEntryPassFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        myPlanEntryPassFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectViewModelFactory(MyPlanEntryPassFragment myPlanEntryPassFragment, ViewModelProvider.Factory factory) {
        myPlanEntryPassFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanEntryPassFragment myPlanEntryPassFragment) {
        BaseFragment_MembersInjector.injectBus(myPlanEntryPassFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myPlanEntryPassFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myPlanEntryPassFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myPlanEntryPassFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myPlanEntryPassFragment, this.navigationListenerProvider.get());
        injectAcpUtils(myPlanEntryPassFragment, this.acpUtilsProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(myPlanEntryPassFragment, this.myPlanRevampNavigationEntriesProvider.get());
        injectMyPlanEntryPassViewModel(myPlanEntryPassFragment, this.myPlanEntryPassViewModelProvider.get());
        injectViewModelFactory(myPlanEntryPassFragment, this.viewModelFactoryProvider.get());
        injectMyPlanTrackingHelper(myPlanEntryPassFragment, this.myPlanTrackingHelperProvider.get());
    }
}
