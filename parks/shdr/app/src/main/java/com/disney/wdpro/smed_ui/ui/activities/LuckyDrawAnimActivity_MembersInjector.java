package com.disney.wdpro.smed_ui.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LuckyDrawAnimActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<HarmonyManager> harmonyManagerProvider;
    private final Provider<HarmonyNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public LuckyDrawAnimActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<HarmonyManager> provider7, Provider<HarmonyAnalyticsHelper> provider8, Provider<HarmonyNavigationEntriesProvider> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.harmonyManagerProvider = provider7;
        this.harmonyAnalyticsHelperProvider = provider8;
        this.navigationEntriesProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<HarmonyManager> provider7, Provider<HarmonyAnalyticsHelper> provider8, Provider<HarmonyNavigationEntriesProvider> provider9) {
        return new LuckyDrawAnimActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(LuckyDrawAnimActivity luckyDrawAnimActivity, ACPUtils aCPUtils) {
        luckyDrawAnimActivity.acpUtils = aCPUtils;
    }

    public static void injectHarmonyAnalyticsHelper(LuckyDrawAnimActivity luckyDrawAnimActivity, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        luckyDrawAnimActivity.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectHarmonyManager(LuckyDrawAnimActivity luckyDrawAnimActivity, HarmonyManager harmonyManager) {
        luckyDrawAnimActivity.harmonyManager = harmonyManager;
    }

    public static void injectNavigationEntriesProvider(LuckyDrawAnimActivity luckyDrawAnimActivity, HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        luckyDrawAnimActivity.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public void injectMembers(LuckyDrawAnimActivity luckyDrawAnimActivity) {
        BaseActivity_MembersInjector.injectBus(luckyDrawAnimActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(luckyDrawAnimActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(luckyDrawAnimActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(luckyDrawAnimActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(luckyDrawAnimActivity, this.crashHelperProvider.get());
        injectAcpUtils(luckyDrawAnimActivity, this.acpUtilsProvider.get());
        injectHarmonyManager(luckyDrawAnimActivity, this.harmonyManagerProvider.get());
        injectHarmonyAnalyticsHelper(luckyDrawAnimActivity, this.harmonyAnalyticsHelperProvider.get());
        injectNavigationEntriesProvider(luckyDrawAnimActivity, this.navigationEntriesProvider.get());
    }
}
