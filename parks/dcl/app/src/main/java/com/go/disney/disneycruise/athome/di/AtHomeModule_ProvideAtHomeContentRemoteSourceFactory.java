package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideAtHomeContentRemoteSourceFactory implements Factory<ContentRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;
    private final AtHomeModule module;

    private AtHomeModule_ProvideAtHomeContentRemoteSourceFactory(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.module = module;
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    @Override // javax.inject.Provider
    public ContentRemoteSource get() {
        return provideAtHomeContentRemoteSource(this.module, this.atHomeApiClientProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeContentRemoteSourceFactory create(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new AtHomeModule_ProvideAtHomeContentRemoteSourceFactory(module, atHomeApiClientProvider);
    }

    public static ContentRemoteSource provideAtHomeContentRemoteSource(AtHomeModule instance, AtHomeApiClient atHomeApiClient) {
        return (ContentRemoteSource) Preconditions.checkNotNullFromProvides(instance.provideAtHomeContentRemoteSource(atHomeApiClient));
    }
}
