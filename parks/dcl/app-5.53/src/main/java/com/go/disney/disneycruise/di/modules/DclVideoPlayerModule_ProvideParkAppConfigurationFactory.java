package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideParkAppConfigurationFactory implements Factory<ParkAppConfiguration> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideParkAppConfigurationFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkAppConfiguration m1124get() {
        return provideParkAppConfiguration(this.module);
    }

    public static DclVideoPlayerModule_ProvideParkAppConfigurationFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideParkAppConfigurationFactory(dclVideoPlayerModule);
    }

    public static ParkAppConfiguration provideParkAppConfiguration(DclVideoPlayerModule dclVideoPlayerModule) {
        return (ParkAppConfiguration) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.getParkAppConfiguration());
    }
}
