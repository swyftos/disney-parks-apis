package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data;

import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.PlayRemoteConfigApiClient;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PlayRemoteConfigRepository_Factory implements Factory<PlayRemoteConfigRepository> {
    private final Provider<CoroutineDispatcherProvider> dispatcherProvider;
    private final Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider;

    private PlayRemoteConfigRepository_Factory(Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider) {
        this.playRemoteConfigApiClientProvider = playRemoteConfigApiClientProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public PlayRemoteConfigRepository get() {
        return newInstance(this.playRemoteConfigApiClientProvider.get(), this.dispatcherProvider.get());
    }

    public static PlayRemoteConfigRepository_Factory create(Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider) {
        return new PlayRemoteConfigRepository_Factory(playRemoteConfigApiClientProvider, dispatcherProvider);
    }

    public static PlayRemoteConfigRepository newInstance(PlayRemoteConfigApiClient playRemoteConfigApiClient, CoroutineDispatcherProvider dispatcherProvider) {
        return new PlayRemoteConfigRepository(playRemoteConfigApiClient, dispatcherProvider);
    }
}
