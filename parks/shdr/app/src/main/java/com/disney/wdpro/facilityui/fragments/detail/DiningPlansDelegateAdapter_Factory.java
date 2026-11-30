package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DiningPlansDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityUIAnalyticsTracker> analyticsTrackerProvider;
    private final Provider<Context> contextProvider;

    public DiningPlansDelegateAdapter_Factory(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        this.contextProvider = provider;
        this.analyticsTrackerProvider = provider2;
    }

    public static DiningPlansDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new DiningPlansDelegateAdapter_Factory(provider, provider2);
    }

    public static DiningPlansDelegateAdapter newDiningPlansDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        return new DiningPlansDelegateAdapter(context, facilityUIAnalyticsTracker);
    }

    public static DiningPlansDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2) {
        return new DiningPlansDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public DiningPlansDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.analyticsTrackerProvider);
    }
}
