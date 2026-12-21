package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeModule_ProvideAtHomeContentRemoteSourceFactory implements Factory<ContentRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;
    private final AtHomeModule module;

    private AtHomeModule_ProvideAtHomeContentRemoteSourceFactory(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.module = module;
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContentRemoteSource m272get() {
        return provideAtHomeContentRemoteSource(this.module, (AtHomeApiClient) this.atHomeApiClientProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeContentRemoteSourceFactory create(AtHomeModule module, Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new AtHomeModule_ProvideAtHomeContentRemoteSourceFactory(module, atHomeApiClientProvider);
    }

    public static ContentRemoteSource provideAtHomeContentRemoteSource(AtHomeModule instance, AtHomeApiClient atHomeApiClient) {
        return (ContentRemoteSource) Preconditions.checkNotNullFromProvides(instance.provideAtHomeContentRemoteSource(atHomeApiClient));
    }
}
