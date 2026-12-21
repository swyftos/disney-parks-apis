package com.go.disney.flutter.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvideIODispatcherFactory implements Factory<CoroutineDispatcher> {
    private final FlutterModule module;

    private FlutterModule_ProvideIODispatcherFactory(FlutterModule module) {
        this.module = module;
    }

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
