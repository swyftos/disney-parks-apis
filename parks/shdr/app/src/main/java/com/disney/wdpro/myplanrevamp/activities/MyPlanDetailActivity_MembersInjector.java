package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanDetailActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanDetailActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacetCategoryConfig> provider7, Provider<MyPlanRevampNavigationEntriesProvider> provider8, Provider<MyPlanSharedViewModel> provider9, Provider<ACPUtils> provider10) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.facetCategoryConfigProvider = provider7;
        this.myPlanRevampNavigationEntriesProvider = provider8;
        this.sharedViewModelProvider = provider9;
        this.acpUtilsProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacetCategoryConfig> provider7, Provider<MyPlanRevampNavigationEntriesProvider> provider8, Provider<MyPlanSharedViewModel> provider9, Provider<ACPUtils> provider10) {
        return new MyPlanDetailActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(MyPlanDetailActivity myPlanDetailActivity, ACPUtils aCPUtils) {
        myPlanDetailActivity.acpUtils = aCPUtils;
    }

    public static void injectFacetCategoryConfig(MyPlanDetailActivity myPlanDetailActivity, FacetCategoryConfig facetCategoryConfig) {
        myPlanDetailActivity.facetCategoryConfig = facetCategoryConfig;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(MyPlanDetailActivity myPlanDetailActivity, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        myPlanDetailActivity.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectSharedViewModel(MyPlanDetailActivity myPlanDetailActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        myPlanDetailActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(MyPlanDetailActivity myPlanDetailActivity, ViewModelProvider.Factory factory) {
        myPlanDetailActivity.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanDetailActivity myPlanDetailActivity) {
        BaseActivity_MembersInjector.injectBus(myPlanDetailActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(myPlanDetailActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(myPlanDetailActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(myPlanDetailActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(myPlanDetailActivity, this.crashHelperProvider.get());
        injectViewModelFactory(myPlanDetailActivity, this.viewModelFactoryProvider.get());
        injectFacetCategoryConfig(myPlanDetailActivity, this.facetCategoryConfigProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(myPlanDetailActivity, this.myPlanRevampNavigationEntriesProvider.get());
        injectSharedViewModel(myPlanDetailActivity, this.sharedViewModelProvider.get());
        injectAcpUtils(myPlanDetailActivity, this.acpUtilsProvider.get());
    }
}
