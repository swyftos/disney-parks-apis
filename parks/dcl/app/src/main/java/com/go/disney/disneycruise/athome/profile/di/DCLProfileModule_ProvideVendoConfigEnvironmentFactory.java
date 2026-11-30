package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideVendoConfigEnvironmentFactory implements Factory<VendomaticConfigEnvironment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideVendoConfigEnvironmentFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public VendomaticConfigEnvironment get() {
        return provideVendoConfigEnvironment(this.module, this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideVendoConfigEnvironmentFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideVendoConfigEnvironmentFactory(module, settingsProvider);
    }

    public static VendomaticConfigEnvironment provideVendoConfigEnvironment(DCLProfileModule instance, Settings settings) {
        return (VendomaticConfigEnvironment) Preconditions.checkNotNullFromProvides(instance.provideVendoConfigEnvironment(settings));
    }
}
