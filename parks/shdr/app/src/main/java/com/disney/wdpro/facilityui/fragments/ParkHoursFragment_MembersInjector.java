package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.manager.AnnualPassBlockoutManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkHoursFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AnnualPassBlockoutManager> annualPassBlockoutManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityUIManager> facilityManagerLazyProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ParkHoursManager> parkHoursManagerProvider;
    private final Provider<Time> timeProvider;

    public ParkHoursFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ParkHoursManager> provider6, Provider<AnnualPassBlockoutManager> provider7, Provider<Time> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityConfig> provider10, Provider<ACPUtils> provider11) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.parkHoursManagerProvider = provider6;
        this.annualPassBlockoutManagerProvider = provider7;
        this.timeProvider = provider8;
        this.facilityManagerLazyProvider = provider9;
        this.facilityConfigProvider = provider10;
        this.acpUtilsProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ParkHoursManager> provider6, Provider<AnnualPassBlockoutManager> provider7, Provider<Time> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityConfig> provider10, Provider<ACPUtils> provider11) {
        return new ParkHoursFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(ParkHoursFragment parkHoursFragment, ACPUtils aCPUtils) {
        parkHoursFragment.acpUtils = aCPUtils;
    }

    public static void injectAnnualPassBlockoutManager(ParkHoursFragment parkHoursFragment, AnnualPassBlockoutManager annualPassBlockoutManager) {
        parkHoursFragment.annualPassBlockoutManager = annualPassBlockoutManager;
    }

    public static void injectFacilityConfig(ParkHoursFragment parkHoursFragment, FacilityConfig facilityConfig) {
        parkHoursFragment.facilityConfig = facilityConfig;
    }

    public static void injectFacilityManagerLazy(ParkHoursFragment parkHoursFragment, Lazy lazy) {
        parkHoursFragment.facilityManagerLazy = lazy;
    }

    public static void injectParkHoursManager(ParkHoursFragment parkHoursFragment, ParkHoursManager parkHoursManager) {
        parkHoursFragment.parkHoursManager = parkHoursManager;
    }

    public static void injectTime(ParkHoursFragment parkHoursFragment, Time time) {
        parkHoursFragment.time = time;
    }

    public void injectMembers(ParkHoursFragment parkHoursFragment) {
        BaseFragment_MembersInjector.injectBus(parkHoursFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(parkHoursFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(parkHoursFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(parkHoursFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(parkHoursFragment, this.navigationListenerProvider.get());
        injectParkHoursManager(parkHoursFragment, this.parkHoursManagerProvider.get());
        injectAnnualPassBlockoutManager(parkHoursFragment, this.annualPassBlockoutManagerProvider.get());
        injectTime(parkHoursFragment, this.timeProvider.get());
        injectFacilityManagerLazy(parkHoursFragment, DoubleCheck.lazy(this.facilityManagerLazyProvider));
        injectFacilityConfig(parkHoursFragment, this.facilityConfigProvider.get());
        injectAcpUtils(parkHoursFragment, this.acpUtilsProvider.get());
    }
}
