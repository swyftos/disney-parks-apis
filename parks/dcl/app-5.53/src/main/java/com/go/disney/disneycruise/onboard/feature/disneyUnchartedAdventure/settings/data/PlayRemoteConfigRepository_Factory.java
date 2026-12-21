package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data;

import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote.PlayRemoteConfigApiClient;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PlayRemoteConfigRepository_Factory implements Factory<PlayRemoteConfigRepository> {
    private final Provider<CoroutineDispatcherProvider> dispatcherProvider;
    private final Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider;

    private PlayRemoteConfigRepository_Factory(Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider) {
        this.playRemoteConfigApiClientProvider = playRemoteConfigApiClientProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayRemoteConfigRepository m1452get() {
        return newInstance((PlayRemoteConfigApiClient) this.playRemoteConfigApiClientProvider.get(), (CoroutineDispatcherProvider) this.dispatcherProvider.get());
    }

    public static PlayRemoteConfigRepository_Factory create(Provider<PlayRemoteConfigApiClient> playRemoteConfigApiClientProvider, Provider<CoroutineDispatcherProvider> dispatcherProvider) {
        return new PlayRemoteConfigRepository_Factory(playRemoteConfigApiClientProvider, dispatcherProvider);
    }

    public static PlayRemoteConfigRepository newInstance(PlayRemoteConfigApiClient playRemoteConfigApiClient, CoroutineDispatcherProvider dispatcherProvider) {
        return new PlayRemoteConfigRepository(playRemoteConfigApiClient, dispatcherProvider);
    }
}
