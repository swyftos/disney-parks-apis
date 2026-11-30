package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AllPlanActivity_MembersInjector implements MembersInjector {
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

    public AllPlanActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<MyPlanSharedViewModel> provider8, Provider<MyPlanRevampNavigationEntriesProvider> provider9, Provider<MyPlanTrackingHelper> provider10) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.sharedViewModelProvider = provider8;
        this.myPlanRevampNavigationEntriesProvider = provider9;
        this.myPlanTrackingHelperProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<MyPlanSharedViewModel> provider8, Provider<MyPlanRevampNavigationEntriesProvider> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new AllPlanActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(AllPlanActivity allPlanActivity, ACPUtils aCPUtils) {
        allPlanActivity.acpUtils = aCPUtils;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(AllPlanActivity allPlanActivity, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        allPlanActivity.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(AllPlanActivity allPlanActivity, MyPlanTrackingHelper myPlanTrackingHelper) {
        allPlanActivity.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectSharedViewModel(AllPlanActivity allPlanActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        allPlanActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(AllPlanActivity allPlanActivity, ViewModelProvider.Factory factory) {
        allPlanActivity.viewModelFactory = factory;
    }

    public void injectMembers(AllPlanActivity allPlanActivity) {
        BaseActivity_MembersInjector.injectBus(allPlanActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(allPlanActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(allPlanActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(allPlanActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(allPlanActivity, this.crashHelperProvider.get());
        injectViewModelFactory(allPlanActivity, this.viewModelFactoryProvider.get());
        injectAcpUtils(allPlanActivity, this.acpUtilsProvider.get());
        injectSharedViewModel(allPlanActivity, this.sharedViewModelProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(allPlanActivity, this.myPlanRevampNavigationEntriesProvider.get());
        injectMyPlanTrackingHelper(allPlanActivity, this.myPlanTrackingHelperProvider.get());
    }
}
