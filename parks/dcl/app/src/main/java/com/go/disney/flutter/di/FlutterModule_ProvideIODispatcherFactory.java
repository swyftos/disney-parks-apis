package com.go.disney.flutter.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final FlutterModule module;

    private FlutterModule_ProvideIODispatcherFactory(FlutterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIODispatcher(this.module);
    }

    public static FlutterModule_ProvideIODispatcherFactory create(FlutterModule module) {
        return new FlutterModule_ProvideIODispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIODispatcher(FlutterModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIODispatcher());
    }
}
