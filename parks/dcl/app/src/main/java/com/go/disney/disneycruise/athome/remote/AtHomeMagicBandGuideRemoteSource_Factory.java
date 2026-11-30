package com.go.disney.disneycruise.athome.remote;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMagicBandGuideRemoteSource_Factory implements Factory<AtHomeMagicBandGuideRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;

    private AtHomeMagicBandGuideRemoteSource_Factory(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeMagicBandGuideRemoteSource get() {
        return newInstance(this.atHomeApiClientProvider.get());
    }

    public static AtHomeMagicBandGuideRemoteSource_Factory create(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new AtHomeMagicBandGuideRemoteSource_Factory(atHomeApiClientProvider);
    }

    public static AtHomeMagicBandGuideRemoteSource newInstance(AtHomeApiClient atHomeApiClient) {
        return new AtHomeMagicBandGuideRemoteSource(atHomeApiClient);
    }
}
