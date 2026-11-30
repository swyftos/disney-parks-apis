package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory implements Factory<PreferenceCenterRemoteDataSource> {
    private final DclOnBoardGuestMessagingModule module;
    private final Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider) {
        this.module = module;
        this.preferenceCenterApiClientProvider = preferenceCenterApiClientProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterRemoteDataSource get() {
        return providePreferenceCenterRemoteDataSource(this.module, this.preferenceCenterApiClientProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory create(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterApiClient> preferenceCenterApiClientProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory(module, preferenceCenterApiClientProvider);
    }

    public static PreferenceCenterRemoteDataSource providePreferenceCenterRemoteDataSource(DclOnBoardGuestMessagingModule instance, PreferenceCenterApiClient preferenceCenterApiClient) {
        return (PreferenceCenterRemoteDataSource) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterRemoteDataSource(preferenceCenterApiClient));
    }
}
