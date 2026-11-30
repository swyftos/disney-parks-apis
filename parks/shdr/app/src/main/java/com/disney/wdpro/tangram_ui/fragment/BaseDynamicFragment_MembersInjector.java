package com.disney.wdpro.tangram_ui.fragment;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BaseDynamicFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<ClickEventsSupport> clickEventsSupportProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<CommonsMapConfiguration> mapConfigurationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<TrackEventsSupport> trackEventsSupportProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public BaseDynamicFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.geoLocationUtilProvider = provider7;
        this.mapConfigurationProvider = provider8;
        this.locationMonitorProvider = provider9;
        this.clickEventsSupportProvider = provider10;
        this.trackEventsSupportProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11) {
        return new BaseDynamicFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectClickEventsSupport(BaseDynamicFragment baseDynamicFragment, ClickEventsSupport clickEventsSupport) {
        baseDynamicFragment.clickEventsSupport = clickEventsSupport;
    }

    public static void injectGeoLocationUtil(BaseDynamicFragment baseDynamicFragment, GeoLocationUtil geoLocationUtil) {
        baseDynamicFragment.geoLocationUtil = geoLocationUtil;
    }

    public static void injectLocationMonitor(BaseDynamicFragment baseDynamicFragment, LocationMonitor locationMonitor) {
        baseDynamicFragment.locationMonitor = locationMonitor;
    }

    public static void injectMapConfiguration(BaseDynamicFragment baseDynamicFragment, CommonsMapConfiguration commonsMapConfiguration) {
        baseDynamicFragment.mapConfiguration = commonsMapConfiguration;
    }

    public static void injectTrackEventsSupport(BaseDynamicFragment baseDynamicFragment, TrackEventsSupport trackEventsSupport) {
        baseDynamicFragment.trackEventsSupport = trackEventsSupport;
    }

    public static void injectViewModelFactory(BaseDynamicFragment baseDynamicFragment, ViewModelProvider.Factory factory) {
        baseDynamicFragment.viewModelFactory = factory;
    }

    public void injectMembers(BaseDynamicFragment baseDynamicFragment) {
        BaseFragment_MembersInjector.injectBus(baseDynamicFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(baseDynamicFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(baseDynamicFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(baseDynamicFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(baseDynamicFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(baseDynamicFragment, this.viewModelFactoryProvider.get());
        injectGeoLocationUtil(baseDynamicFragment, this.geoLocationUtilProvider.get());
        injectMapConfiguration(baseDynamicFragment, this.mapConfigurationProvider.get());
        injectLocationMonitor(baseDynamicFragment, this.locationMonitorProvider.get());
        injectClickEventsSupport(baseDynamicFragment, this.clickEventsSupportProvider.get());
        injectTrackEventsSupport(baseDynamicFragment, this.trackEventsSupportProvider.get());
    }
}
