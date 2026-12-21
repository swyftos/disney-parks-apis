package com.go.disney.flutter.workers;

import com.go.disney.flutter.managers.FlutterEngineManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WarmUpWorker_Factory_Factory implements Factory<WarmUpWorker.Factory> {
    private final Provider<FlutterEngineManager> flutterManagerProvider;

    private WarmUpWorker_Factory_Factory(Provider<FlutterEngineManager> flutterManagerProvider) {
        this.flutterManagerProvider = flutterManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WarmUpWorker.Factory m1872get() {
        return newInstance((FlutterEngineManager) this.flutterManagerProvider.get());
    }

    public static WarmUpWorker_Factory_Factory create(Provider<FlutterEngineManager> flutterManagerProvider) {
        return new WarmUpWorker_Factory_Factory(flutterManagerProvider);
    }

    public static WarmUpWorker.Factory newInstance(FlutterEngineManager flutterManager) {
        return new WarmUpWorker.Factory(flutterManager);
    }
}
