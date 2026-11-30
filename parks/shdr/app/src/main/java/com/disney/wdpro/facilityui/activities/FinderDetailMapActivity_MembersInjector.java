package com.disney.wdpro.facilityui.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailMapActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FinderDetailMapViewModel> detailMapViewModelProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigatorProvider;

    public FinderDetailMapActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacetCategoryConfig> provider6, Provider<FacilityDAO> provider7, Provider<FacilityLocationRule> provider8, Provider<FacilityNavigationEntriesProvider> provider9, Provider<ACPUtils> provider10, Provider<FinderDetailMapViewModel> provider11, Provider<FinderShareViewModel> provider12) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.facetCategoryConfigProvider = provider6;
        this.facilityDAOProvider = provider7;
        this.facilityLocationRuleProvider = provider8;
        this.navigatorProvider = provider9;
        this.acpUtilsProvider = provider10;
        this.detailMapViewModelProvider = provider11;
        this.finderShareViewModelProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<FacetCategoryConfig> provider6, Provider<FacilityDAO> provider7, Provider<FacilityLocationRule> provider8, Provider<FacilityNavigationEntriesProvider> provider9, Provider<ACPUtils> provider10, Provider<FinderDetailMapViewModel> provider11, Provider<FinderShareViewModel> provider12) {
        return new FinderDetailMapActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(FinderDetailMapActivity finderDetailMapActivity, ACPUtils aCPUtils) {
        finderDetailMapActivity.acpUtils = aCPUtils;
    }

    public static void injectDetailMapViewModel(FinderDetailMapActivity finderDetailMapActivity, FinderDetailMapViewModel finderDetailMapViewModel) {
        finderDetailMapActivity.detailMapViewModel = finderDetailMapViewModel;
    }

    public static void injectFacetCategoryConfig(FinderDetailMapActivity finderDetailMapActivity, FacetCategoryConfig facetCategoryConfig) {
        finderDetailMapActivity.facetCategoryConfig = facetCategoryConfig;
    }

    public static void injectFacilityDAO(FinderDetailMapActivity finderDetailMapActivity, FacilityDAO facilityDAO) {
        finderDetailMapActivity.facilityDAO = facilityDAO;
    }

    public static void injectFacilityLocationRule(FinderDetailMapActivity finderDetailMapActivity, FacilityLocationRule facilityLocationRule) {
        finderDetailMapActivity.facilityLocationRule = facilityLocationRule;
    }

    public static void injectFinderShareViewModel(FinderDetailMapActivity finderDetailMapActivity, FinderShareViewModel finderShareViewModel) {
        finderDetailMapActivity.finderShareViewModel = finderShareViewModel;
    }

    public static void injectNavigatorProvider(FinderDetailMapActivity finderDetailMapActivity, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        finderDetailMapActivity.navigatorProvider = facilityNavigationEntriesProvider;
    }

    public void injectMembers(FinderDetailMapActivity finderDetailMapActivity) {
        BaseActivity_MembersInjector.injectBus(finderDetailMapActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(finderDetailMapActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(finderDetailMapActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(finderDetailMapActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(finderDetailMapActivity, this.crashHelperProvider.get());
        injectFacetCategoryConfig(finderDetailMapActivity, this.facetCategoryConfigProvider.get());
        injectFacilityDAO(finderDetailMapActivity, this.facilityDAOProvider.get());
        injectFacilityLocationRule(finderDetailMapActivity, this.facilityLocationRuleProvider.get());
        injectNavigatorProvider(finderDetailMapActivity, this.navigatorProvider.get());
        injectAcpUtils(finderDetailMapActivity, this.acpUtilsProvider.get());
        injectDetailMapViewModel(finderDetailMapActivity, this.detailMapViewModelProvider.get());
        injectFinderShareViewModel(finderDetailMapActivity, this.finderShareViewModelProvider.get());
    }
}
