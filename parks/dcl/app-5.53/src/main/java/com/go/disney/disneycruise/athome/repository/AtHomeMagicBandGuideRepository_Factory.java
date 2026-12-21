package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.remote.AtHomeMagicBandGuideRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMagicBandGuideRepository_Factory implements Factory<AtHomeMagicBandGuideRepository> {
    private final Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider;

    private AtHomeMagicBandGuideRepository_Factory(Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider) {
        this.remoteSourceProvider = remoteSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMagicBandGuideRepository m470get() {
        return newInstance((AtHomeMagicBandGuideRemoteSource) this.remoteSourceProvider.get());
    }

    public static AtHomeMagicBandGuideRepository_Factory create(Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider) {
        return new AtHomeMagicBandGuideRepository_Factory(remoteSourceProvider);
    }

    public static AtHomeMagicBandGuideRepository newInstance(AtHomeMagicBandGuideRemoteSource remoteSource) {
        return new AtHomeMagicBandGuideRepository(remoteSource);
    }
}
