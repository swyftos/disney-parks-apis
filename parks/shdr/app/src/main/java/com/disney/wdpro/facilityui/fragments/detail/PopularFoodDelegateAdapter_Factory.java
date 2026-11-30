package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopularFoodDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public PopularFoodDelegateAdapter_Factory(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        this.facilityUIManagerProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static PopularFoodDelegateAdapter_Factory create(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        return new PopularFoodDelegateAdapter_Factory(provider, provider2);
    }

    public static PopularFoodDelegateAdapter newPopularFoodDelegateAdapter(FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper) {
        return new PopularFoodDelegateAdapter(facilityUIManager, analyticsHelper);
    }

    public static PopularFoodDelegateAdapter provideInstance(Provider<FacilityUIManager> provider, Provider<AnalyticsHelper> provider2) {
        return new PopularFoodDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public PopularFoodDelegateAdapter get() {
        return provideInstance(this.facilityUIManagerProvider, this.analyticsHelperProvider);
    }
}
