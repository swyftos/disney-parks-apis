package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory implements Factory<VoyageStateRepository> {
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider;

    private DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory(DclOnBoardCommonsModule module, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider) {
        this.module = module;
        this.voyageStateLocalDataSourceProvider = voyageStateLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public VoyageStateRepository get() {
        return provideVoyageStateRepository(this.module, this.voyageStateLocalDataSourceProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory create(DclOnBoardCommonsModule module, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateRepositoryFactory(module, voyageStateLocalDataSourceProvider);
    }

    public static VoyageStateRepository provideVoyageStateRepository(DclOnBoardCommonsModule instance, VoyageStateLocalDataSource voyageStateLocalDataSource) {
        return (VoyageStateRepository) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateRepository(voyageStateLocalDataSource));
    }
}
