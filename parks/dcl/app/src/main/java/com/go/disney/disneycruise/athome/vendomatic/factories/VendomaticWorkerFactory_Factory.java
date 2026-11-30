package com.go.disney.disneycruise.athome.vendomatic.factories;

import androidx.work.ListenableWorker;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class VendomaticWorkerFactory_Factory implements Factory<VendomaticWorkerFactory> {
    private final Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider;

    private VendomaticWorkerFactory_Factory(Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider) {
        this.workerFactoriesProvider = workerFactoriesProvider;
    }

    @Override // javax.inject.Provider
    public VendomaticWorkerFactory get() {
        return newInstance(this.workerFactoriesProvider.get());
    }

    public static VendomaticWorkerFactory_Factory create(Provider<Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>>> workerFactoriesProvider) {
        return new VendomaticWorkerFactory_Factory(workerFactoriesProvider);
    }

    public static VendomaticWorkerFactory newInstance(Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> workerFactories) {
        return new VendomaticWorkerFactory(workerFactories);
    }
}
