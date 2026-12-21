package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Environment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideEnvironmentFactory implements Factory<Environment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideEnvironmentFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Environment m430get() {
        return provideEnvironment(this.module, (Settings) this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideEnvironmentFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideEnvironmentFactory(module, settingsProvider);
    }

    public static Environment provideEnvironment(DCLProfileModule instance, Settings settings) {
        return (Environment) Preconditions.checkNotNullFromProvides(instance.provideEnvironment(settings));
    }
}
