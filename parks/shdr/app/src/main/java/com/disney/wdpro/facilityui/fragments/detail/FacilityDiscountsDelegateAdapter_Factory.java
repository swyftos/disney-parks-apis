package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDiscountsDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<FacilityUIAnalyticsTracker> facilityUIAnalyticsTrackerProvider;

    public FacilityDiscountsDelegateAdapter_Factory(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        this.contextProvider = provider;
        this.facilityUIAnalyticsTrackerProvider = provider2;
    }

    public static FacilityDiscountsDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityDiscountsDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityDiscountsDelegateAdapter newFacilityDiscountsDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        return new FacilityDiscountsDelegateAdapter(context, facilityUIAnalyticsTracker);
    }

    public static FacilityDiscountsDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityDiscountsDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityDiscountsDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.facilityUIAnalyticsTrackerProvider);
    }
}
