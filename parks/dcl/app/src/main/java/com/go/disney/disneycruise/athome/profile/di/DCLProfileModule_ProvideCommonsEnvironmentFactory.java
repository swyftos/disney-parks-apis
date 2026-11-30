package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideCommonsEnvironmentFactory implements Factory<CommonsEnvironment> {
    private final DCLProfileModule module;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvideCommonsEnvironmentFactory(DCLProfileModule module, Provider<Settings> settingsProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public CommonsEnvironment get() {
        return provideCommonsEnvironment(this.module, this.settingsProvider.get());
    }

    public static DCLProfileModule_ProvideCommonsEnvironmentFactory create(DCLProfileModule module, Provider<Settings> settingsProvider) {
        return new DCLProfileModule_ProvideCommonsEnvironmentFactory(module, settingsProvider);
    }

    public static CommonsEnvironment provideCommonsEnvironment(DCLProfileModule instance, Settings settings) {
        return (CommonsEnvironment) Preconditions.checkNotNullFromProvides(instance.provideCommonsEnvironment(settings));
    }
}
