package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderInfoWindowDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityDAO> facilityDaoProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<List<Property>> propertiesProvider;
    private final Provider<FinderItemSorter> sorterLazyProvider;
    private final Provider<Time> timeProvider;

    public FinderInfoWindowDialogFragment_MembersInjector(Provider<AnalyticsHelper> provider, Provider<Time> provider2, Provider<FacetCategoryConfig> provider3, Provider<FacilityLocationRule> provider4, Provider<FacilityStatusRule> provider5, Provider<List<Property>> provider6, Provider<FinderItemSorter> provider7, Provider<FacilityConfig> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityDAO> provider10, Provider<ACPUtils> provider11, Provider<AuthenticationManager> provider12) {
        this.analyticsHelperProvider = provider;
        this.timeProvider = provider2;
        this.facetCategoryConfigProvider = provider3;
        this.facilityLocationRuleProvider = provider4;
        this.facilityStatusRuleProvider = provider5;
        this.propertiesProvider = provider6;
        this.sorterLazyProvider = provider7;
        this.facilityConfigProvider = provider8;
        this.facilityUIManagerProvider = provider9;
        this.facilityDaoProvider = provider10;
        this.acpUtilsProvider = provider11;
        this.authenticationManagerProvider = provider12;
    }

    public static MembersInjector create(Provider<AnalyticsHelper> provider, Provider<Time> provider2, Provider<FacetCategoryConfig> provider3, Provider<FacilityLocationRule> provider4, Provider<FacilityStatusRule> provider5, Provider<List<Property>> provider6, Provider<FinderItemSorter> provider7, Provider<FacilityConfig> provider8, Provider<FacilityUIManager> provider9, Provider<FacilityDAO> provider10, Provider<ACPUtils> provider11, Provider<AuthenticationManager> provider12) {
        return new FinderInfoWindowDialogFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, ACPUtils aCPUtils) {
        finderInfoWindowDialogFragment.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, AnalyticsHelper analyticsHelper) {
        finderInfoWindowDialogFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectAuthenticationManager(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, AuthenticationManager authenticationManager) {
        finderInfoWindowDialogFragment.authenticationManager = authenticationManager;
    }

    public static void injectFacetCategoryConfig(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacetCategoryConfig facetCategoryConfig) {
        finderInfoWindowDialogFragment.facetCategoryConfig = facetCategoryConfig;
    }

    public static void injectFacilityConfig(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacilityConfig facilityConfig) {
        finderInfoWindowDialogFragment.facilityConfig = facilityConfig;
    }

    public static void injectFacilityDao(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacilityDAO facilityDAO) {
        finderInfoWindowDialogFragment.facilityDao = facilityDAO;
    }

    public static void injectFacilityLocationRule(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacilityLocationRule facilityLocationRule) {
        finderInfoWindowDialogFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectFacilityStatusRule(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacilityStatusRule facilityStatusRule) {
        finderInfoWindowDialogFragment.facilityStatusRule = facilityStatusRule;
    }

    public static void injectFacilityUIManager(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, FacilityUIManager facilityUIManager) {
        finderInfoWindowDialogFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectProperties(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, List<Property> list) {
        finderInfoWindowDialogFragment.properties = list;
    }

    public static void injectSorterLazy(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, Lazy lazy) {
        finderInfoWindowDialogFragment.sorterLazy = lazy;
    }

    public static void injectTime(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment, Time time) {
        finderInfoWindowDialogFragment.time = time;
    }

    public void injectMembers(FinderInfoWindowDialogFragment finderInfoWindowDialogFragment) {
        injectAnalyticsHelper(finderInfoWindowDialogFragment, this.analyticsHelperProvider.get());
        injectTime(finderInfoWindowDialogFragment, this.timeProvider.get());
        injectFacetCategoryConfig(finderInfoWindowDialogFragment, this.facetCategoryConfigProvider.get());
        injectFacilityLocationRule(finderInfoWindowDialogFragment, this.facilityLocationRuleProvider.get());
        injectFacilityStatusRule(finderInfoWindowDialogFragment, this.facilityStatusRuleProvider.get());
        injectProperties(finderInfoWindowDialogFragment, this.propertiesProvider.get());
        injectSorterLazy(finderInfoWindowDialogFragment, DoubleCheck.lazy(this.sorterLazyProvider));
        injectFacilityConfig(finderInfoWindowDialogFragment, this.facilityConfigProvider.get());
        injectFacilityUIManager(finderInfoWindowDialogFragment, this.facilityUIManagerProvider.get());
        injectFacilityDao(finderInfoWindowDialogFragment, this.facilityDaoProvider.get());
        injectAcpUtils(finderInfoWindowDialogFragment, this.acpUtilsProvider.get());
        injectAuthenticationManager(finderInfoWindowDialogFragment, this.authenticationManagerProvider.get());
    }
}
