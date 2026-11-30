package com.disney.wdpro.park.finder;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderTabFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<IncognitoModeApiClient> incognitoModeApiClientProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<CommonsMapConfiguration> mapConfigurationProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<TrackEventsSupport> trackEventsSupportProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public FinderTabFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<ACPUtils> provider8, Provider<CommonsMapConfiguration> provider9, Provider<LocationMonitor> provider10, Provider<TrackEventsSupport> provider11, Provider<IncognitoModeApiClient> provider12) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.geoLocationUtilProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.mapConfigurationProvider = provider9;
        this.locationMonitorProvider = provider10;
        this.trackEventsSupportProvider = provider11;
        this.incognitoModeApiClientProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<ACPUtils> provider8, Provider<CommonsMapConfiguration> provider9, Provider<LocationMonitor> provider10, Provider<TrackEventsSupport> provider11, Provider<IncognitoModeApiClient> provider12) {
        return new FinderTabFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(FinderTabFragment finderTabFragment, ACPUtils aCPUtils) {
        finderTabFragment.acpUtils = aCPUtils;
    }

    public static void injectGeoLocationUtil(FinderTabFragment finderTabFragment, GeoLocationUtil geoLocationUtil) {
        finderTabFragment.geoLocationUtil = geoLocationUtil;
    }

    public static void injectIncognitoModeApiClient(FinderTabFragment finderTabFragment, IncognitoModeApiClient incognitoModeApiClient) {
        finderTabFragment.incognitoModeApiClient = incognitoModeApiClient;
    }

    public static void injectLocationMonitor(FinderTabFragment finderTabFragment, LocationMonitor locationMonitor) {
        finderTabFragment.locationMonitor = locationMonitor;
    }

    public static void injectMapConfiguration(FinderTabFragment finderTabFragment, CommonsMapConfiguration commonsMapConfiguration) {
        finderTabFragment.mapConfiguration = commonsMapConfiguration;
    }

    public static void injectTrackEventsSupport(FinderTabFragment finderTabFragment, TrackEventsSupport trackEventsSupport) {
        finderTabFragment.trackEventsSupport = trackEventsSupport;
    }

    public static void injectViewModelFactory(FinderTabFragment finderTabFragment, ViewModelProvider.Factory factory) {
        finderTabFragment.viewModelFactory = factory;
    }

    public void injectMembers(FinderTabFragment finderTabFragment) {
        BaseFragment_MembersInjector.injectBus(finderTabFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(finderTabFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(finderTabFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(finderTabFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(finderTabFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(finderTabFragment, this.viewModelFactoryProvider.get());
        injectGeoLocationUtil(finderTabFragment, this.geoLocationUtilProvider.get());
        injectAcpUtils(finderTabFragment, this.acpUtilsProvider.get());
        injectMapConfiguration(finderTabFragment, this.mapConfigurationProvider.get());
        injectLocationMonitor(finderTabFragment, this.locationMonitorProvider.get());
        injectTrackEventsSupport(finderTabFragment, this.trackEventsSupportProvider.get());
        injectIncognitoModeApiClient(finderTabFragment, this.incognitoModeApiClientProvider.get());
    }
}
