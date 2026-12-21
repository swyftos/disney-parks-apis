package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory implements Factory<VoyageStateRepository> {
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider;

    private DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory(DclOnBoardCommonsModule module, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider) {
        this.module = module;
        this.voyageStateLocalDataSourceProvider = voyageStateLocalDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoyageStateRepository m1410get() {
        return provideVoyageStateRepository(this.module, (VoyageStateLocalDataSource) this.voyageStateLocalDataSourceProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory create(DclOnBoardCommonsModule module, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory(module, voyageStateLocalDataSourceProvider);
    }

    public static VoyageStateRepository provideVoyageStateRepository(DclOnBoardCommonsModule instance, VoyageStateLocalDataSource voyageStateLocalDataSource) {
        return (VoyageStateRepository) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateRepository(voyageStateLocalDataSource));
    }
}
