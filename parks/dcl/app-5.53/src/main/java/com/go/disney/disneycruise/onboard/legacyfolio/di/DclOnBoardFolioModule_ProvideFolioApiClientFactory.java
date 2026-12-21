package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioApiClient m1586get() {
        return provideFolioApiClient(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (GuestData) this.guestDataProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioApiClientFactory create(DclOnBoardFolioModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioApiClientFactory(module, remoteConfigProvider, guestDataProvider, retrofitHelperProvider);
    }

    public static FolioApiClient provideFolioApiClient(DclOnBoardFolioModule instance, RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper) {
        return (FolioApiClient) Preconditions.checkNotNullFromProvides(instance.provideFolioApiClient(remoteConfig, guestData, retrofitHelper));
    }
}
