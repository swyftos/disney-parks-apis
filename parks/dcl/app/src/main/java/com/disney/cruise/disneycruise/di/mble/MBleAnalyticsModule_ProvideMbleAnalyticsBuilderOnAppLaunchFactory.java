package com.disney.cruise.disneycruise.di.mble;

import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
