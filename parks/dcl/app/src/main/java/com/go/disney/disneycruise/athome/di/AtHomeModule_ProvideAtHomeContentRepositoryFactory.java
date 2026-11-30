package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideAtHomeContentRepositoryFactory implements Factory<ContentRepository> {
    private final Provider<CoroutineDispatcherProvider> dispatcherProvider;
    private final AtHomeModule module;
    private final Provider<ContentRemoteSource> remoteSourceProvider;
    private final Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<Settings> settingsProvider;

    private AtHomeModule_ProvideAtHomeContentRepositoryFactory(AtHomeModule module, Provider<ContentRemoteSource> remoteSourceProvider, Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<ResourceProvider> resourceProvider, Provider<Settings> settingsProvider) {
        this.module = module;
        this.remoteSourceProvider = remoteSourceProvider;
        this.reservationsLocalDataSourceProvider = reservationsLocalDataSourceProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.resourceProvider = resourceProvider;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public ContentRepository get() {
        return provideAtHomeContentRepository(this.module, this.remoteSourceProvider.get(), this.reservationsLocalDataSourceProvider.get(), this.dispatcherProvider.get(), this.resourceProvider.get(), this.settingsProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeContentRepositoryFactory create(AtHomeModule module, Provider<ContentRemoteSource> remoteSourceProvider, Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<ResourceProvider> resourceProvider, Provider<Settings> settingsProvider) {
        return new AtHomeModule_ProvideAtHomeContentRepositoryFactory(module, remoteSourceProvider, reservationsLocalDataSourceProvider, dispatcherProvider, resourceProvider, settingsProvider);
    }

    public static ContentRepository provideAtHomeContentRepository(AtHomeModule instance, ContentRemoteSource remoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider dispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        return (ContentRepository) Preconditions.checkNotNullFromProvides(instance.provideAtHomeContentRepository(remoteSource, reservationsLocalDataSource, dispatcherProvider, resourceProvider, settings));
    }
}
