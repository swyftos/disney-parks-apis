package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideParkAppConfigurationFactory implements Factory<ParkAppConfiguration> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideParkAppConfigurationFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    @Override // javax.inject.Provider
    public ParkAppConfiguration get() {
        return provideParkAppConfiguration(this.module);
    }

    public static DclVideoPlayerModule_ProvideParkAppConfigurationFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideParkAppConfigurationFactory(dclVideoPlayerModule);
    }

    public static ParkAppConfiguration provideParkAppConfiguration(DclVideoPlayerModule dclVideoPlayerModule) {
        return (ParkAppConfiguration) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.getParkAppConfiguration());
    }
}
