package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EditPlanInfoActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public EditPlanInfoActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<ACPUtils> provider8, Provider<MyPlanSharedViewModel> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.myPlanRevampNavigationEntriesProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.sharedViewModelProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanRevampNavigationEntriesProvider> provider7, Provider<ACPUtils> provider8, Provider<MyPlanSharedViewModel> provider9) {
        return new EditPlanInfoActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(EditPlanInfoActivity editPlanInfoActivity, ACPUtils aCPUtils) {
        editPlanInfoActivity.acpUtils = aCPUtils;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(EditPlanInfoActivity editPlanInfoActivity, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        editPlanInfoActivity.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectSharedViewModel(EditPlanInfoActivity editPlanInfoActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        editPlanInfoActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(EditPlanInfoActivity editPlanInfoActivity, ViewModelProvider.Factory factory) {
        editPlanInfoActivity.viewModelFactory = factory;
    }

    public void injectMembers(EditPlanInfoActivity editPlanInfoActivity) {
        BaseActivity_MembersInjector.injectBus(editPlanInfoActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(editPlanInfoActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(editPlanInfoActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(editPlanInfoActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(editPlanInfoActivity, this.crashHelperProvider.get());
        injectViewModelFactory(editPlanInfoActivity, this.viewModelFactoryProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(editPlanInfoActivity, this.myPlanRevampNavigationEntriesProvider.get());
        injectAcpUtils(editPlanInfoActivity, this.acpUtilsProvider.get());
        injectSharedViewModel(editPlanInfoActivity, this.sharedViewModelProvider.get());
    }
}
