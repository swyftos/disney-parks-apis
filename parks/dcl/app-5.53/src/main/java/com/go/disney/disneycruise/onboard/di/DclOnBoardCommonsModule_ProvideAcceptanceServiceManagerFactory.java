package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory implements Factory<AcceptanceServiceManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        this.module = module;
        this.clientProvider = clientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AcceptanceServiceManager m1370get() {
        return provideAcceptanceServiceManager(this.module, (AssemblyServiceApiClient) this.clientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory create(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        return new DclOnBoardCommonsModule_ProvideAcceptanceServiceManagerFactory(module, clientProvider);
    }

    public static AcceptanceServiceManager provideAcceptanceServiceManager(DclOnBoardCommonsModule instance, AssemblyServiceApiClient client) {
        return (AcceptanceServiceManager) Preconditions.checkNotNullFromProvides(instance.provideAcceptanceServiceManager(client));
    }
}
