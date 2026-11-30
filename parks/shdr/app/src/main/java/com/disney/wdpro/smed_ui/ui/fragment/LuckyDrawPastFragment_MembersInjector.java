package com.disney.wdpro.smed_ui.ui.fragment;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LuckyDrawPastFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<HarmonyManager> harmonyManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public LuckyDrawPastFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityDAO> provider6, Provider<ACPUtils> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.facilityDAOProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.harmonyManagerProvider = provider8;
        this.harmonyAnalyticsHelperProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityDAO> provider6, Provider<ACPUtils> provider7, Provider<HarmonyManager> provider8, Provider<HarmonyAnalyticsHelper> provider9) {
        return new LuckyDrawPastFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(LuckyDrawPastFragment luckyDrawPastFragment, ACPUtils aCPUtils) {
        luckyDrawPastFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityDAO(LuckyDrawPastFragment luckyDrawPastFragment, FacilityDAO facilityDAO) {
        luckyDrawPastFragment.facilityDAO = facilityDAO;
    }

    public static void injectHarmonyAnalyticsHelper(LuckyDrawPastFragment luckyDrawPastFragment, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        luckyDrawPastFragment.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public static void injectHarmonyManager(LuckyDrawPastFragment luckyDrawPastFragment, HarmonyManager harmonyManager) {
        luckyDrawPastFragment.harmonyManager = harmonyManager;
    }

    public void injectMembers(LuckyDrawPastFragment luckyDrawPastFragment) {
        BaseFragment_MembersInjector.injectBus(luckyDrawPastFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(luckyDrawPastFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(luckyDrawPastFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(luckyDrawPastFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(luckyDrawPastFragment, this.navigationListenerProvider.get());
        injectFacilityDAO(luckyDrawPastFragment, this.facilityDAOProvider.get());
        injectAcpUtils(luckyDrawPastFragment, this.acpUtilsProvider.get());
        injectHarmonyManager(luckyDrawPastFragment, this.harmonyManagerProvider.get());
        injectHarmonyAnalyticsHelper(luckyDrawPastFragment, this.harmonyAnalyticsHelperProvider.get());
    }
}
