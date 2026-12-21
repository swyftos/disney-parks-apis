package com.go.disney.disneycruise.onboard.data.acceptance;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AcceptanceServiceManager_Factory implements Factory<AcceptanceServiceManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private AcceptanceServiceManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AcceptanceServiceManager m1338get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get());
    }

    public static AcceptanceServiceManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new AcceptanceServiceManager_Factory(assemblyServiceApiClientProvider);
    }

    public static AcceptanceServiceManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new AcceptanceServiceManager(assemblyServiceApiClient);
    }
}
