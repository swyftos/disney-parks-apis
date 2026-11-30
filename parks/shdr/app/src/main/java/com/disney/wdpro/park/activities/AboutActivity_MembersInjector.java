package com.disney.wdpro.park.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.helpers.LegalNavigation;
import com.disney.wdpro.support.AppConfiguration;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AboutActivity_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AppConfiguration> appConfigProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<LegalNavigation> legalNavigationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public AboutActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<AppConfiguration> provider6, Provider<LegalNavigation> provider7) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.appConfigProvider = provider6;
        this.legalNavigationProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<AppConfiguration> provider6, Provider<LegalNavigation> provider7) {
        return new AboutActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectAppConfig(AboutActivity aboutActivity, AppConfiguration appConfiguration) {
        aboutActivity.appConfig = appConfiguration;
    }

    public static void injectLegalNavigation(AboutActivity aboutActivity, LegalNavigation legalNavigation) {
        aboutActivity.legalNavigation = legalNavigation;
    }

    public void injectMembers(AboutActivity aboutActivity) {
        BaseActivity_MembersInjector.injectBus(aboutActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(aboutActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(aboutActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(aboutActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(aboutActivity, this.crashHelperProvider.get());
        injectAppConfig(aboutActivity, this.appConfigProvider.get());
        injectLegalNavigation(aboutActivity, this.legalNavigationProvider.get());
    }
}
