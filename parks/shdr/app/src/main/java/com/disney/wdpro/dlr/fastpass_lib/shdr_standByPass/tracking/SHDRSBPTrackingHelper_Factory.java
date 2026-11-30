package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRSBPTrackingHelper_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public SHDRSBPTrackingHelper_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static SHDRSBPTrackingHelper_Factory create(Provider<AnalyticsHelper> provider) {
        return new SHDRSBPTrackingHelper_Factory(provider);
    }

    public static SHDRSBPTrackingHelper newSHDRSBPTrackingHelper(AnalyticsHelper analyticsHelper) {
        return new SHDRSBPTrackingHelper(analyticsHelper);
    }

    public static SHDRSBPTrackingHelper provideInstance(Provider<AnalyticsHelper> provider) {
        return new SHDRSBPTrackingHelper(provider.get());
    }

    @Override // javax.inject.Provider
    public SHDRSBPTrackingHelper get() {
        return provideInstance(this.analyticsHelperProvider);
    }
}
