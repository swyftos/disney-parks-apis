package com.disney.cruise.disneycruise.di.mble;

import com.disney.cruise.disneycruise.analytics.mble.MBleAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MBleAnalyticsModule_ProvideMBleAnalyticsFactory implements Factory<MBleAnalytics> {
    private final MBleAnalyticsModule module;

    private MBleAnalyticsModule_ProvideMBleAnalyticsFactory(MBleAnalyticsModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public MBleAnalytics get() {
        return provideMBleAnalytics(this.module);
    }

    public static MBleAnalyticsModule_ProvideMBleAnalyticsFactory create(MBleAnalyticsModule module) {
        return new MBleAnalyticsModule_ProvideMBleAnalyticsFactory(module);
    }

    public static MBleAnalytics provideMBleAnalytics(MBleAnalyticsModule instance) {
        return (MBleAnalytics) Preconditions.checkNotNullFromProvides(instance.provideMBleAnalytics());
    }
}
