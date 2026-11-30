package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DiningFacetStrategy_Factory implements Factory {
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<Time> timeProvider;

    public DiningFacetStrategy_Factory(Provider<FacilityLocationRule> provider, Provider<FacetCategoryConfig> provider2, Provider<ScheduleDAO> provider3, Provider<Time> provider4) {
        this.facilityLocationRuleProvider = provider;
        this.facetCategoryConfigProvider = provider2;
        this.scheduleDAOProvider = provider3;
        this.timeProvider = provider4;
    }

    public static DiningFacetStrategy_Factory create(Provider<FacilityLocationRule> provider, Provider<FacetCategoryConfig> provider2, Provider<ScheduleDAO> provider3, Provider<Time> provider4) {
        return new DiningFacetStrategy_Factory(provider, provider2, provider3, provider4);
    }

    public static DiningFacetStrategy newDiningFacetStrategy(FacilityLocationRule facilityLocationRule, FacetCategoryConfig facetCategoryConfig, ScheduleDAO scheduleDAO, Time time) {
        return new DiningFacetStrategy(facilityLocationRule, facetCategoryConfig, scheduleDAO, time);
    }

    public static DiningFacetStrategy provideInstance(Provider<FacilityLocationRule> provider, Provider<FacetCategoryConfig> provider2, Provider<ScheduleDAO> provider3, Provider<Time> provider4) {
        return new DiningFacetStrategy(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public DiningFacetStrategy get() {
        return provideInstance(this.facilityLocationRuleProvider, this.facetCategoryConfigProvider, this.scheduleDAOProvider, this.timeProvider);
    }
}
