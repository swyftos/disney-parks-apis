package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DSPBookingDistanceNavigationDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<AnalyticsHelper> trackerHelperProvider;

    public DSPBookingDistanceNavigationDelegateAdapter_Factory(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        this.facilityUIManagerProvider = provider;
        this.trackerHelperProvider = provider2;
    }

    public static DSPBookingDistanceNavigationDelegateAdapter_Factory create(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        return new DSPBookingDistanceNavigationDelegateAdapter_Factory(provider, provider2);
    }

    public static DSPBookingDistanceNavigationDelegateAdapter newDSPBookingDistanceNavigationDelegateAdapter(FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper) {
        return new DSPBookingDistanceNavigationDelegateAdapter(facilityUIManager, analyticsHelper);
    }

    public static DSPBookingDistanceNavigationDelegateAdapter provideInstance(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        return new DSPBookingDistanceNavigationDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public DSPBookingDistanceNavigationDelegateAdapter get() {
        return provideInstance(this.facilityUIManagerProvider, this.trackerHelperProvider);
    }
}
