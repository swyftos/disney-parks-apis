package com.disney.cruise.disneycruise.di.mble;

import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory implements Factory<MBleAnalyticsBuilderOnAppLaunch> {
    private final MBleAnalyticsModule module;

    private MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory(MBleAnalyticsModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public MBleAnalyticsBuilderOnAppLaunch get() {
        return provideMbleAnalyticsBuilderOnAppLaunch(this.module);
    }

    public static MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory create(MBleAnalyticsModule module) {
        return new MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory(module);
    }

    public static MBleAnalyticsBuilderOnAppLaunch provideMbleAnalyticsBuilderOnAppLaunch(MBleAnalyticsModule instance) {
        return (MBleAnalyticsBuilderOnAppLaunch) Preconditions.checkNotNullFromProvides(instance.provideMbleAnalyticsBuilderOnAppLaunch());
    }
}
