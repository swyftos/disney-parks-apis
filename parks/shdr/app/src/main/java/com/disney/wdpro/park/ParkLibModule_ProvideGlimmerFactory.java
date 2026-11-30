package com.disney.wdpro.park;

import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.park.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideGlimmerFactory implements Factory {
    private final ParkLibModule module;
    private final Provider<Settings<?>> settingsProvider;

    public ParkLibModule_ProvideGlimmerFactory(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        this.module = parkLibModule;
        this.settingsProvider = provider;
    }

    public static ParkLibModule_ProvideGlimmerFactory create(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return new ParkLibModule_ProvideGlimmerFactory(parkLibModule, provider);
    }

    public static GlimmerProvider provideInstance(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return proxyProvideGlimmer(parkLibModule, provider.get());
    }

    public static GlimmerProvider proxyProvideGlimmer(ParkLibModule parkLibModule, Settings<?> settings) {
        return (GlimmerProvider) Preconditions.checkNotNull(parkLibModule.provideGlimmer(settings), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public GlimmerProvider get() {
        return provideInstance(this.module, this.settingsProvider);
    }
}
