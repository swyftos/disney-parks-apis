package com.disney.wdpro.smed_ui.ui.fragment;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LuckyDrawCurrentFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<HarmonyAnalyticsHelper> harmonyAnalyticsHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public LuckyDrawCurrentFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityDAO> provider6, Provider<ACPUtils> provider7, Provider<HarmonyAnalyticsHelper> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.facilityDAOProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.harmonyAnalyticsHelperProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityDAO> provider6, Provider<ACPUtils> provider7, Provider<HarmonyAnalyticsHelper> provider8) {
        return new LuckyDrawCurrentFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAcpUtils(LuckyDrawCurrentFragment luckyDrawCurrentFragment, ACPUtils aCPUtils) {
        luckyDrawCurrentFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityDAO(LuckyDrawCurrentFragment luckyDrawCurrentFragment, FacilityDAO facilityDAO) {
        luckyDrawCurrentFragment.facilityDAO = facilityDAO;
    }

    public static void injectHarmonyAnalyticsHelper(LuckyDrawCurrentFragment luckyDrawCurrentFragment, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        luckyDrawCurrentFragment.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public void injectMembers(LuckyDrawCurrentFragment luckyDrawCurrentFragment) {
        BaseFragment_MembersInjector.injectBus(luckyDrawCurrentFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(luckyDrawCurrentFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(luckyDrawCurrentFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(luckyDrawCurrentFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(luckyDrawCurrentFragment, this.navigationListenerProvider.get());
        injectFacilityDAO(luckyDrawCurrentFragment, this.facilityDAOProvider.get());
        injectAcpUtils(luckyDrawCurrentFragment, this.acpUtilsProvider.get());
        injectHarmonyAnalyticsHelper(luckyDrawCurrentFragment, this.harmonyAnalyticsHelperProvider.get());
    }
}
