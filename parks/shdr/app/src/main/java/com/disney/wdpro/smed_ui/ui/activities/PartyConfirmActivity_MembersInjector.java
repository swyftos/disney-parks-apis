package com.disney.wdpro.smed_ui.ui.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PartyConfirmActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<HarmonyManager> harmonyManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public PartyConfirmActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.harmonyManagerProvider = provider8;
        this.harmonyAnalyticsHelperProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9) {
        return new PartyConfirmActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(PartyConfirmActivity partyConfirmActivity, ACPUtils aCPUtils) {
        partyConfirmActivity.acpUtils = aCPUtils;
    }

    public static void injectAuthenticationManager(PartyConfirmActivity partyConfirmActivity, AuthenticationManager authenticationManager) {
        partyConfirmActivity.authenticationManager = authenticationManager;
    }

    public static void injectHarmonyAnalyticsHelper(PartyConfirmActivity partyConfirmActivity, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        partyConfirmActivity.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectHarmonyManager(PartyConfirmActivity partyConfirmActivity, HarmonyManager harmonyManager) {
        partyConfirmActivity.harmonyManager = harmonyManager;
    }

    public static void injectViewModelFactory(PartyConfirmActivity partyConfirmActivity, ViewModelProvider.Factory factory) {
        partyConfirmActivity.viewModelFactory = factory;
    }

    public void injectMembers(PartyConfirmActivity partyConfirmActivity) {
        BaseActivity_MembersInjector.injectBus(partyConfirmActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(partyConfirmActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(partyConfirmActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(partyConfirmActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(partyConfirmActivity, this.crashHelperProvider.get());
        injectViewModelFactory(partyConfirmActivity, this.viewModelFactoryProvider.get());
        injectAcpUtils(partyConfirmActivity, this.acpUtilsProvider.get());
        injectAuthenticationManager(partyConfirmActivity, this.authenticationManagerProvider.get());
        injectHarmonyManager(partyConfirmActivity, this.harmonyManagerProvider.get());
        injectHarmonyAnalyticsHelper(partyConfirmActivity, this.harmonyAnalyticsHelperProvider.get());
    }
}
