package com.disney.cruise.disneycruise.feature.magicband.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MagicBandGuideModule_ProvideIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final MagicBandGuideModule module;

    private MagicBandGuideModule_ProvideIoDispatcherFactory(MagicBandGuideModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIoDispatcher(this.module);
    }

    public static MagicBandGuideModule_ProvideIoDispatcherFactory create(MagicBandGuideModule module) {
        return new MagicBandGuideModule_ProvideIoDispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIoDispatcher(MagicBandGuideModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIoDispatcher());
    }
}
