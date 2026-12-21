package com.go.disney.disneycruise.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideCoroutineDispatcherFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    public CoroutineDispatcher get() {
        return provideCoroutineDispatcher(this.module);
    }

    public static DclVideoPlayerModule_ProvideCoroutineDispatcherFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideCoroutineDispatcherFactory(dclVideoPlayerModule);
    }

    public static CoroutineDispatcher provideCoroutineDispatcher(DclVideoPlayerModule dclVideoPlayerModule) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideCoroutineDispatcher());
    }
}
