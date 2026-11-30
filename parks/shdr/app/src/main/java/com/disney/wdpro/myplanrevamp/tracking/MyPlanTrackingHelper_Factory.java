package com.disney.wdpro.myplanrevamp.tracking;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanTrackingHelper_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public MyPlanTrackingHelper_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static MyPlanTrackingHelper_Factory create(Provider<AnalyticsHelper> provider) {
        return new MyPlanTrackingHelper_Factory(provider);
    }

    public static MyPlanTrackingHelper newMyPlanTrackingHelper(AnalyticsHelper analyticsHelper) {
        return new MyPlanTrackingHelper(analyticsHelper);
    }

    public static MyPlanTrackingHelper provideInstance(Provider<AnalyticsHelper> provider) {
        return new MyPlanTrackingHelper(provider.get());
    }

    @Override // javax.inject.Provider
    public MyPlanTrackingHelper get() {
        return provideInstance(this.analyticsHelperProvider);
    }
}
