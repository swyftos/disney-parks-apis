package com.disney.wdpro.support.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FoundationStackActivity_MembersInjector implements MembersInjector<FoundationStackActivity> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Time> timeProvider;

    public FoundationStackActivity_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<Time> timeProvider) {
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.timeProvider = timeProvider;
    }

    public static MembersInjector<FoundationStackActivity> create(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<Time> timeProvider) {
        return new FoundationStackActivity_MembersInjector(busProvider, authenticationManagerProvider, navigationListenerProvider, analyticsHelperProvider, crashHelperProvider, timeProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FoundationStackActivity instance) {
        BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        injectTime(instance, (Time) this.timeProvider.get());
    }

    public static void injectTime(FoundationStackActivity instance, Time time) {
        instance.time = time;
    }
}
