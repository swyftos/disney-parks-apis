package com.disney.wdpro.park;

import com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment;
import com.disney.wdpro.park.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideVideoTemplateEnvironmentFactory implements Factory {
    private final ParkLibModule module;
    private final Provider<Settings<?>> settingsProvider;

    public ParkLibModule_ProvideVideoTemplateEnvironmentFactory(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        this.module = parkLibModule;
        this.settingsProvider = provider;
    }

    public static ParkLibModule_ProvideVideoTemplateEnvironmentFactory create(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return new ParkLibModule_ProvideVideoTemplateEnvironmentFactory(parkLibModule, provider);
    }

    public static VideoTemplateEnvironment provideInstance(ParkLibModule parkLibModule, Provider<Settings<?>> provider) {
        return proxyProvideVideoTemplateEnvironment(parkLibModule, provider.get());
    }

    public static VideoTemplateEnvironment proxyProvideVideoTemplateEnvironment(ParkLibModule parkLibModule, Settings<?> settings) {
        return (VideoTemplateEnvironment) Preconditions.checkNotNull(parkLibModule.provideVideoTemplateEnvironment(settings), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public VideoTemplateEnvironment get() {
        return provideInstance(this.module, this.settingsProvider);
    }
}
