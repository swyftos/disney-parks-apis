package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiClient;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideXControlRepositoryFactory implements Factory<XControlRepository> {
    private final Provider<XControlRegisterApiClient> apiClientProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;

    private DclOnBoardCommonsModule_ProvideXControlRepositoryFactory(DclOnBoardCommonsModule module, Provider<XControlRegisterApiClient> apiClientProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        this.module = module;
        this.apiClientProvider = apiClientProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public XControlRepository m1413get() {
        return provideXControlRepository(this.module, (XControlRegisterApiClient) this.apiClientProvider.get(), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideXControlRepositoryFactory create(DclOnBoardCommonsModule module, Provider<XControlRegisterApiClient> apiClientProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideXControlRepositoryFactory(module, apiClientProvider, networkConnectionHelperProvider);
    }

    public static XControlRepository provideXControlRepository(DclOnBoardCommonsModule instance, XControlRegisterApiClient apiClient, NetworkConnectionHelper networkConnectionHelper) {
        return (XControlRepository) Preconditions.checkNotNullFromProvides(instance.provideXControlRepository(apiClient, networkConnectionHelper));
    }
}
