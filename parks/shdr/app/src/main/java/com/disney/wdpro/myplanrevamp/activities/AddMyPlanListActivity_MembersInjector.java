package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AddMyPlanListActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public AddMyPlanListActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanSharedViewModel> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.sharedViewModelProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanSharedViewModel> provider7) {
        return new AddMyPlanListActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectSharedViewModel(AddMyPlanListActivity addMyPlanListActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        addMyPlanListActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(AddMyPlanListActivity addMyPlanListActivity, ViewModelProvider.Factory factory) {
        addMyPlanListActivity.viewModelFactory = factory;
    }

    public void injectMembers(AddMyPlanListActivity addMyPlanListActivity) {
        BaseActivity_MembersInjector.injectBus(addMyPlanListActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(addMyPlanListActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(addMyPlanListActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(addMyPlanListActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(addMyPlanListActivity, this.crashHelperProvider.get());
        injectViewModelFactory(addMyPlanListActivity, this.viewModelFactoryProvider.get());
        injectSharedViewModel(addMyPlanListActivity, this.sharedViewModelProvider.get());
    }
}
