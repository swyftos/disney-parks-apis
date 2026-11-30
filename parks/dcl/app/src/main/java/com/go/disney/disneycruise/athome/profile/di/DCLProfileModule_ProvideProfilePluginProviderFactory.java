package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideProfilePluginProviderFactory implements Factory<ProfilePluginProvider> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideProfilePluginProviderFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public ProfilePluginProvider get() {
        return provideProfilePluginProvider(this.module);
    }

    public static DCLProfileModule_ProvideProfilePluginProviderFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideProfilePluginProviderFactory(module);
    }

    public static ProfilePluginProvider provideProfilePluginProvider(DCLProfileModule instance) {
        return (ProfilePluginProvider) Preconditions.checkNotNullFromProvides(instance.provideProfilePluginProvider());
    }
}
