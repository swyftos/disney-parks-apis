package com.disney.wdpro.zootopia_ui_lib.base;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaBaseActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public ZootopiaBaseActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5) {
        return new ZootopiaBaseActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ZootopiaBaseActivity zootopiaBaseActivity) {
        BaseActivity_MembersInjector.injectBus(zootopiaBaseActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(zootopiaBaseActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(zootopiaBaseActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(zootopiaBaseActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(zootopiaBaseActivity, this.crashHelperProvider.get());
    }
}
