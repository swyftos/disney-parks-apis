package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailCouponAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityNavigationEntriesProvider> facilityNavigationEntriesProvider;

    public FacilityDetailCouponAdapter_Factory(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        this.facilityNavigationEntriesProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static FacilityDetailCouponAdapter_Factory create(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        return new FacilityDetailCouponAdapter_Factory(provider, provider2);
    }

    public static FacilityDetailCouponAdapter newFacilityDetailCouponAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, AnalyticsHelper analyticsHelper) {
        return new FacilityDetailCouponAdapter(facilityNavigationEntriesProvider, analyticsHelper);
    }

    public static FacilityDetailCouponAdapter provideInstance(Provider<FacilityNavigationEntriesProvider> provider, Provider<AnalyticsHelper> provider2) {
        return new FacilityDetailCouponAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityDetailCouponAdapter get() {
        return provideInstance(this.facilityNavigationEntriesProvider, this.analyticsHelperProvider);
    }
}
