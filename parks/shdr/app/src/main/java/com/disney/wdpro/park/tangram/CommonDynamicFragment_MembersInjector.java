package com.disney.wdpro.park.tangram;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CommonDynamicFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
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

    public CommonDynamicFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11, Provider<ACPUtils> provider12) {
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
        this.acpUtilsProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11, Provider<ACPUtils> provider12) {
        return new CommonDynamicFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(CommonDynamicFragment commonDynamicFragment, ACPUtils aCPUtils) {
        commonDynamicFragment.acpUtils = aCPUtils;
    }

    public void injectMembers(CommonDynamicFragment commonDynamicFragment) {
        BaseFragment_MembersInjector.injectBus(commonDynamicFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(commonDynamicFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(commonDynamicFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(commonDynamicFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(commonDynamicFragment, this.navigationListenerProvider.get());
        BaseDynamicFragment_MembersInjector.injectViewModelFactory(commonDynamicFragment, this.viewModelFactoryProvider.get());
        BaseDynamicFragment_MembersInjector.injectGeoLocationUtil(commonDynamicFragment, this.geoLocationUtilProvider.get());
        BaseDynamicFragment_MembersInjector.injectMapConfiguration(commonDynamicFragment, this.mapConfigurationProvider.get());
        BaseDynamicFragment_MembersInjector.injectLocationMonitor(commonDynamicFragment, this.locationMonitorProvider.get());
        BaseDynamicFragment_MembersInjector.injectClickEventsSupport(commonDynamicFragment, this.clickEventsSupportProvider.get());
        BaseDynamicFragment_MembersInjector.injectTrackEventsSupport(commonDynamicFragment, this.trackEventsSupportProvider.get());
        injectAcpUtils(commonDynamicFragment, this.acpUtilsProvider.get());
    }
}
