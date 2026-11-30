package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationModule_ProvideApplicationConfigurationFactory implements Factory<ParkAppConfiguration> {
    private final ApplicationModule module;

    private ApplicationModule_ProvideApplicationConfigurationFactory(ApplicationModule applicationModule) {
        this.module = applicationModule;
    }

    @Override // javax.inject.Provider
    public ParkAppConfiguration get() {
        return provideApplicationConfiguration(this.module);
    }

    public static ApplicationModule_ProvideApplicationConfigurationFactory create(ApplicationModule applicationModule) {
        return new ApplicationModule_ProvideApplicationConfigurationFactory(applicationModule);
    }

    public static ParkAppConfiguration provideApplicationConfiguration(ApplicationModule applicationModule) {
        return (ParkAppConfiguration) Preconditions.checkNotNullFromProvides(applicationModule.provideApplicationConfiguration());
    }
}
