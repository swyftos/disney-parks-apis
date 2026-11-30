package com.disney.wdpro.smed_ui.ui.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.model.SmedEnvironment;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SmedLandingActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<SmedEnvironment> environmentProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<HarmonyNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public SmedLandingActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<SmedEnvironment> provider7, Provider<ACPUtils> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<HarmonyNavigationEntriesProvider> provider10) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.environmentProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.harmonyAnalyticsHelperProvider = provider9;
        this.navigationEntriesProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<SmedEnvironment> provider7, Provider<ACPUtils> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<HarmonyNavigationEntriesProvider> provider10) {
        return new SmedLandingActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(SmedLandingActivity smedLandingActivity, ACPUtils aCPUtils) {
        smedLandingActivity.acpUtils = aCPUtils;
    }

    public static void injectEnvironment(SmedLandingActivity smedLandingActivity, SmedEnvironment smedEnvironment) {
        smedLandingActivity.environment = smedEnvironment;
    }

    public static void injectHarmonyAnalyticsHelper(SmedLandingActivity smedLandingActivity, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        smedLandingActivity.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectNavigationEntriesProvider(SmedLandingActivity smedLandingActivity, HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        smedLandingActivity.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public static void injectViewModelFactory(SmedLandingActivity smedLandingActivity, ViewModelProvider.Factory factory) {
        smedLandingActivity.viewModelFactory = factory;
    }

    public void injectMembers(SmedLandingActivity smedLandingActivity) {
        BaseActivity_MembersInjector.injectBus(smedLandingActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(smedLandingActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(smedLandingActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(smedLandingActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(smedLandingActivity, this.crashHelperProvider.get());
        injectViewModelFactory(smedLandingActivity, this.viewModelFactoryProvider.get());
        injectEnvironment(smedLandingActivity, this.environmentProvider.get());
        injectAcpUtils(smedLandingActivity, this.acpUtilsProvider.get());
        injectHarmonyAnalyticsHelper(smedLandingActivity, this.harmonyAnalyticsHelperProvider.get());
        injectNavigationEntriesProvider(smedLandingActivity, this.navigationEntriesProvider.get());
    }
}
