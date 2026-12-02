package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreModule_ProvideIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DisneyUnchartedAdventureLearnMoreModule module;

    private DisneyUnchartedAdventureLearnMoreModule_ProvideIoDispatcherFactory(DisneyUnchartedAdventureLearnMoreModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIoDispatcher(this.module);
    }

    public static DisneyUnchartedAdventureLearnMoreModule_ProvideIoDispatcherFactory create(DisneyUnchartedAdventureLearnMoreModule module) {
        return new DisneyUnchartedAdventureLearnMoreModule_ProvideIoDispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIoDispatcher(DisneyUnchartedAdventureLearnMoreModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIoDispatcher());
    }
}
