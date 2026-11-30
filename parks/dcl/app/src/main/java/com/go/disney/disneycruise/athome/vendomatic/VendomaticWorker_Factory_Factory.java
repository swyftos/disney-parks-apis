package com.go.disney.disneycruise.athome.vendomatic;

import com.go.disney.disneycruise.vendomatic.VendomaticApiClient;
import com.go.disney.flutter.managers.FlutterEngineManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VendomaticWorker_Factory_Factory implements Factory<VendomaticWorker.Factory> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<FlutterEngineManager> flutterManagerProvider;
    private final Provider<VendomaticApiClient> vendomaticApiClientProvider;
    private final Provider<VendomaticConfigEnvironment> vendomaticConfigEnvironmentProvider;
    private final Provider<VendomaticErrorConfigEnvironment> vendomaticErrorConfigEnvironmentProvider;

    private VendomaticWorker_Factory_Factory(Provider<VendomaticApiClient> vendomaticApiClientProvider, Provider<VendomaticConfigEnvironment> vendomaticConfigEnvironmentProvider, Provider<VendomaticErrorConfigEnvironment> vendomaticErrorConfigEnvironmentProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<FlutterEngineManager> flutterManagerProvider) {
        this.vendomaticApiClientProvider = vendomaticApiClientProvider;
        this.vendomaticConfigEnvironmentProvider = vendomaticConfigEnvironmentProvider;
        this.vendomaticErrorConfigEnvironmentProvider = vendomaticErrorConfigEnvironmentProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.flutterManagerProvider = flutterManagerProvider;
    }

    @Override // javax.inject.Provider
    public VendomaticWorker.Factory get() {
        return newInstance(this.vendomaticApiClientProvider.get(), this.vendomaticConfigEnvironmentProvider.get(), this.vendomaticErrorConfigEnvironmentProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.flutterManagerProvider.get());
    }

    public static VendomaticWorker_Factory_Factory create(Provider<VendomaticApiClient> vendomaticApiClientProvider, Provider<VendomaticConfigEnvironment> vendomaticConfigEnvironmentProvider, Provider<VendomaticErrorConfigEnvironment> vendomaticErrorConfigEnvironmentProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<FlutterEngineManager> flutterManagerProvider) {
        return new VendomaticWorker_Factory_Factory(vendomaticApiClientProvider, vendomaticConfigEnvironmentProvider, vendomaticErrorConfigEnvironmentProvider, atHomeConfigPreferenceProvider, flutterManagerProvider);
    }

    public static VendomaticWorker.Factory newInstance(VendomaticApiClient vendomaticApiClient, VendomaticConfigEnvironment vendomaticConfigEnvironment, VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment, AtHomeConfigPreference atHomeConfigPreference, FlutterEngineManager flutterManager) {
        return new VendomaticWorker.Factory(vendomaticApiClient, vendomaticConfigEnvironment, vendomaticErrorConfigEnvironment, atHomeConfigPreference, flutterManager);
    }
}
