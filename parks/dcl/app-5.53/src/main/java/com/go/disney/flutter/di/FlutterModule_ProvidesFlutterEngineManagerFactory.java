package com.go.disney.flutter.di;

import com.go.disney.flutter.managers.FlutterEngineManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvidesFlutterEngineManagerFactory implements Factory<FlutterEngineManager> {
    private final FlutterModule module;

    private FlutterModule_ProvidesFlutterEngineManagerFactory(FlutterModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterEngineManager m1853get() {
        return providesFlutterEngineManager(this.module);
    }

    public static FlutterModule_ProvidesFlutterEngineManagerFactory create(FlutterModule module) {
        return new FlutterModule_ProvidesFlutterEngineManagerFactory(module);
    }

    public static FlutterEngineManager providesFlutterEngineManager(FlutterModule instance) {
        return (FlutterEngineManager) Preconditions.checkNotNullFromProvides(instance.getFlutterEngineManager());
    }
}
