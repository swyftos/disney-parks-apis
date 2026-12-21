package com.go.disney.disneycruise.athome.profile.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideIODispatcherFactory(DCLProfileModule module) {
        this.module = module;
    }

    public CoroutineDispatcher get() {
        return provideIODispatcher(this.module);
    }

    public static DCLProfileModule_ProvideIODispatcherFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideIODispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIODispatcher(DCLProfileModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIODispatcher());
    }
}
