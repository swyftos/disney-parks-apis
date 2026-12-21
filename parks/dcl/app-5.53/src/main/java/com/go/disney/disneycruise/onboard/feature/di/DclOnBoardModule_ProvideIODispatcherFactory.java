package com.go.disney.disneycruise.onboard.feature.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DclOnBoardModule module;

    private DclOnBoardModule_ProvideIODispatcherFactory(DclOnBoardModule module) {
        this.module = module;
    }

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
