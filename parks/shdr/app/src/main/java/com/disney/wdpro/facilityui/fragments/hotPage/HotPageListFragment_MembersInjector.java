package com.disney.wdpro.facilityui.fragments.hotPage;

import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotPageListFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<CommonsMapConfiguration> mapConfigurationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public HotPageListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.facilityUIManagerProvider = provider6;
        this.geoLocationUtilProvider = provider7;
        this.mapConfigurationProvider = provider8;
        this.locationMonitorProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FacilityUIManager> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9) {
        return new HotPageListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectFacilityUIManager(HotPageListFragment hotPageListFragment, FacilityUIManager facilityUIManager) {
        hotPageListFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectGeoLocationUtil(HotPageListFragment hotPageListFragment, GeoLocationUtil geoLocationUtil) {
        hotPageListFragment.geoLocationUtil = geoLocationUtil;
    }

    public static void injectLocationMonitor(HotPageListFragment hotPageListFragment, LocationMonitor locationMonitor) {
        hotPageListFragment.locationMonitor = locationMonitor;
    }

    public static void injectMapConfiguration(HotPageListFragment hotPageListFragment, CommonsMapConfiguration commonsMapConfiguration) {
        hotPageListFragment.mapConfiguration = commonsMapConfiguration;
    }

    public void injectMembers(HotPageListFragment hotPageListFragment) {
        BaseFragment_MembersInjector.injectBus(hotPageListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(hotPageListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(hotPageListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(hotPageListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(hotPageListFragment, this.navigationListenerProvider.get());
        injectFacilityUIManager(hotPageListFragment, this.facilityUIManagerProvider.get());
        injectGeoLocationUtil(hotPageListFragment, this.geoLocationUtilProvider.get());
        injectMapConfiguration(hotPageListFragment, this.mapConfigurationProvider.get());
        injectLocationMonitor(hotPageListFragment, this.locationMonitorProvider.get());
    }
}
