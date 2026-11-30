package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadModelManager_Factory implements Factory<DownloadModelManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private DownloadModelManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    @Override // javax.inject.Provider
    public DownloadModelManager get() {
        return newInstance(this.assemblyServiceApiClientProvider.get());
    }

    public static DownloadModelManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new DownloadModelManager_Factory(assemblyServiceApiClientProvider);
    }

    public static DownloadModelManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new DownloadModelManager(assemblyServiceApiClient);
    }
}
