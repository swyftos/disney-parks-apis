package com.disney.cruise.disneycruise.feature.magicband.di;

import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MagicBandGuideModule_ProvideMagicBandGuideManagerFactory implements Factory<MagicBandGuideApiRepository> {
    private final MagicBandGuideModule module;

    private MagicBandGuideModule_ProvideMagicBandGuideManagerFactory(MagicBandGuideModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public MagicBandGuideApiRepository get() {
        return provideMagicBandGuideManager(this.module);
    }

    public static MagicBandGuideModule_ProvideMagicBandGuideManagerFactory create(MagicBandGuideModule module) {
        return new MagicBandGuideModule_ProvideMagicBandGuideManagerFactory(module);
    }

    public static MagicBandGuideApiRepository provideMagicBandGuideManager(MagicBandGuideModule instance) {
        return (MagicBandGuideApiRepository) Preconditions.checkNotNullFromProvides(instance.getMagicBandGuideApiRepository());
    }
}
