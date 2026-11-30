package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory implements Factory<AcceptanceServiceManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        this.module = module;
        this.clientProvider = clientProvider;
    }

    @Override // javax.inject.Provider
    public AcceptanceServiceManager get() {
        return provideAcceptanceServiceManager(this.module, this.clientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory create(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        return new DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory(module, clientProvider);
    }

    public static AcceptanceServiceManager provideAcceptanceServiceManager(DclOnBoardCommonsModule instance, AssemblyServiceApiClient client) {
        return (AcceptanceServiceManager) Preconditions.checkNotNullFromProvides(instance.provideAcceptanceServiceManager(client));
    }
}
