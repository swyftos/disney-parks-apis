package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateDetailActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanRevampViewModel> myPlanRevampViewModelProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public TemplateDetailActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<ACPUtils> provider8, Provider<MyPlanRevampViewModel> provider9, Provider<MyPlanSharedViewModel> provider10, Provider<MyPlanTrackingHelper> provider11) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.myPlanRevampNavigationEntriesProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.myPlanRevampViewModelProvider = provider9;
        this.sharedViewModelProvider = provider10;
        this.myPlanTrackingHelperProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<ACPUtils> provider8, Provider<MyPlanRevampViewModel> provider9, Provider<MyPlanSharedViewModel> provider10, Provider<MyPlanTrackingHelper> provider11) {
        return new TemplateDetailActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(TemplateDetailActivity templateDetailActivity, ACPUtils aCPUtils) {
        templateDetailActivity.acpUtils = aCPUtils;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(TemplateDetailActivity templateDetailActivity, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        templateDetailActivity.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanRevampViewModel(TemplateDetailActivity templateDetailActivity, MyPlanRevampViewModel myPlanRevampViewModel) {
        templateDetailActivity.myPlanRevampViewModel = myPlanRevampViewModel;
    }

    public static void injectMyPlanTrackingHelper(TemplateDetailActivity templateDetailActivity, MyPlanTrackingHelper myPlanTrackingHelper) {
        templateDetailActivity.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectSharedViewModel(TemplateDetailActivity templateDetailActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        templateDetailActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(TemplateDetailActivity templateDetailActivity, ViewModelProvider.Factory factory) {
        templateDetailActivity.viewModelFactory = factory;
    }

    public void injectMembers(TemplateDetailActivity templateDetailActivity) {
        BaseActivity_MembersInjector.injectBus(templateDetailActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(templateDetailActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(templateDetailActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(templateDetailActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(templateDetailActivity, this.crashHelperProvider.get());
        injectViewModelFactory(templateDetailActivity, this.viewModelFactoryProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(templateDetailActivity, this.myPlanRevampNavigationEntriesProvider.get());
        injectAcpUtils(templateDetailActivity, this.acpUtilsProvider.get());
        injectMyPlanRevampViewModel(templateDetailActivity, this.myPlanRevampViewModelProvider.get());
        injectSharedViewModel(templateDetailActivity, this.sharedViewModelProvider.get());
        injectMyPlanTrackingHelper(templateDetailActivity, this.myPlanTrackingHelperProvider.get());
    }
}
