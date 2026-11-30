package com.go.disney.disneycruise.onboard.data.childpermission;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChildPermissionManager_Factory implements Factory<ChildPermissionManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private ChildPermissionManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    @Override // javax.inject.Provider
    public ChildPermissionManager get() {
        return newInstance(this.assemblyServiceApiClientProvider.get());
    }

    public static ChildPermissionManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new ChildPermissionManager_Factory(assemblyServiceApiClientProvider);
    }

    public static ChildPermissionManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new ChildPermissionManager(assemblyServiceApiClient);
    }
}
