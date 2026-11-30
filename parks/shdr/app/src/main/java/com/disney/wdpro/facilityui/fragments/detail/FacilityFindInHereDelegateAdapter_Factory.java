package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityFindInHereDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityNavigationEntriesProvider> facilityNavigationEntriesProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<Time> timeProvider;

    public FacilityFindInHereDelegateAdapter_Factory(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityLocationRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<FacetCategoryConfig> provider5, Provider<Time> provider6, Provider<FacilityUIManager> provider7, Provider<AnalyticsHelper> provider8, Provider<GeoLocationUtil> provider9, Provider<LocationMonitor> provider10) {
        this.facilityNavigationEntriesProvider = provider;
        this.facilityLocationRuleProvider = provider2;
        this.schedulesAndWaitTimesWrapperProvider = provider3;
        this.facilityStatusRuleProvider = provider4;
        this.facetCategoryConfigProvider = provider5;
        this.timeProvider = provider6;
        this.facilityUIManagerProvider = provider7;
        this.analyticsHelperProvider = provider8;
        this.geoLocationUtilProvider = provider9;
        this.locationMonitorProvider = provider10;
    }

    public static FacilityFindInHereDelegateAdapter_Factory create(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityLocationRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<FacetCategoryConfig> provider5, Provider<Time> provider6, Provider<FacilityUIManager> provider7, Provider<AnalyticsHelper> provider8, Provider<GeoLocationUtil> provider9, Provider<LocationMonitor> provider10) {
        return new FacilityFindInHereDelegateAdapter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static FacilityFindInHereDelegateAdapter newFacilityFindInHereDelegateAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, FacilityLocationRule facilityLocationRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, FacetCategoryConfig facetCategoryConfig, Time time, FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper, GeoLocationUtil geoLocationUtil, LocationMonitor locationMonitor) {
        return new FacilityFindInHereDelegateAdapter(facilityNavigationEntriesProvider, facilityLocationRule, schedulesAndWaitTimesWrapper, facilityStatusRule, facetCategoryConfig, time, facilityUIManager, analyticsHelper, geoLocationUtil, locationMonitor);
    }

    public static FacilityFindInHereDelegateAdapter provideInstance(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityLocationRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3, Provider<FacilityStatusRule> provider4, Provider<FacetCategoryConfig> provider5, Provider<Time> provider6, Provider<FacilityUIManager> provider7, Provider<AnalyticsHelper> provider8, Provider<GeoLocationUtil> provider9, Provider<LocationMonitor> provider10) {
        return new FacilityFindInHereDelegateAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get());
    }

    @Override // javax.inject.Provider
    public FacilityFindInHereDelegateAdapter get() {
        return provideInstance(this.facilityNavigationEntriesProvider, this.facilityLocationRuleProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityStatusRuleProvider, this.facetCategoryConfigProvider, this.timeProvider, this.facilityUIManagerProvider, this.analyticsHelperProvider, this.geoLocationUtilProvider, this.locationMonitorProvider);
    }
}
