package com.disney.cruise.disneycruise.feature.magicband.di;

import com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory implements Factory<MagicBandGuideRepository> {
    private final Provider<MagicBandGuideApiRepository> magicBandGuideManagerProvider;
    private final MagicBandGuideModule module;

    private MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory(MagicBandGuideModule module, Provider<MagicBandGuideApiRepository> magicBandGuideManagerProvider) {
        this.module = module;
        this.magicBandGuideManagerProvider = magicBandGuideManagerProvider;
    }

    @Override // javax.inject.Provider
    public MagicBandGuideRepository get() {
        return provideMagicBandGuideRepository(this.module, this.magicBandGuideManagerProvider.get());
    }

    public static MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory create(MagicBandGuideModule module, Provider<MagicBandGuideApiRepository> magicBandGuideManagerProvider) {
        return new MagicBandGuideModule_ProvideMagicBandGuideRepositoryFactory(module, magicBandGuideManagerProvider);
    }

    public static MagicBandGuideRepository provideMagicBandGuideRepository(MagicBandGuideModule instance, MagicBandGuideApiRepository magicBandGuideManager) {
        return (MagicBandGuideRepository) Preconditions.checkNotNullFromProvides(instance.provideMagicBandGuideRepository(magicBandGuideManager));
    }
}
