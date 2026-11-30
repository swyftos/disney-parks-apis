package com.disney.wdpro.facilityui.fragments.hotPage;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotPageFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public HotPageFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6, Provider<ACPUtils> provider7) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.facilityUIManagerProvider = provider6;
        this.acpUtilsProvider = provider7;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6, Provider<ACPUtils> provider7) {
        return new HotPageFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectAcpUtils(HotPageFragment hotPageFragment, ACPUtils aCPUtils) {
        hotPageFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityUIManager(HotPageFragment hotPageFragment, FacilityUIManager facilityUIManager) {
        hotPageFragment.facilityUIManager = facilityUIManager;
    }

    public void injectMembers(HotPageFragment hotPageFragment) {
        BaseFragment_MembersInjector.injectBus(hotPageFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(hotPageFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(hotPageFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(hotPageFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(hotPageFragment, this.navigationListenerProvider.get());
        injectFacilityUIManager(hotPageFragment, this.facilityUIManagerProvider.get());
        injectAcpUtils(hotPageFragment, this.acpUtilsProvider.get());
    }
}
