package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.remote.FolioGjeRemoteSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioGjeRepository_Factory implements Factory<FolioGjeRepository> {
    private final Provider<FolioGjeRemoteSource> remoteSourceProvider;

    private FolioGjeRepository_Factory(Provider<FolioGjeRemoteSource> remoteSourceProvider) {
        this.remoteSourceProvider = remoteSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioGjeRepository m471get() {
        return newInstance((FolioGjeRemoteSource) this.remoteSourceProvider.get());
    }

    public static FolioGjeRepository_Factory create(Provider<FolioGjeRemoteSource> remoteSourceProvider) {
        return new FolioGjeRepository_Factory(remoteSourceProvider);
    }

    public static FolioGjeRepository newInstance(FolioGjeRemoteSource remoteSource) {
        return new FolioGjeRepository(remoteSource);
    }
}
