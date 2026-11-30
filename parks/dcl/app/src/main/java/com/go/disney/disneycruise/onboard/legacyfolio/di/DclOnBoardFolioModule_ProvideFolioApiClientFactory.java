package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioApiClientFactory implements Factory<FolioApiClient> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardFolioModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardFolioModule_ProvideFolioApiClientFactory(DclOnBoardFolioModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.guestDataProvider = guestDataProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    @Override // javax.inject.Provider
    public FolioApiClient get() {
        return provideFolioApiClient(this.module, this.remoteConfigProvider.get(), this.guestDataProvider.get(), this.retrofitHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioApiClientFactory create(DclOnBoardFolioModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioApiClientFactory(module, remoteConfigProvider, guestDataProvider, retrofitHelperProvider);
    }

    public static FolioApiClient provideFolioApiClient(DclOnBoardFolioModule instance, RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper) {
        return (FolioApiClient) Preconditions.checkNotNullFromProvides(instance.provideFolioApiClient(remoteConfig, guestData, retrofitHelper));
    }
}
