package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanCalenderFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanCalenderFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyPlanSharedViewModel> provider8, Provider<MyPlanRevampNavigationEntriesProvider> provider9, Provider<MyPlanTrackingHelper> provider10) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.viewModelFactoryProvider = provider7;
        this.sharedViewModelProvider = provider8;
        this.myPlanRevampNavigationEntriesProvider = provider9;
        this.myPlanTrackingHelperProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyPlanSharedViewModel> provider8, Provider<MyPlanRevampNavigationEntriesProvider> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new MyPlanCalenderFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(MyPlanCalenderFragment myPlanCalenderFragment, ACPUtils aCPUtils) {
        myPlanCalenderFragment.acpUtils = aCPUtils;
    }

    public static void injectAuthenticationManager(MyPlanCalenderFragment myPlanCalenderFragment, AuthenticationManager authenticationManager) {
        myPlanCalenderFragment.authenticationManager = authenticationManager;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(MyPlanCalenderFragment myPlanCalenderFragment, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        myPlanCalenderFragment.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(MyPlanCalenderFragment myPlanCalenderFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        myPlanCalenderFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectSharedViewModel(MyPlanCalenderFragment myPlanCalenderFragment, MyPlanSharedViewModel myPlanSharedViewModel) {
        myPlanCalenderFragment.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(MyPlanCalenderFragment myPlanCalenderFragment, ViewModelProvider.Factory factory) {
        myPlanCalenderFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanCalenderFragment myPlanCalenderFragment) {
        BaseFragment_MembersInjector.injectBus(myPlanCalenderFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myPlanCalenderFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myPlanCalenderFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myPlanCalenderFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myPlanCalenderFragment, this.navigationListenerProvider.get());
        injectAcpUtils(myPlanCalenderFragment, this.acpUtilsProvider.get());
        injectViewModelFactory(myPlanCalenderFragment, this.viewModelFactoryProvider.get());
        injectSharedViewModel(myPlanCalenderFragment, this.sharedViewModelProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(myPlanCalenderFragment, this.myPlanRevampNavigationEntriesProvider.get());
        injectAuthenticationManager(myPlanCalenderFragment, this.authenticationManagerProvider.get());
        injectMyPlanTrackingHelper(myPlanCalenderFragment, this.myPlanTrackingHelperProvider.get());
    }
}
