package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillModule_ProvideResourceProviderFactory implements Factory<ResourceProvider> {
    private final MusterDrillModule module;

    private MusterDrillModule_ProvideResourceProviderFactory(MusterDrillModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public ResourceProvider get() {
        return provideResourceProvider(this.module);
    }

    public static MusterDrillModule_ProvideResourceProviderFactory create(MusterDrillModule module) {
        return new MusterDrillModule_ProvideResourceProviderFactory(module);
    }

    public static ResourceProvider provideResourceProvider(MusterDrillModule instance) {
        return (ResourceProvider) Preconditions.checkNotNullFromProvides(instance.getResourceProvider());
    }
}
