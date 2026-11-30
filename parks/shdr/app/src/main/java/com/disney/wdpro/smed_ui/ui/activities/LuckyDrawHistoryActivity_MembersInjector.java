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
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LuckyDrawHistoryActivity_MembersInjector implements MembersInjector {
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

    public LuckyDrawHistoryActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Time> provider6, Provider<FacilityDAO> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<HarmonyNavigationEntriesProvider> provider10) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.timeProvider = provider6;
        this.facilityDAOProvider = provider7;
        this.harmonyManagerProvider = provider8;
        this.harmonyAnalyticsHelperProvider = provider9;
        this.navigationEntriesProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<Time> provider6, Provider<FacilityDAO> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9, Provider<HarmonyNavigationEntriesProvider> provider10) {
        return new LuckyDrawHistoryActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectFacilityDAO(LuckyDrawHistoryActivity luckyDrawHistoryActivity, FacilityDAO facilityDAO) {
        luckyDrawHistoryActivity.facilityDAO = facilityDAO;
    }

    public static void injectHarmonyAnalyticsHelper(LuckyDrawHistoryActivity luckyDrawHistoryActivity, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        luckyDrawHistoryActivity.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectHarmonyManager(LuckyDrawHistoryActivity luckyDrawHistoryActivity, HarmonyManager harmonyManager) {
        luckyDrawHistoryActivity.harmonyManager = harmonyManager;
    }

    public static void injectNavigationEntriesProvider(LuckyDrawHistoryActivity luckyDrawHistoryActivity, HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        luckyDrawHistoryActivity.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public static void injectTime(LuckyDrawHistoryActivity luckyDrawHistoryActivity, Time time) {
        luckyDrawHistoryActivity.time = time;
    }

    public void injectMembers(LuckyDrawHistoryActivity luckyDrawHistoryActivity) {
        BaseActivity_MembersInjector.injectBus(luckyDrawHistoryActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(luckyDrawHistoryActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(luckyDrawHistoryActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(luckyDrawHistoryActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(luckyDrawHistoryActivity, this.crashHelperProvider.get());
        injectTime(luckyDrawHistoryActivity, this.timeProvider.get());
        injectFacilityDAO(luckyDrawHistoryActivity, this.facilityDAOProvider.get());
        injectHarmonyManager(luckyDrawHistoryActivity, this.harmonyManagerProvider.get());
        injectHarmonyAnalyticsHelper(luckyDrawHistoryActivity, this.harmonyAnalyticsHelperProvider.get());
        injectNavigationEntriesProvider(luckyDrawHistoryActivity, this.navigationEntriesProvider.get());
    }
}
