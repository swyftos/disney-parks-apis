package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Environment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideEnvironmentFactory implements Factory<Environment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideEnvironmentFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public Environment get() {
        return provideEnvironment(this.module, this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideEnvironmentFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideEnvironmentFactory(module, settingsProvider);
    }

    public static Environment provideEnvironment(DCLProfileModule instance, Settings settings) {
        return (Environment) Preconditions.checkNotNullFromProvides(instance.provideEnvironment(settings));
    }
}
