package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticErrorConfigEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideErrorConfigFactory implements Factory<VendomaticErrorConfigEnvironment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideErrorConfigFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VendomaticErrorConfigEnvironment m431get() {
        return provideErrorConfig(this.module, (Settings) this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideErrorConfigFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideErrorConfigFactory(module, settingsProvider);
    }

    public static VendomaticErrorConfigEnvironment provideErrorConfig(DCLProfileModule instance, Settings settings) {
        return (VendomaticErrorConfigEnvironment) Preconditions.checkNotNullFromProvides(instance.provideErrorConfig(settings));
    }
}
