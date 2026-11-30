package com.disney.wdpro.facilityui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment_MembersInjector;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaymaxMapFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityDAO> facilityDaoProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityNavigationManager> facilityNavigationManagerProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public BaymaxMapFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacilityNavigationManager> provider7, Provider<ViewModelProvider.Factory> provider8, Provider<FacilityLocationRule> provider9, Provider<FacilityStatusRule> provider10, Provider<FacilityConfig> provider11, Provider<FacilityDAO> provider12, Provider<FacilityUIManager> provider13, Provider<GeoLocationUtil> provider14, Provider<FinderShareViewModel> provider15) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.facilityNavigationManagerProvider = provider7;
        this.viewModelFactoryProvider = provider8;
        this.facilityLocationRuleProvider = provider9;
        this.facilityStatusRuleProvider = provider10;
        this.facilityConfigProvider = provider11;
        this.facilityDaoProvider = provider12;
        this.facilityUIManagerProvider = provider13;
        this.geoLocationUtilProvider = provider14;
        this.finderShareViewModelProvider = provider15;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacilityNavigationManager> provider7, Provider<ViewModelProvider.Factory> provider8, Provider<FacilityLocationRule> provider9, Provider<FacilityStatusRule> provider10, Provider<FacilityConfig> provider11, Provider<FacilityDAO> provider12, Provider<FacilityUIManager> provider13, Provider<GeoLocationUtil> provider14, Provider<FinderShareViewModel> provider15) {
        return new BaymaxMapFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static void injectFacilityConfig(BaymaxMapFragment baymaxMapFragment, FacilityConfig facilityConfig) {
        baymaxMapFragment.facilityConfig = facilityConfig;
    }

    public static void injectFacilityDao(BaymaxMapFragment baymaxMapFragment, FacilityDAO facilityDAO) {
        baymaxMapFragment.facilityDao = facilityDAO;
    }

    public static void injectFacilityLocationRule(BaymaxMapFragment baymaxMapFragment, FacilityLocationRule facilityLocationRule) {
        baymaxMapFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectFacilityStatusRule(BaymaxMapFragment baymaxMapFragment, FacilityStatusRule facilityStatusRule) {
        baymaxMapFragment.facilityStatusRule = facilityStatusRule;
    }

    public static void injectFacilityUIManager(BaymaxMapFragment baymaxMapFragment, FacilityUIManager facilityUIManager) {
        baymaxMapFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectFinderShareViewModel(BaymaxMapFragment baymaxMapFragment, FinderShareViewModel finderShareViewModel) {
        baymaxMapFragment.finderShareViewModel = finderShareViewModel;
    }

    public static void injectGeoLocationUtil(BaymaxMapFragment baymaxMapFragment, GeoLocationUtil geoLocationUtil) {
        baymaxMapFragment.geoLocationUtil = geoLocationUtil;
    }

    public void injectMembers(BaymaxMapFragment baymaxMapFragment) {
        BaseFragment_MembersInjector.injectBus(baymaxMapFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(baymaxMapFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(baymaxMapFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(baymaxMapFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(baymaxMapFragment, this.navigationListenerProvider.get());
        DisneyMapFragment_MembersInjector.injectAcpUtils(baymaxMapFragment, this.acpUtilsProvider.get());
        DisneyMapFragment_MembersInjector.injectFacilityNavigationManager(baymaxMapFragment, this.facilityNavigationManagerProvider.get());
        DisneyMapFragment_MembersInjector.injectViewModelFactory(baymaxMapFragment, this.viewModelFactoryProvider.get());
        injectFacilityLocationRule(baymaxMapFragment, this.facilityLocationRuleProvider.get());
        injectFacilityStatusRule(baymaxMapFragment, this.facilityStatusRuleProvider.get());
        injectFacilityConfig(baymaxMapFragment, this.facilityConfigProvider.get());
        injectFacilityDao(baymaxMapFragment, this.facilityDaoProvider.get());
        injectFacilityUIManager(baymaxMapFragment, this.facilityUIManagerProvider.get());
        injectGeoLocationUtil(baymaxMapFragment, this.geoLocationUtilProvider.get());
        injectFinderShareViewModel(baymaxMapFragment, this.finderShareViewModelProvider.get());
    }
}
