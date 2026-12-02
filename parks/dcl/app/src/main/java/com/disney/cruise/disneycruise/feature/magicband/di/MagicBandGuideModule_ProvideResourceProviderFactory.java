package com.disney.cruise.disneycruise.feature.magicband.di;

import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
