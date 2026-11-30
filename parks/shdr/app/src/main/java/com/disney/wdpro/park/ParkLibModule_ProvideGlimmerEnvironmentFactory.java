package com.disney.wdpro.park;

import com.disney.wdpro.glimmer.service.GlimmerEnvironment;
import com.disney.wdpro.park.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideGlimmerEnvironmentFactory implements Factory {
    private final ParkLibModule module;
    private final Provider<Settings<?>> settingsProvider;

    public ParkLibModule_ProvideGlimmerEnvironmentFactory(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        this.module = parkLibModule;
        this.settingsProvider = provider;
    }

    public static ParkLibModule_ProvideGlimmerEnvironmentFactory create(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return new ParkLibModule_ProvideGlimmerEnvironmentFactory(parkLibModule, provider);
    }

    public static GlimmerEnvironment provideInstance(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return proxyProvideGlimmerEnvironment(parkLibModule, provider.get());
    }

    public static GlimmerEnvironment proxyProvideGlimmerEnvironment(ParkLibModule parkLibModule, Settings<?> settings) {
        return (GlimmerEnvironment) Preconditions.checkNotNull(parkLibModule.provideGlimmerEnvironment(settings), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public GlimmerEnvironment get() {
        return provideInstance(this.module, this.settingsProvider);
    }
}
