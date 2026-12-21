package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticConfigEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideVendoConfigEnvironmentFactory implements Factory<VendomaticConfigEnvironment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideVendoConfigEnvironmentFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VendomaticConfigEnvironment m442get() {
        return provideVendoConfigEnvironment(this.module, (Settings) this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideVendoConfigEnvironmentFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideVendoConfigEnvironmentFactory(module, settingsProvider);
    }

    public static VendomaticConfigEnvironment provideVendoConfigEnvironment(DCLProfileModule instance, Settings settings) {
        return (VendomaticConfigEnvironment) Preconditions.checkNotNullFromProvides(instance.provideVendoConfigEnvironment(settings));
    }
}
