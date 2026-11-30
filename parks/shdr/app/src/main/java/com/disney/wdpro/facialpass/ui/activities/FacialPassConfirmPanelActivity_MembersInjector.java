package com.disney.wdpro.facialpass.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialPassConfirmPanelActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public FacialPassConfirmPanelActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5) {
        return new FacialPassConfirmPanelActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(FacialPassConfirmPanelActivity facialPassConfirmPanelActivity) {
        BaseActivity_MembersInjector.injectBus(facialPassConfirmPanelActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(facialPassConfirmPanelActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(facialPassConfirmPanelActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(facialPassConfirmPanelActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(facialPassConfirmPanelActivity, this.crashHelperProvider.get());
    }
}
