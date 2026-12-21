package com.go.disney.disneycruise.athome.vendomatic.factories;

import androidx.work.ListenableWorker;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VendomaticWorkerFactory_Factory implements Factory<VendomaticWorkerFactory> {
    private final Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider;

    private VendomaticWorkerFactory_Factory(Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider) {
        this.workerFactoriesProvider = workerFactoriesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VendomaticWorkerFactory m508get() {
        return newInstance((Map) this.workerFactoriesProvider.get());
    }

    public static VendomaticWorkerFactory_Factory create(Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider) {
        return new VendomaticWorkerFactory_Factory(workerFactoriesProvider);
    }

    public static VendomaticWorkerFactory newInstance(Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> workerFactories) {
        return new VendomaticWorkerFactory(workerFactories);
    }
}
