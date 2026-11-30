package com.disney.wdpro.facilityui.fragments.finders;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderFilterFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public FinderFilterFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.facilityUIManagerProvider = provider6;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6) {
        return new FinderFilterFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectFacilityUIManager(FinderFilterFragment finderFilterFragment, FacilityUIManager facilityUIManager) {
        finderFilterFragment.facilityUIManager = facilityUIManager;
    }

    public void injectMembers(FinderFilterFragment finderFilterFragment) {
        BaseFragment_MembersInjector.injectBus(finderFilterFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(finderFilterFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(finderFilterFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(finderFilterFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(finderFilterFragment, this.navigationListenerProvider.get());
        injectFacilityUIManager(finderFilterFragment, this.facilityUIManagerProvider.get());
    }
}
