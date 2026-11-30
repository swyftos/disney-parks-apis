package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.business.WaitTimesApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.google.common.collect.Multimap;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIManagerImpl_Factory implements Factory {
    private final Provider<ACPAPIClient> acpapiClientProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DSPScheduleApiClient> dspScheduleApiClientProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;
    private final Provider<Multimap<FacilityType, FacetCategory.FacetCategoryTypes>> facilityTypeFiltersProvider;
    private final Provider<FinderItemSorter> finderItemSorterProvider;
    private final Provider<MenuApiClient> menuApiClientProvider;
    private final Provider<List<Property>> propertiesProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<Time> timeProvider;
    private final Provider<WaitTimesApiClient> waitTimesApiClientProvider;

    public FacilityUIManagerImpl_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<FacilityDAO> provider3, Provider<ScheduleDAO> provider4, Provider<WaitTimesApiClient> provider5, Provider<MenuApiClient> provider6, Provider<List<Property>> provider7, Provider<FacilityTypeContainer> provider8, Provider<FinderItemSorter> provider9, Provider<Multimap<FacilityType, FacetCategory.FacetCategoryTypes>> provider10, Provider<SchedulesAndWaitTimesWrapper> provider11, Provider<FacilityConfig> provider12, Provider<FacetCategoryConfig> provider13, Provider<DSPScheduleApiClient> provider14, Provider<ACPAPIClient> provider15) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.facilityDAOProvider = provider3;
        this.scheduleDAOProvider = provider4;
        this.waitTimesApiClientProvider = provider5;
        this.menuApiClientProvider = provider6;
        this.propertiesProvider = provider7;
        this.facilityTypeContainerProvider = provider8;
        this.finderItemSorterProvider = provider9;
        this.facilityTypeFiltersProvider = provider10;
        this.schedulesAndWaitTimesWrapperProvider = provider11;
        this.facilityConfigProvider = provider12;
        this.facetCategoryConfigProvider = provider13;
        this.dspScheduleApiClientProvider = provider14;
        this.acpapiClientProvider = provider15;
    }

    public static FacilityUIManagerImpl_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<FacilityDAO> provider3, Provider<ScheduleDAO> provider4, Provider<WaitTimesApiClient> provider5, Provider<MenuApiClient> provider6, Provider<List<Property>> provider7, Provider<FacilityTypeContainer> provider8, Provider<FinderItemSorter> provider9, Provider<Multimap<FacilityType, FacetCategory.FacetCategoryTypes>> provider10, Provider<SchedulesAndWaitTimesWrapper> provider11, Provider<FacilityConfig> provider12, Provider<FacetCategoryConfig> provider13, Provider<DSPScheduleApiClient> provider14, Provider<ACPAPIClient> provider15) {
        return new FacilityUIManagerImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static FacilityUIManagerImpl newFacilityUIManagerImpl(Context context, Time time, FacilityDAO facilityDAO, ScheduleDAO scheduleDAO, WaitTimesApiClient waitTimesApiClient, MenuApiClient menuApiClient, List<Property> list, FacilityTypeContainer facilityTypeContainer, FinderItemSorter finderItemSorter, Multimap<FacilityType, FacetCategory.FacetCategoryTypes> multimap, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityConfig facilityConfig, FacetCategoryConfig facetCategoryConfig, DSPScheduleApiClient dSPScheduleApiClient, ACPAPIClient aCPAPIClient) {
        return new FacilityUIManagerImpl(context, time, facilityDAO, scheduleDAO, waitTimesApiClient, menuApiClient, list, facilityTypeContainer, finderItemSorter, multimap, schedulesAndWaitTimesWrapper, facilityConfig, facetCategoryConfig, dSPScheduleApiClient, aCPAPIClient);
    }

    public static FacilityUIManagerImpl provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<FacilityDAO> provider3, Provider<ScheduleDAO> provider4, Provider<WaitTimesApiClient> provider5, Provider<MenuApiClient> provider6, Provider<List<Property>> provider7, Provider<FacilityTypeContainer> provider8, Provider<FinderItemSorter> provider9, Provider<Multimap<FacilityType, FacetCategory.FacetCategoryTypes>> provider10, Provider<SchedulesAndWaitTimesWrapper> provider11, Provider<FacilityConfig> provider12, Provider<FacetCategoryConfig> provider13, Provider<DSPScheduleApiClient> provider14, Provider<ACPAPIClient> provider15) {
        return new FacilityUIManagerImpl(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get(), provider11.get(), provider12.get(), provider13.get(), provider14.get(), provider15.get());
    }

    @Override // javax.inject.Provider
    public FacilityUIManagerImpl get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.facilityDAOProvider, this.scheduleDAOProvider, this.waitTimesApiClientProvider, this.menuApiClientProvider, this.propertiesProvider, this.facilityTypeContainerProvider, this.finderItemSorterProvider, this.facilityTypeFiltersProvider, this.schedulesAndWaitTimesWrapperProvider, this.facilityConfigProvider, this.facetCategoryConfigProvider, this.dspScheduleApiClientProvider, this.acpapiClientProvider);
    }
}
