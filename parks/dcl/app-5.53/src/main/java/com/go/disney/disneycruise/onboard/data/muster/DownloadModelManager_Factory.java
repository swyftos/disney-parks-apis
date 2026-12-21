package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DownloadModelManager_Factory implements Factory<DownloadModelManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private DownloadModelManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadModelManager m1353get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get());
    }

    public static DownloadModelManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new DownloadModelManager_Factory(assemblyServiceApiClientProvider);
    }

    public static DownloadModelManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new DownloadModelManager(assemblyServiceApiClient);
    }
}
