package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory implements Factory<ExploreRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;
    private final AtHomeModule module;

    private AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.module = module;
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    @Override // javax.inject.Provider
    public ExploreRemoteSource get() {
        return provideAtHomeExploreRemoteSource(this.module, this.atHomeApiClientProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory create(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new AtHomeModule_ProvideAtHomeExploreRemoteSourceFactory(module, atHomeApiClientProvider);
    }

    public static ExploreRemoteSource provideAtHomeExploreRemoteSource(AtHomeModule instance, AtHomeApiClient atHomeApiClient) {
        return (ExploreRemoteSource) Preconditions.checkNotNullFromProvides(instance.provideAtHomeExploreRemoteSource(atHomeApiClient));
    }
}
