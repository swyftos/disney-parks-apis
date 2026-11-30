package com.disney.wdpro.support.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SwipeToDismissWithHeaderActivity_MembersInjector implements MembersInjector<SwipeToDismissWithHeaderActivity> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public SwipeToDismissWithHeaderActivity_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider) {
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.crashHelperProvider = crashHelperProvider;
    }

    public static MembersInjector<SwipeToDismissWithHeaderActivity> create(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider) {
        return new SwipeToDismissWithHeaderActivity_MembersInjector(busProvider, authenticationManagerProvider, navigationListenerProvider, analyticsHelperProvider, crashHelperProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SwipeToDismissWithHeaderActivity instance) {
        BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
    }
}
