package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardGameAssetsRemoteService_Factory implements Factory<OnBoardGameAssetsRemoteService> {
    private final Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private OnBoardGameAssetsRemoteService_Factory(Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardGameAssetsRemoteService get() {
        return newInstance(this.playRemoteConfigManagerProvider.get());
    }

    public static OnBoardGameAssetsRemoteService_Factory create(Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new OnBoardGameAssetsRemoteService_Factory(playRemoteConfigManagerProvider);
    }

    public static OnBoardGameAssetsRemoteService newInstance(PlayRemoteConfigManager playRemoteConfigManager) {
        return new OnBoardGameAssetsRemoteService(playRemoteConfigManager);
    }
}
