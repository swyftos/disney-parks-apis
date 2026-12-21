package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.athome.manager.LoginProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideCancelPluginProviderFactory implements Factory<LoginProvider> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideCancelPluginProviderFactory(DCLProfileModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoginProvider m427get() {
        return provideCancelPluginProvider(this.module);
    }

    public static DCLProfileModule_ProvideCancelPluginProviderFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideCancelPluginProviderFactory(module);
    }

    public static LoginProvider provideCancelPluginProvider(DCLProfileModule instance) {
        return (LoginProvider) Preconditions.checkNotNullFromProvides(instance.provideCancelPluginProvider());
    }
}
