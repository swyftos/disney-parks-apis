package com.go.disney.disneycruise.athome.remote;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMagicBandGuideRemoteSource_Factory implements Factory<AtHomeMagicBandGuideRemoteSource> {
    private final Provider<AtHomeApiClient> atHomeApiClientProvider;

    private AtHomeMagicBandGuideRemoteSource_Factory(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        this.atHomeApiClientProvider = atHomeApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMagicBandGuideRemoteSource m468get() {
        return newInstance((AtHomeApiClient) this.atHomeApiClientProvider.get());
    }

    public static AtHomeMagicBandGuideRemoteSource_Factory create(Provider<AtHomeApiClient> atHomeApiClientProvider) {
        return new AtHomeMagicBandGuideRemoteSource_Factory(atHomeApiClientProvider);
    }

    public static AtHomeMagicBandGuideRemoteSource newInstance(AtHomeApiClient atHomeApiClient) {
        return new AtHomeMagicBandGuideRemoteSource(atHomeApiClient);
    }
}
