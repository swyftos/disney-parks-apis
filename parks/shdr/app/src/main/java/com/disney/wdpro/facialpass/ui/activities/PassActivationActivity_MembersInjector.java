package com.disney.wdpro.facialpass.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassActivationActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassEnvironment> environmentProvider;
    private final Provider<FacialPassConfiguration> facialPassConfigurationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public PassActivationActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassEnvironment> provider6, Provider<FacialPassConfiguration> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.environmentProvider = provider6;
        this.facialPassConfigurationProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacialPassEnvironment> provider6, Provider<FacialPassConfiguration> provider7) {
        return new PassActivationActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectEnvironment(PassActivationActivity passActivationActivity, FacialPassEnvironment facialPassEnvironment) {
        passActivationActivity.environment = facialPassEnvironment;
    }

    public static void injectFacialPassConfiguration(PassActivationActivity passActivationActivity, FacialPassConfiguration facialPassConfiguration) {
        passActivationActivity.facialPassConfiguration = facialPassConfiguration;
    }

    public void injectMembers(PassActivationActivity passActivationActivity) {
        BaseActivity_MembersInjector.injectBus(passActivationActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(passActivationActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(passActivationActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(passActivationActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(passActivationActivity, this.crashHelperProvider.get());
        injectEnvironment(passActivationActivity, this.environmentProvider.get());
        injectFacialPassConfiguration(passActivationActivity, this.facialPassConfigurationProvider.get());
    }
}
