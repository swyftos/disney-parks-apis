package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.manager.LoginProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideCancelPluginProviderFactory implements Factory<LoginProvider> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideCancelPluginProviderFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public LoginProvider get() {
        return provideCancelPluginProvider(this.module);
    }

    public static DCLProfileModule_ProvideCancelPluginProviderFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideCancelPluginProviderFactory(module);
    }

    public static LoginProvider provideCancelPluginProvider(DCLProfileModule instance) {
        return (LoginProvider) Preconditions.checkNotNullFromProvides(instance.provideCancelPluginProvider());
    }
}
