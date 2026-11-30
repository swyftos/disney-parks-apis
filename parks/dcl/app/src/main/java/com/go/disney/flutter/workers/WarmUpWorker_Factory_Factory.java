package com.go.disney.flutter.workers;

import com.go.disney.flutter.managers.FlutterEngineManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class WarmUpWorker_Factory_Factory implements Factory<WarmUpWorker.Factory> {
    private final Provider<FlutterEngineManager> flutterManagerProvider;

    private WarmUpWorker_Factory_Factory(Provider<FlutterEngineManager> flutterManagerProvider) {
        this.flutterManagerProvider = flutterManagerProvider;
    }

    @Override // javax.inject.Provider
    public WarmUpWorker.Factory get() {
        return newInstance(this.flutterManagerProvider.get());
    }

    public static WarmUpWorker_Factory_Factory create(Provider<FlutterEngineManager> flutterManagerProvider) {
        return new WarmUpWorker_Factory_Factory(flutterManagerProvider);
    }

    public static WarmUpWorker.Factory newInstance(FlutterEngineManager flutterManager) {
        return new WarmUpWorker.Factory(flutterManager);
    }
}
