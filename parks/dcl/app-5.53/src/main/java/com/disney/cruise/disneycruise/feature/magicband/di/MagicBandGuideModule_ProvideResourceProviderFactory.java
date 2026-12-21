package com.disney.cruise.disneycruise.feature.magicband.di;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBandGuideModule_ProvideResourceProviderFactory implements Factory<ResourceProvider> {
    private final MagicBandGuideModule module;

    private MagicBandGuideModule_ProvideResourceProviderFactory(MagicBandGuideModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public ResourceProvider get() {
        return provideResourceProvider(this.module);
    }

    public static MagicBandGuideModule_ProvideResourceProviderFactory create(MagicBandGuideModule module) {
        return new MagicBandGuideModule_ProvideResourceProviderFactory(module);
    }

    public static ResourceProvider provideResourceProvider(MagicBandGuideModule instance) {
        return (ResourceProvider) Preconditions.checkNotNullFromProvides(instance.getResourceProvider());
    }
}
