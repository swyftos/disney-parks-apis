package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ApplicationModule_ProvideApplicationConfigurationFactory implements Factory<ParkAppConfiguration> {
    private final ApplicationModule module;

    private ApplicationModule_ProvideApplicationConfigurationFactory(ApplicationModule applicationModule) {
        this.module = applicationModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkAppConfiguration m1052get() {
        return provideApplicationConfiguration(this.module);
    }

    public static ApplicationModule_ProvideApplicationConfigurationFactory create(ApplicationModule applicationModule) {
        return new ApplicationModule_ProvideApplicationConfigurationFactory(applicationModule);
    }

    public static ParkAppConfiguration provideApplicationConfiguration(ApplicationModule applicationModule) {
        return (ParkAppConfiguration) Preconditions.checkNotNullFromProvides(applicationModule.provideApplicationConfiguration());
    }
}
