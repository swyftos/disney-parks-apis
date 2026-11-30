package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailDSPTimeSlotDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityNavigationEntriesProvider> facilityNavigationEntriesProvider;

    public FacilityDetailDSPTimeSlotDelegateAdapter_Factory(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        this.facilityNavigationEntriesProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static FacilityDetailDSPTimeSlotDelegateAdapter_Factory create(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        return new FacilityDetailDSPTimeSlotDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityDetailDSPTimeSlotDelegateAdapter newFacilityDetailDSPTimeSlotDelegateAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, AnalyticsHelper analyticsHelper) {
        return new FacilityDetailDSPTimeSlotDelegateAdapter(facilityNavigationEntriesProvider, analyticsHelper);
    }

    public static FacilityDetailDSPTimeSlotDelegateAdapter provideInstance(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        return new FacilityDetailDSPTimeSlotDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityDetailDSPTimeSlotDelegateAdapter get() {
        return provideInstance(this.facilityNavigationEntriesProvider, this.analyticsHelperProvider);
    }
}
