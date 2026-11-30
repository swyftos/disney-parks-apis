package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory implements Factory<DownloadModelManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        this.module = module;
        this.clientProvider = clientProvider;
    }

    @Override // javax.inject.Provider
    public DownloadModelManager get() {
        return provideDownloadModelManager(this.module, this.clientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory create(DclOnBoardCommonsModule module, Provider<AssemblyServiceApiClient> clientProvider) {
        return new DclOnBoardCommonsModule_ProvideDownloadModelManagerFactory(module, clientProvider);
    }

    public static DownloadModelManager provideDownloadModelManager(DclOnBoardCommonsModule instance, AssemblyServiceApiClient client) {
        return (DownloadModelManager) Preconditions.checkNotNullFromProvides(instance.provideDownloadModelManager(client));
    }
}
