package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateListActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public TemplateListActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanTrackingHelper> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.myPlanTrackingHelperProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanTrackingHelper> provider7) {
        return new TemplateListActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectMyPlanTrackingHelper(TemplateListActivity templateListActivity, MyPlanTrackingHelper myPlanTrackingHelper) {
        templateListActivity.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectViewModelFactory(TemplateListActivity templateListActivity, ViewModelProvider.Factory factory) {
        templateListActivity.viewModelFactory = factory;
    }

    public void injectMembers(TemplateListActivity templateListActivity) {
        BaseActivity_MembersInjector.injectBus(templateListActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(templateListActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(templateListActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(templateListActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(templateListActivity, this.crashHelperProvider.get());
        injectViewModelFactory(templateListActivity, this.viewModelFactoryProvider.get());
        injectMyPlanTrackingHelper(templateListActivity, this.myPlanTrackingHelperProvider.get());
    }
}
