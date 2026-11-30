package com.go.disney.disneycruise.athome.profile.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideIODispatcherFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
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
