package com.disney.wdpro.smed_ui.ui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LuckyDrawResultActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<HarmonyManager> harmonyManagerProvider;
    private final Provider<HarmonyNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Time> timeProvider;

    public LuckyDrawResultActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Time> provider6, Provider<FacilityDAO> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<ACPUtils> provider10, Provider<HarmonyNavigationEntriesProvider> provider11) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.timeProvider = provider6;
        this.facilityDAOProvider = provider7;
        this.harmonyManagerProvider = provider8;
        this.harmonyAnalyticsHelperProvider = provider9;
        this.acpUtilsProvider = provider10;
        this.navigationEntriesProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Time> provider6, Provider<FacilityDAO> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<ACPUtils> provider10, Provider<HarmonyNavigationEntriesProvider> provider11) {
        return new LuckyDrawResultActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(LuckyDrawResultActivity luckyDrawResultActivity, ACPUtils aCPUtils) {
        luckyDrawResultActivity.acpUtils = aCPUtils;
    }

    public static void injectFacilityDAO(LuckyDrawResultActivity luckyDrawResultActivity, FacilityDAO facilityDAO) {
        luckyDrawResultActivity.facilityDAO = facilityDAO;
    }

    public static void injectHarmonyAnalyticsHelper(LuckyDrawResultActivity luckyDrawResultActivity, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        luckyDrawResultActivity.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectHarmonyManager(LuckyDrawResultActivity luckyDrawResultActivity, HarmonyManager harmonyManager) {
        luckyDrawResultActivity.harmonyManager = harmonyManager;
    }

    public static void injectNavigationEntriesProvider(LuckyDrawResultActivity luckyDrawResultActivity, HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        luckyDrawResultActivity.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public static void injectTime(LuckyDrawResultActivity luckyDrawResultActivity, Time time) {
        luckyDrawResultActivity.time = time;
    }

    public void injectMembers(LuckyDrawResultActivity luckyDrawResultActivity) {
        BaseActivity_MembersInjector.injectBus(luckyDrawResultActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(luckyDrawResultActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(luckyDrawResultActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(luckyDrawResultActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(luckyDrawResultActivity, this.crashHelperProvider.get());
        injectTime(luckyDrawResultActivity, this.timeProvider.get());
        injectFacilityDAO(luckyDrawResultActivity, this.facilityDAOProvider.get());
        injectHarmonyManager(luckyDrawResultActivity, this.harmonyManagerProvider.get());
        injectHarmonyAnalyticsHelper(luckyDrawResultActivity, this.harmonyAnalyticsHelperProvider.get());
        injectAcpUtils(luckyDrawResultActivity, this.acpUtilsProvider.get());
        injectNavigationEntriesProvider(luckyDrawResultActivity, this.navigationEntriesProvider.get());
    }
}
