package com.go.disney.disneycruise.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideCoroutineDispatcherFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    @Override // javax.inject.Provider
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
