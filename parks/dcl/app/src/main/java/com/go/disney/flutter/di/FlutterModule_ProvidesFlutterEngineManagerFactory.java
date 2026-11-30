package com.go.disney.flutter.di;

import com.go.disney.flutter.managers.FlutterEngineManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvidesFlutterEngineManagerFactory implements Factory<FlutterEngineManager> {
    private final FlutterModule module;

    private FlutterModule_ProvidesFlutterEngineManagerFactory(FlutterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public FlutterEngineManager get() {
        return providesFlutterEngineManager(this.module);
    }

    public static FlutterModule_ProvidesFlutterEngineManagerFactory create(FlutterModule module) {
        return new FlutterModule_ProvidesFlutterEngineManagerFactory(module);
    }

    public static FlutterEngineManager providesFlutterEngineManager(FlutterModule instance) {
        return (FlutterEngineManager) Preconditions.checkNotNullFromProvides(instance.getFlutterEngineManager());
    }
}
