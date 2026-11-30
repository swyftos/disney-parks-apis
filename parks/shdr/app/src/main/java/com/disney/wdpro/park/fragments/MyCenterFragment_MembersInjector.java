package com.disney.wdpro.park.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.park.model.TokenModel;
import com.disney.wdpro.park.tangram.CommonDynamicFragment_MembersInjector;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyCenterFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<ClickEventsSupport> clickEventsSupportProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;
    private final Provider<CommonsMapConfiguration> mapConfigurationProvider;
    private final Provider<MyCenterUserInfoManager> myCenterUserInfoManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<TokenModel> tokenModelProvider;
    private final Provider<TrackEventsSupport> trackEventsSupportProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyCenterFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11, Provider<ACPUtils> provider12, Provider<MyCenterUserInfoManager> provider13, Provider<ProfileManager> provider14, Provider<TokenModel> provider15, Provider<LoginAccountManager> provider16) {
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
        this.myCenterUserInfoManagerProvider = provider13;
        this.profileManagerProvider = provider14;
        this.tokenModelProvider = provider15;
        this.loginAccountManagerProvider = provider16;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GeoLocationUtil> provider7, Provider<CommonsMapConfiguration> provider8, Provider<LocationMonitor> provider9, Provider<ClickEventsSupport> provider10, Provider<TrackEventsSupport> provider11, Provider<ACPUtils> provider12, Provider<MyCenterUserInfoManager> provider13, Provider<ProfileManager> provider14, Provider<TokenModel> provider15, Provider<LoginAccountManager> provider16) {
        return new MyCenterFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static void injectLoginAccountManager(MyCenterFragment myCenterFragment, LoginAccountManager loginAccountManager) {
        myCenterFragment.loginAccountManager = loginAccountManager;
    }

    public static void injectMyCenterUserInfoManager(MyCenterFragment myCenterFragment, MyCenterUserInfoManager myCenterUserInfoManager) {
        myCenterFragment.myCenterUserInfoManager = myCenterUserInfoManager;
    }

    public static void injectProfileManager(MyCenterFragment myCenterFragment, ProfileManager profileManager) {
        myCenterFragment.profileManager = profileManager;
    }

    public static void injectTokenModel(MyCenterFragment myCenterFragment, TokenModel tokenModel) {
        myCenterFragment.tokenModel = tokenModel;
    }

    public void injectMembers(MyCenterFragment myCenterFragment) {
        BaseFragment_MembersInjector.injectBus(myCenterFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myCenterFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myCenterFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myCenterFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myCenterFragment, this.navigationListenerProvider.get());
        BaseDynamicFragment_MembersInjector.injectViewModelFactory(myCenterFragment, this.viewModelFactoryProvider.get());
        BaseDynamicFragment_MembersInjector.injectGeoLocationUtil(myCenterFragment, this.geoLocationUtilProvider.get());
        BaseDynamicFragment_MembersInjector.injectMapConfiguration(myCenterFragment, this.mapConfigurationProvider.get());
        BaseDynamicFragment_MembersInjector.injectLocationMonitor(myCenterFragment, this.locationMonitorProvider.get());
        BaseDynamicFragment_MembersInjector.injectClickEventsSupport(myCenterFragment, this.clickEventsSupportProvider.get());
        BaseDynamicFragment_MembersInjector.injectTrackEventsSupport(myCenterFragment, this.trackEventsSupportProvider.get());
        CommonDynamicFragment_MembersInjector.injectAcpUtils(myCenterFragment, this.acpUtilsProvider.get());
        injectMyCenterUserInfoManager(myCenterFragment, this.myCenterUserInfoManagerProvider.get());
        injectProfileManager(myCenterFragment, this.profileManagerProvider.get());
        injectTokenModel(myCenterFragment, this.tokenModelProvider.get());
        injectLoginAccountManager(myCenterFragment, this.loginAccountManagerProvider.get());
    }
}
