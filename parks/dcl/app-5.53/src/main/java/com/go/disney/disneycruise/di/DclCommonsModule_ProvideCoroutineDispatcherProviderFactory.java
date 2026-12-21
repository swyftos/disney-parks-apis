package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideCoroutineDispatcherProviderFactory implements Factory<CoroutineDispatcherProvider> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideCoroutineDispatcherProviderFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CoroutineDispatcherProvider m1065get() {
        return provideCoroutineDispatcherProvider(this.module);
    }

    public static DclCommonsModule_ProvideCoroutineDispatcherProviderFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideCoroutineDispatcherProviderFactory(dclCommonsModule);
    }

    public static CoroutineDispatcherProvider provideCoroutineDispatcherProvider(DclCommonsModule dclCommonsModule) {
        return (CoroutineDispatcherProvider) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCoroutineDispatcherProvider());
    }
}
