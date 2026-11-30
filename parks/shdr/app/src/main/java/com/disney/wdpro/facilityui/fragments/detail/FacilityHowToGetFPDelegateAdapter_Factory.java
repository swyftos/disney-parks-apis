package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityHowToGetFPDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityUIAnalyticsTracker> analyticsTrackerProvider;
    private final Provider<Context> contextProvider;

    public FacilityHowToGetFPDelegateAdapter_Factory(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        this.contextProvider = provider;
        this.analyticsTrackerProvider = provider2;
    }

    public static FacilityHowToGetFPDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityHowToGetFPDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityHowToGetFPDelegateAdapter newFacilityHowToGetFPDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        return new FacilityHowToGetFPDelegateAdapter(context, facilityUIAnalyticsTracker);
    }

    public static FacilityHowToGetFPDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new FacilityHowToGetFPDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityHowToGetFPDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.analyticsTrackerProvider);
    }
}
