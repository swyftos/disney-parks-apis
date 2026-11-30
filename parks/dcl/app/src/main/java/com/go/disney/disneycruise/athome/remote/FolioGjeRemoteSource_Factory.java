package com.go.disney.disneycruise.athome.remote;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioGjeRemoteSource_Factory implements Factory<FolioGjeRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;

    private FolioGjeRemoteSource_Factory(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    @Override // javax.inject.Provider
    public FolioGjeRemoteSource get() {
        return newInstance(this.atHomeApiClientProvider.get());
    }

    public static FolioGjeRemoteSource_Factory create(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new FolioGjeRemoteSource_Factory(atHomeApiClientProvider);
    }

    public static FolioGjeRemoteSource newInstance(AtHomeApiClient atHomeApiClient) {
        return new FolioGjeRemoteSource(atHomeApiClient);
    }
}
