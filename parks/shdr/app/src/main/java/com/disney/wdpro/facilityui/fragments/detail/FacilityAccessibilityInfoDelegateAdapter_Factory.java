package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityAccessibilityInfoDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityUIAnalyticsTracker> analyticsTrackerProvider;
    private final Provider<Context> contextProvider;

    public FacilityAccessibilityInfoDelegateAdapter_Factory(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        this.contextProvider = provider;
        this.analyticsTrackerProvider = provider2;
    }

    public static FacilityAccessibilityInfoDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityAccessibilityInfoDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityAccessibilityInfoDelegateAdapter newFacilityAccessibilityInfoDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        return new FacilityAccessibilityInfoDelegateAdapter(context, facilityUIAnalyticsTracker);
    }

    public static FacilityAccessibilityInfoDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityAccessibilityInfoDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityAccessibilityInfoDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.analyticsTrackerProvider);
    }
}
