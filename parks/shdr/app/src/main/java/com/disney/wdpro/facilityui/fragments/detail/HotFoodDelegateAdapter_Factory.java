package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HotFoodDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigationEntriesProvider;

    public HotFoodDelegateAdapter_Factory(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityUIManager> provider2, Provider<AnalyticsHelper> provider3) {
        this.navigationEntriesProvider = provider;
        this.facilityUIManagerProvider = provider2;
        this.analyticsHelperProvider = provider3;
    }

    public static HotFoodDelegateAdapter_Factory create(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityUIManager> provider2, Provider<AnalyticsHelper> provider3) {
        return new HotFoodDelegateAdapter_Factory(provider, provider2, provider3);
    }

    public static HotFoodDelegateAdapter newHotFoodDelegateAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper) {
        return new HotFoodDelegateAdapter(facilityNavigationEntriesProvider, facilityUIManager, analyticsHelper);
    }

    public static HotFoodDelegateAdapter provideInstance(Provider<FacilityNavigationEntriesProvider> provider, Provider<FacilityUIManager> provider2, Provider<AnalyticsHelper> provider3) {
        return new HotFoodDelegateAdapter(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public HotFoodDelegateAdapter get() {
        return provideInstance(this.navigationEntriesProvider, this.facilityUIManagerProvider, this.analyticsHelperProvider);
    }
}
