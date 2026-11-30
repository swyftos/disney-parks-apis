package com.go.disney.disneycruise.onboard.feature.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DclOnBoardModule module;

    private DclOnBoardModule_ProvideIODispatcherFactory(DclOnBoardModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIODispatcher(this.module);
    }

    public static DclOnBoardModule_ProvideIODispatcherFactory create(DclOnBoardModule module) {
        return new DclOnBoardModule_ProvideIODispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIODispatcher(DclOnBoardModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIODispatcher());
    }
}
