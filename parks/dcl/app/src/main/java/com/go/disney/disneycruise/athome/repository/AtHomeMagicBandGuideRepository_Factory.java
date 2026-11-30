package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.remote.AtHomeMagicBandGuideRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMagicBandGuideRepository_Factory implements Factory<AtHomeMagicBandGuideRepository> {
    private final Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider;

    private AtHomeMagicBandGuideRepository_Factory(Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider) {
        this.remoteSourceProvider = remoteSourceProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeMagicBandGuideRepository get() {
        return newInstance(this.remoteSourceProvider.get());
    }

    public static AtHomeMagicBandGuideRepository_Factory create(Provider<AtHomeMagicBandGuideRemoteSource> remoteSourceProvider) {
        return new AtHomeMagicBandGuideRepository_Factory(remoteSourceProvider);
    }

    public static AtHomeMagicBandGuideRepository newInstance(AtHomeMagicBandGuideRemoteSource remoteSource) {
        return new AtHomeMagicBandGuideRepository(remoteSource);
    }
}
