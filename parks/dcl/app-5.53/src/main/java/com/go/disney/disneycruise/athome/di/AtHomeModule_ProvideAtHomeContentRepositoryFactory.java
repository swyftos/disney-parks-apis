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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContentRepository m273get() {
        return provideAtHomeContentRepository(this.module, (ContentRemoteSource) this.remoteSourceProvider.get(), (ReservationsLocalDataSource) this.reservationsLocalDataSourceProvider.get(), (CoroutineDispatcherProvider) this.dispatcherProvider.get(), (ResourceProvider) this.resourceProvider.get(), (Settings) this.settingsProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeContentRepositoryFactory create(AtHomeModule module, Provider<ContentRemoteSource> remoteSourceProvider, Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider, Provider<ResourceProvider> resourceProvider, Provider<Settings> settingsProvider) {
        return new AtHomeModule_ProvideAtHomeContentRepositoryFactory(module, remoteSourceProvider, reservationsLocalDataSourceProvider, dispatcherProvider, resourceProvider, settingsProvider);
    }

    public static ContentRepository provideAtHomeContentRepository(AtHomeModule instance, ContentRemoteSource remoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider dispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        return (ContentRepository) Preconditions.checkNotNullFromProvides(instance.provideAtHomeContentRepository(remoteSource, reservationsLocalDataSource, dispatcherProvider, resourceProvider, settings));
    }
}
