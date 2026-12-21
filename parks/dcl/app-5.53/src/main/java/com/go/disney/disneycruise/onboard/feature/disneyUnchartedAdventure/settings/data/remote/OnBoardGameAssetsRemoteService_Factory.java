package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardGameAssetsRemoteService_Factory implements Factory<OnBoardGameAssetsRemoteService> {
    private final Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider;

    private OnBoardGameAssetsRemoteService_Factory(Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        this.playRemoteConfigManagerProvider = playRemoteConfigManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardGameAssetsRemoteService m1453get() {
        return newInstance((PlayRemoteConfigManager) this.playRemoteConfigManagerProvider.get());
    }

    public static OnBoardGameAssetsRemoteService_Factory create(Provider<PlayRemoteConfigManager> playRemoteConfigManagerProvider) {
        return new OnBoardGameAssetsRemoteService_Factory(playRemoteConfigManagerProvider);
    }

    public static OnBoardGameAssetsRemoteService newInstance(PlayRemoteConfigManager playRemoteConfigManager) {
        return new OnBoardGameAssetsRemoteService(playRemoteConfigManager);
    }
}
