package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.remote.FolioGjeRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioGjeRepository_Factory implements Factory<FolioGjeRepository> {
    private final Provider<FolioGjeRemoteSource> remoteSourceProvider;

    private FolioGjeRepository_Factory(Provider<FolioGjeRemoteSource> remoteSourceProvider) {
        this.remoteSourceProvider = remoteSourceProvider;
    }

    @Override // javax.inject.Provider
    public FolioGjeRepository get() {
        return newInstance(this.remoteSourceProvider.get());
    }

    public static FolioGjeRepository_Factory create(Provider<FolioGjeRemoteSource> remoteSourceProvider) {
        return new FolioGjeRepository_Factory(remoteSourceProvider);
    }

    public static FolioGjeRepository newInstance(FolioGjeRemoteSource remoteSource) {
        return new FolioGjeRepository(remoteSource);
    }
}
