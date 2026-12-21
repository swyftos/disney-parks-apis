package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideProfilePluginProviderFactory implements Factory<ProfilePluginProvider> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideProfilePluginProviderFactory(DCLProfileModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfilePluginProvider m437get() {
        return provideProfilePluginProvider(this.module);
    }

    public static DCLProfileModule_ProvideProfilePluginProviderFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideProfilePluginProviderFactory(module);
    }

    public static ProfilePluginProvider provideProfilePluginProvider(DCLProfileModule instance) {
        return (ProfilePluginProvider) Preconditions.checkNotNullFromProvides(instance.provideProfilePluginProvider());
    }
}
