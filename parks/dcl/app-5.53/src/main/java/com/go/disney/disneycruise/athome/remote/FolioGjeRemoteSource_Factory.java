package com.go.disney.disneycruise.athome.remote;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioGjeRemoteSource_Factory implements Factory<FolioGjeRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;

    private FolioGjeRemoteSource_Factory(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioGjeRemoteSource m469get() {
        return newInstance((AtHomeApiClient) this.atHomeApiClientProvider.get());
    }

    public static FolioGjeRemoteSource_Factory create(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new FolioGjeRemoteSource_Factory(atHomeApiClientProvider);
    }

    public static FolioGjeRemoteSource newInstance(AtHomeApiClient atHomeApiClient) {
        return new FolioGjeRemoteSource(atHomeApiClient);
    }
}
