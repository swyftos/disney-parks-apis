package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideCoroutineDispatcherProviderFactory implements Factory<CoroutineDispatcherProvider> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideCoroutineDispatcherProviderFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcherProvider get() {
        return provideCoroutineDispatcherProvider(this.module);
    }

    public static DclCommonsModule_ProvideCoroutineDispatcherProviderFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideCoroutineDispatcherProviderFactory(dclCommonsModule);
    }

    public static CoroutineDispatcherProvider provideCoroutineDispatcherProvider(DclCommonsModule dclCommonsModule) {
        return (CoroutineDispatcherProvider) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCoroutineDispatcherProvider());
    }
}
