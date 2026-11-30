package com.go.disney.disneycruise.onboard.data.acceptance;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AcceptanceServiceManager_Factory implements Factory<AcceptanceServiceManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private AcceptanceServiceManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    @Override // javax.inject.Provider
    public AcceptanceServiceManager get() {
        return newInstance(this.assemblyServiceApiClientProvider.get());
    }

    public static AcceptanceServiceManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new AcceptanceServiceManager_Factory(assemblyServiceApiClientProvider);
    }

    public static AcceptanceServiceManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new AcceptanceServiceManager(assemblyServiceApiClient);
    }
}
