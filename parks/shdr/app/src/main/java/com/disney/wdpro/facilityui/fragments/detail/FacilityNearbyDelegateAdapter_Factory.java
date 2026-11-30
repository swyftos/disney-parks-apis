package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityNearbyDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<GeoLocationUtil> geoLocationUtilProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<Time> timeProvider;

    public FacilityNearbyDelegateAdapter_Factory(Provider<FacilityLocationRule> provider, Provider<SchedulesAndWaitTimesWrapper> provider2, Provider<FacilityStatusRule> provider3, Provider<FacetCategoryConfig> provider4, Provider<Time> provider5, Provider<FacilityUIManager> provider6, Provider<AnalyticsHelper> provider7, Provider<GeoLocationUtil> provider8) {
        this.facilityLocationRuleProvider = provider;
        this.schedulesAndWaitTimesWrapperProvider = provider2;
        this.facilityStatusRuleProvider = provider3;
        this.facetCategoryConfigProvider = provider4;
        this.timeProvider = provider5;
        this.facilityUIManagerProvider = provider6;
        this.analyticsHelperProvider = provider7;
        this.geoLocationUtilProvider = provider8;
    }

    public static FacilityNearbyDelegateAdapter_Factory create(Provider<FacilityLocationRule> provider, Provider<SchedulesAndWaitTimesWrapper> provider2, Provider<FacilityStatusRule> provider3, Provider<FacetCategoryConfig> provider4, Provider<Time> provider5, Provider<FacilityUIManager> provider6, Provider<AnalyticsHelper> provider7, Provider<GeoLocationUtil> provider8) {
        return new FacilityNearbyDelegateAdapter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static FacilityNearbyDelegateAdapter newFacilityNearbyDelegateAdapter(FacilityLocationRule facilityLocationRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, FacetCategoryConfig facetCategoryConfig, Time time, FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper, GeoLocationUtil geoLocationUtil) {
        return new FacilityNearbyDelegateAdapter(facilityLocationRule, schedulesAndWaitTimesWrapper, facilityStatusRule, facetCategoryConfig, time, facilityUIManager, analyticsHelper, geoLocationUtil);
    }

    public static FacilityNearbyDelegateAdapter provideInstance(Provider<FacilityLocationRule> provider, Provider<SchedulesAndWaitTimesWrapper> provider2, Provider<FacilityStatusRule> provider3, Provider<FacetCategoryConfig> provider4, Provider<Time> provider5, Provider<FacilityUIManager> provider6, Provider<AnalyticsHelper> provider7, Provider<GeoLocationUtil> provider8) {
        return new FacilityNearbyDelegateAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get());
    }

    @Override // javax.inject.Provider
    public FacilityNearbyDelegateAdapter get() {
        return provideInstance(this.facilityLocationRuleProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityStatusRuleProvider, this.facetCategoryConfigProvider, this.timeProvider, this.facilityUIManagerProvider, this.analyticsHelperProvider, this.geoLocationUtilProvider);
    }
}
