package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticErrorConfigEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideErrorConfigFactory implements Factory<VendomaticErrorConfigEnvironment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideErrorConfigFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public VendomaticErrorConfigEnvironment get() {
        return provideErrorConfig(this.module, this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideErrorConfigFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideErrorConfigFactory(module, settingsProvider);
    }

    public static VendomaticErrorConfigEnvironment provideErrorConfig(DCLProfileModule instance, Settings settings) {
        return (VendomaticErrorConfigEnvironment) Preconditions.checkNotNullFromProvides(instance.provideErrorConfig(settings));
    }
}
