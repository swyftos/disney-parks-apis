package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeModule_ProvideAtHomeExploreRepositoryFactory implements Factory<ExploreRepository> {
    private final Provider<CoroutineDispatcherProvider> coroutineDispatcherProvider;
    private final AtHomeModule module;
    private final Provider<ExploreRemoteSource> remoteSourceProvider;
    private final Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<Settings> settingsProvider;

    private AtHomeModule_ProvideAtHomeExploreRepositoryFactory(AtHomeModule module, Provider<ExploreRemoteSource> remoteSourceProvider, Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<CoroutineDispatcherProvider> coroutineDispatcherProvider, Provider<ResourceProvider> resourceProvider, Provider<Settings> settingsProvider) {
        this.module = module;
        this.remoteSourceProvider = remoteSourceProvider;
        this.reservationsLocalDataSourceProvider = reservationsLocalDataSourceProvider;
        this.coroutineDispatcherProvider = coroutineDispatcherProvider;
        this.resourceProvider = resourceProvider;
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExploreRepository m275get() {
        return provideAtHomeExploreRepository(this.module, (ExploreRemoteSource) this.remoteSourceProvider.get(), (ReservationsLocalDataSource) this.reservationsLocalDataSourceProvider.get(), (CoroutineDispatcherProvider) this.coroutineDispatcherProvider.get(), (ResourceProvider) this.resourceProvider.get(), (Settings) this.settingsProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeExploreRepositoryFactory create(AtHomeModule module, Provider<ExploreRemoteSource> remoteSourceProvider, Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<CoroutineDispatcherProvider> coroutineDispatcherProvider, Provider<ResourceProvider> resourceProvider, Provider<Settings> settingsProvider) {
        return new AtHomeModule_ProvideAtHomeExploreRepositoryFactory(module, remoteSourceProvider, reservationsLocalDataSourceProvider, coroutineDispatcherProvider, resourceProvider, settingsProvider);
    }

    public static ExploreRepository provideAtHomeExploreRepository(AtHomeModule instance, ExploreRemoteSource remoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider coroutineDispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        return (ExploreRepository) Preconditions.checkNotNullFromProvides(instance.provideAtHomeExploreRepository(remoteSource, reservationsLocalDataSource, coroutineDispatcherProvider, resourceProvider, settings));
    }
}
