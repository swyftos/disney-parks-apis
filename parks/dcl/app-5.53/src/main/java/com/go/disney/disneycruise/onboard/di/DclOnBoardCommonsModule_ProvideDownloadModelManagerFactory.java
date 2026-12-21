package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory implements Factory<DownloadModelManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        this.module = module;
        this.clientProvider = clientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadModelManager m1378get() {
        return provideDownloadModelManager(this.module, (AssemblyServiceApiClient) this.clientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory create(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        return new DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory(module, clientProvider);
    }

    public static DownloadModelManager provideDownloadModelManager(DclOnBoardCommonsModule instance, AssemblyServiceApiClient client) {
        return (DownloadModelManager) Preconditions.checkNotNullFromProvides(instance.provideDownloadModelManager(client));
    }
}
