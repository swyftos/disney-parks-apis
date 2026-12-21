package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory implements Factory<PreferenceCenterRemoteDataSource> {
    private final DclOnBoardGuestMessagingModule module;
    private final Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider) {
        this.module = module;
        this.preferenceCenterApiClientProvider = preferenceCenterApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterRemoteDataSource m728get() {
        return providePreferenceCenterRemoteDataSource(this.module, (PreferenceCenterApiClient) this.preferenceCenterApiClientProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory create(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory(module, preferenceCenterApiClientProvider);
    }

    public static PreferenceCenterRemoteDataSource providePreferenceCenterRemoteDataSource(DclOnBoardGuestMessagingModule instance, PreferenceCenterApiClient preferenceCenterApiClient) {
        return (PreferenceCenterRemoteDataSource) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterRemoteDataSource(preferenceCenterApiClient));
    }
}
